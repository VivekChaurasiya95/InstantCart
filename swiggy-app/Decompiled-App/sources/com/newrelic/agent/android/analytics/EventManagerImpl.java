package com.newrelic.agent.android.analytics;

import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.harvest.HarvestTimer;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class EventManagerImpl implements EventManager, EventListener {
    protected static final int DEFAULT_MAX_EVENT_BUFFER_SIZE = 1000;
    protected static final int DEFAULT_MAX_EVENT_BUFFER_TIME = 60;
    public static final int DEFAULT_MIN_EVENT_BUFFER_SIZE = 64;
    private AnalyticsEventStore eventStore;
    private AtomicReference<List<AnalyticsEvent>> events;
    private final AtomicInteger eventsDropped;
    private final AtomicInteger eventsEvicted;
    private final AtomicInteger eventsRecorded;
    private long firstEventTimestamp;
    private final AtomicBoolean initialized;
    AtomicReference<EventManager> instance;
    private final AtomicReference<EventListener> listener;
    int maxBufferTimeInSec;
    int maxEventPoolSize;
    private final AtomicBoolean transmitRequired;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    public static final int DEFAULT_MIN_EVENT_BUFFER_TIME = (int) (HarvestTimer.DEFAULT_HARVEST_PERIOD / 1000);

    public EventManagerImpl(int i2, int i3) {
        this.initialized = new AtomicBoolean(false);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventsRecorded = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        this.eventsEvicted = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        this.eventsDropped = atomicInteger3;
        this.transmitRequired = new AtomicBoolean(true);
        this.listener = new AtomicReference<>(this);
        this.instance = new AtomicReference<>(null);
        this.events = new AtomicReference<>(Collections.synchronizedList(new ArrayList(i2)));
        this.maxBufferTimeInSec = i3;
        this.maxEventPoolSize = i2;
        this.firstEventTimestamp = 0L;
        atomicInteger.set(0);
        atomicInteger2.set(0);
        atomicInteger3.set(0);
        AtomicReference<EventManager> atomicReference = this.instance;
        while (!atomicReference.compareAndSet(null, this) && atomicReference.get() == null) {
        }
    }

    private static boolean hasSessionId(AnalyticsEvent analyticsEvent) {
        Iterator<AnalyticsAttribute> it = analyticsEvent.getAttributeSet().iterator();
        while (it.hasNext()) {
            if ("sessionId".equals(it.next().getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public boolean addEvent(AnalyticsEvent analyticsEvent) {
        if (!this.initialized.get()) {
            this.eventsDropped.incrementAndGet();
            return false;
        }
        if (!this.listener.get().onEventAdded(analyticsEvent)) {
            log.warn("Listener dropped new event[" + analyticsEvent.getName() + "]");
            this.eventsDropped.incrementAndGet();
            return false;
        }
        if (isMaxEventBufferTimeExceeded()) {
            this.listener.get().onEventQueueTimeExceeded(this.maxBufferTimeInSec);
        }
        synchronized (this.events.get()) {
            try {
                int size = this.events.get().size();
                if (size == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.firstEventTimestamp = jCurrentTimeMillis;
                    log.debug("EventManager.addEvent(): Queue is empty, setting first event timestamp to " + jCurrentTimeMillis);
                }
                if (size >= this.maxEventPoolSize) {
                    try {
                        if (this.listener.get().onEventOverflow(analyticsEvent)) {
                            AgentLog agentLog = log;
                            agentLog.warn("Listener dropped overflow event[" + analyticsEvent.getName() + "]");
                            this.eventsDropped.incrementAndGet();
                            agentLog.debug("Event queue is full, scheduling harvest");
                        } else {
                            int iRandom = (int) (Math.random() * ((double) this.eventsRecorded.get()));
                            if (iRandom < this.maxEventPoolSize) {
                                if (this.listener.get().onEventEvicted(this.events.get().get(iRandom))) {
                                    this.events.get().remove(iRandom);
                                    this.eventsEvicted.incrementAndGet();
                                }
                            } else if (this.listener.get().onEventEvicted(analyticsEvent)) {
                                this.eventsDropped.incrementAndGet();
                                log.debug("Event queue is full, scheduling harvest");
                            }
                            this.listener.get().onEventQueueSizeExceeded(size);
                            log.debug("Event queue is full, scheduling harvest");
                        }
                        return false;
                    } catch (Throwable th) {
                        log.debug("Event queue is full, scheduling harvest");
                        throw th;
                    }
                }
                if (!this.events.get().add(analyticsEvent)) {
                    return false;
                }
                if (FeatureFlag.featureEnabled(FeatureFlag.EventPersistence) && this.eventStore != null && !hasSessionId(analyticsEvent)) {
                    AnalyticsEvent analyticsEvent2 = new AnalyticsEvent(analyticsEvent);
                    analyticsEvent2.setEventUUID(analyticsEvent.getEventUUID());
                    analyticsEvent2.putAttributesUnchecked(Collections.singleton(new AnalyticsAttribute("sessionId", AgentConfiguration.getInstance().getSessionID(), false)));
                    this.eventStore.store(analyticsEvent2);
                }
                this.eventsRecorded.incrementAndGet();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public void empty() {
        Collection<AnalyticsEvent> queuedEventsSnapshot = getQueuedEventsSnapshot();
        if (queuedEventsSnapshot.size() > 0) {
            log.warn("EventManager.empty(): dropped [" + queuedEventsSnapshot.size() + "] events");
        }
        queuedEventsSnapshot.clear();
        this.firstEventTimestamp = 0L;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public int getEventsDropped() {
        return this.eventsDropped.get();
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public int getEventsEjected() {
        return this.eventsEvicted.get();
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public int getEventsRecorded() {
        return this.eventsRecorded.get();
    }

    public EventListener getListener() {
        return this.listener.get();
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public int getMaxEventBufferTime() {
        return this.maxBufferTimeInSec;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public int getMaxEventPoolSize() {
        return this.maxEventPoolSize;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public Collection<AnalyticsEvent> getQueuedEvents() {
        Collection<AnalyticsEvent> collectionUnmodifiableCollection;
        synchronized (this.events.get()) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.events.get());
        }
        return collectionUnmodifiableCollection;
    }

    public Collection<AnalyticsEvent> getQueuedEventsSnapshot() {
        List<AnalyticsEvent> andSet;
        synchronized (this.events.get()) {
            this.listener.get().onEventFlush();
            this.transmitRequired.set(false);
            andSet = this.events.getAndSet(Collections.synchronizedList(new ArrayList(this.maxEventPoolSize)));
        }
        return andSet;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public void initialize(AgentConfiguration agentConfiguration) {
        this.eventStore = agentConfiguration.getEventStore();
        List<AnalyticsEvent> arrayList = new ArrayList<>();
        AnalyticsEventStore analyticsEventStore = this.eventStore;
        if (analyticsEventStore != null) {
            arrayList = analyticsEventStore.fetchAll();
        }
        if (!this.initialized.compareAndSet(false, true)) {
            this.eventsRecorded.set(0);
            this.eventsEvicted.set(0);
            log.verbose("EventManagerImpl.initialize(): Has already been initialized. Bypassing...");
            Iterator<AnalyticsEvent> it = arrayList.iterator();
            while (it.hasNext()) {
                addEvent(it.next());
            }
            return;
        }
        this.firstEventTimestamp = 0L;
        this.eventsRecorded.set(0);
        this.eventsEvicted.set(0);
        empty();
        Iterator<AnalyticsEvent> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            addEvent(it2.next());
        }
        this.listener.get().onStart(this);
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public boolean isMaxEventBufferTimeExceeded() {
        return this.firstEventTimestamp > 0 && System.currentTimeMillis() - this.firstEventTimestamp > ((long) (this.maxBufferTimeInSec * 1000));
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public boolean isMaxEventPoolSizeExceeded() {
        return this.events.get().size() > this.maxEventPoolSize;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public boolean isTransmitRequired() {
        return (!this.initialized.get() && this.events.get().size() > 0) || this.transmitRequired.compareAndSet(true, false) || isMaxEventPoolSizeExceeded() || isMaxEventBufferTimeExceeded();
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventAdded(AnalyticsEvent analyticsEvent) {
        log.debug("Event [" + String.valueOf(analyticsEvent.getCategory()) + "] added to queue");
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_EVENT_ADDED);
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventEvicted(AnalyticsEvent analyticsEvent) {
        log.warn("Event [" + analyticsEvent.getName() + "] evicted from queue");
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_EVENT_EVICTED);
        this.transmitRequired.set(true);
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventFlush() {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventOverflow(AnalyticsEvent analyticsEvent) {
        log.warn("Event queue overflow adding event [" + analyticsEvent.getName() + "]");
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_EVENT_OVERFLOW);
        this.transmitRequired.set(true);
        return false;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueSizeExceeded(int i2) {
        log.warn(w.l("Event queue size [", "] exceeded max[", i2, this.maxEventPoolSize, "]"));
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_EVENT_QUEUE_SIZE_EXCEEDED);
        this.transmitRequired.set(true);
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueTimeExceeded(int i2) {
        log.warn("Event queue time [" + i2 + "] exceeded");
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_EVENT_QUEUE_TIME_EXCEEDED);
        this.transmitRequired.set(true);
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onShutdown() {
        if (!this.events.get().isEmpty()) {
            log.warn("Event manager is shutting down with [" + this.events.get().size() + "] events remaining in the queue");
        }
        this.transmitRequired.set(true);
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onStart(EventManager eventManager) {
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public void setEventListener(EventListener eventListener) {
        AtomicReference<EventListener> atomicReference = this.listener;
        if (eventListener != null) {
            atomicReference.set(eventListener);
        } else {
            atomicReference.set(this);
        }
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public void setMaxEventBufferTime(int i2) {
        int i3 = DEFAULT_MIN_EVENT_BUFFER_TIME;
        if (i2 < i3) {
            log.error("Event buffer time cannot be shorter than " + i3 + " seconds");
            i2 = i3;
        }
        if (i2 > 60) {
            log.warn("Event buffer time should not be longer than 60 seconds");
            i2 = 60;
        }
        StatsEngine.notice().inc(MetricNames.SUPPORTABILITY_API_EVENT_BUFFER_SIZE);
        log.debug("Event buffer time was set to custom value: " + i2 + " seconds");
        this.maxBufferTimeInSec = i2;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public void setMaxEventPoolSize(int i2) {
        if (i2 < 64) {
            log.error("Event queue cannot be smaller than 64");
            i2 = 64;
        }
        if (i2 > 1000) {
            log.warn("Event queue should not be larger than 1000");
        }
        StatsEngine.notice().inc(MetricNames.SUPPORTABILITY_API_EVENT_POOL_SIZE);
        log.debug("Event pool size was set to custom value: " + i2);
        this.maxEventPoolSize = i2;
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public void setTransmitRequired() {
        this.transmitRequired.set(true);
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public void shutdown() {
        this.listener.get().onShutdown();
        this.initialized.set(false);
    }

    @Override // com.newrelic.agent.android.analytics.EventManager
    public int size() {
        return this.events.get().size();
    }

    public void empty(Collection<AnalyticsEvent> collection) {
        this.events.get().removeAll(collection);
    }

    public EventManagerImpl() {
        this(1000, 60);
    }
}
