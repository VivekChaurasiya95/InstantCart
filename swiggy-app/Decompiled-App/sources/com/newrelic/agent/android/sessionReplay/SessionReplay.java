package com.newrelic.agent.android.sessionReplay;

import android.app.Application;
import android.os.Handler;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.i;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.analytics.EventListener;
import com.newrelic.agent.android.analytics.EventManager;
import com.newrelic.agent.android.analytics.EventManagerImpl;
import com.newrelic.agent.android.background.ApplicationStateEvent;
import com.newrelic.agent.android.background.ApplicationStateListener;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.sessionReplay.capture.SessionReplayFileManager;
import com.newrelic.agent.android.sessionReplay.capture.SessionReplayFrame;
import com.newrelic.agent.android.sessionReplay.capture.SessionReplayProcessor;
import com.newrelic.agent.android.sessionReplay.capture.ViewDrawInterceptor;
import com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener;
import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;
import com.newrelic.agent.android.sessionReplay.recovery.SessionReplayOrphanRecoverer;
import com.newrelic.agent.android.sessionReplay.touch.OnTouchRecordedListener;
import com.newrelic.agent.android.sessionReplay.touch.TouchTracker;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeImageThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayImageViewThingy;
import com.newrelic.agent.android.sessioncontext.SessionContextStore;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplay implements OnFrameTakenListener, HarvestLifecycleAware, OnTouchRecordedListener, ApplicationStateListener, EventListener {
    private static final long SLIDING_WINDOW_MS = 15000;
    private static AgentConfiguration agentConfiguration;
    private static Application application;
    private static SessionReplayModeManager modeManager;
    private static SessionReplayProcessor processor;
    private static SessionReplayActivityLifecycleCallbacks sessionReplayActivityLifecycleCallbacks;
    private static ScheduledExecutorService slidingWindowExecutor;
    private static ScheduledFuture<?> slidingWindowTask;
    private static Handler uiThreadHandler;
    private static ViewDrawInterceptor viewDrawInterceptor;
    private SessionReplayFileManager fileManager;
    private final List<List<RRWebEvent>> frameBufferDuringHarvest = Collections.synchronizedList(new ArrayList());
    private final List<TouchTracker> touchBufferDuringHarvest = Collections.synchronizedList(new ArrayList());
    private static final SessionReplay instance = new SessionReplay();
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    private static boolean isFirstChunk = true;
    private static final AtomicBoolean takeFullSnapshot = new AtomicBoolean(true);
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);
    private static final AtomicBoolean orphanRecoveryDone = new AtomicBoolean(false);
    private static final AtomicBoolean isHarvesting = new AtomicBoolean(false);

    public static void deInitialize() {
        if (application == null) {
            return;
        }
        unregisterCallbacks();
        Harvest.removeHarvestListener(instance);
        stopRecording();
        SessionReplayFileManager.shutdown();
        isInitialized.set(false);
        log.debug("Session replay deinitialized");
    }

    public static SessionReplayMode getCurrentMode() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null) {
            return null;
        }
        return sessionReplayModeManager.getCurrentMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleSlidingWindowTick() {
        try {
            log.debug("SessionReplay: Sliding window tick - forcing full snapshot and pruning old data");
            setTakeFullSnapshot(true);
            SessionReplayFileManager.pruneEventsOlderThan(SLIDING_WINDOW_MS);
        } catch (Exception e2) {
            log.error("Error during sliding window tick", e2);
        }
    }

    public static void initSessionReplay(SessionReplayMode sessionReplayMode) {
        if (!isInitialized.compareAndSet(false, true)) {
            log.debug("Session replay already initialized; skipping duplicate init for mode: " + sessionReplayMode);
            return;
        }
        SessionReplay sessionReplay = instance;
        viewDrawInterceptor = new ViewDrawInterceptor(sessionReplay, agentConfiguration);
        processor = new SessionReplayProcessor();
        sessionReplay.fileManager = new SessionReplayFileManager(processor);
        SessionReplayFileManager.initialize(application);
        if (sessionReplayMode == SessionReplayMode.ERROR) {
            EventManager eventManager = AnalyticsControllerImpl.getInstance().getEventManager();
            EventListener listener = ((EventManagerImpl) eventManager).getListener();
            if (listener instanceof CompositeEventListener) {
                ((CompositeEventListener) listener).setSessionReplayListener(sessionReplay);
            } else {
                CompositeEventListener compositeEventListener = new CompositeEventListener(sessionReplay);
                if (listener != eventManager) {
                    compositeEventListener.setUserListener(listener);
                }
                eventManager.setEventListener(compositeEventListener);
            }
        }
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_INIT);
        startRecording(sessionReplayMode);
        isFirstChunk = true;
        log.debug("Session replay initialized successfully with mode: " + sessionReplayMode);
    }

    public static void initialize(Application application2, Handler handler, AgentConfiguration agentConfiguration2, SessionReplayMode sessionReplayMode) {
        if (application2 == null) {
            log.error("Cannot initialize with null application");
            return;
        }
        if (handler == null) {
            log.error("Cannot initialize with null UI thread handler");
            return;
        }
        if (sessionReplayMode == null) {
            log.error("Cannot initialize with null mode");
            return;
        }
        application = application2;
        uiThreadHandler = handler;
        agentConfiguration = agentConfiguration2;
        SessionReplayModeManager sessionReplayModeManager = SessionReplayModeManager.getInstance(agentConfiguration2.getSessionReplayConfiguration());
        modeManager = sessionReplayModeManager;
        sessionReplayModeManager.transitionTo(sessionReplayMode, "Initialization");
        sessionReplayActivityLifecycleCallbacks = new SessionReplayActivityLifecycleCallbacks(instance, application2, modeManager);
        registerCallbacks();
    }

    public static boolean isReplayRecording() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null && sessionReplayModeManager.getCurrentMode() == SessionReplayMode.OFF) {
            return false;
        }
        return modeManager.isRecording();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startRecording$0() {
        View[] viewArr = (View[]) curtains.a.b().toArray(new View[0]);
        if (viewArr.length == 0) {
            log.warn("No root views available, skipping initial recording setup");
        } else {
            viewDrawInterceptor.Intercept(viewArr);
            sessionReplayActivityLifecycleCallbacks.setupTouchInterceptorForWindow(viewArr[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startRecording$1(View view, boolean z) {
        if (z) {
            viewDrawInterceptor.Intercept(new View[]{view});
        } else {
            viewDrawInterceptor.removeIntercept(new View[]{view});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$startSlidingWindowTimer$3(Runnable runnable) {
        Thread thread = new Thread(runnable, "SessionReplaySlidingWindow");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopRecording$2() {
        viewDrawInterceptor.stopIntercept();
    }

    public static void onError() {
        if (modeManager != null) {
            log.info("SessionReplay: Error detected, current mode: " + modeManager.getCurrentMode());
        } else {
            log.debug("SessionReplay: Error detected but session replay not initialized");
        }
        switchModeOnError();
    }

    public static boolean pauseReplay() {
        if (!modeManager.transitionTo(SessionReplayMode.OFF, "APIPauseReplay")) {
            return false;
        }
        stopSlidingWindowTimer();
        stopRecording();
        return true;
    }

    private static void persistSrState(boolean z, boolean z2) {
        try {
            SessionContextStore sessionContextStore = AgentConfiguration.getInstance().getSessionContextStore();
            if (sessionContextStore != null) {
                sessionContextStore.updateSessionReplayState(AgentConfiguration.getInstance().getSessionID(), z, z2);
            }
        } catch (Exception e2) {
            log.error("SessionReplay: failed to persist SR state: " + e2);
        }
    }

    public static void recoverOrphans() {
        if (orphanRecoveryDone.compareAndSet(false, true)) {
            try {
                File sessionReplayDataStore = SessionReplayFileManager.getSessionReplayDataStore();
                AgentConfiguration agentConfiguration2 = AgentConfiguration.getInstance();
                new SessionReplayOrphanRecoverer(sessionReplayDataStore, agentConfiguration2.getSessionContextStore(), new com.google.android.exoplayer2.extractor.mp3.d(26), agentConfiguration2.getSessionID(), agentConfiguration2.getPayloadTTL()).recover();
            } catch (Exception e2) {
                log.error("SessionReplay: orphan recovery failed: " + e2);
            }
        }
    }

    private static void registerCallbacks() {
        application.registerActivityLifecycleCallbacks(sessionReplayActivityLifecycleCallbacks);
    }

    public static void setTakeFullSnapshot(boolean z) {
        takeFullSnapshot.set(z);
        log.audit("SessionReplay: takeFullSnapshot set to " + z);
    }

    public static boolean shouldTakeFullSnapshot() {
        return takeFullSnapshot.get();
    }

    public static void startRecording(SessionReplayMode sessionReplayMode) {
        log.debug("Starting SessionReplay recording with mode: " + sessionReplayMode);
        Harvest.addHarvestListener(instance);
        takeFullSnapshot.set(true);
        if (sessionReplayMode == SessionReplayMode.ERROR) {
            startSlidingWindowTimer();
        } else if (sessionReplayMode == SessionReplayMode.FULL) {
            persistSrState(true, true);
        }
        uiThreadHandler.post(new i(19));
        curtains.a.a().add(new e());
    }

    private static void startSlidingWindowTimer() {
        if (slidingWindowExecutor == null) {
            slidingWindowExecutor = Executors.newScheduledThreadPool(1, new d(0));
        }
        ScheduledFuture<?> scheduledFuture = slidingWindowTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        slidingWindowTask = slidingWindowExecutor.scheduleWithFixedDelay(new i(18), SLIDING_WINDOW_MS, SLIDING_WINDOW_MS, TimeUnit.MILLISECONDS);
        log.debug("SessionReplay: Sliding window timer started (15 second intervals)");
    }

    public static void stopRecording() {
        if (viewDrawInterceptor != null) {
            uiThreadHandler.post(new i(20));
        }
        curtains.a.a().clear();
    }

    private static void stopSlidingWindowTimer() {
        ScheduledFuture<?> scheduledFuture = slidingWindowTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            slidingWindowTask = null;
            log.debug("SessionReplay: Sliding window timer stopped");
        }
    }

    public static boolean switchModeOnError() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null || sessionReplayModeManager.getCurrentMode() != SessionReplayMode.ERROR || !modeManager.transitionTo(SessionReplayMode.FULL, "ErrorDetected")) {
            return false;
        }
        stopSlidingWindowTimer();
        setTakeFullSnapshot(true);
        persistSrState(true, true);
        return true;
    }

    public static boolean transitionToMode(SessionReplayMode sessionReplayMode, String str) {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null) {
            log.warn("SessionReplay: transitionToMode called but SessionReplay not initialized");
            return false;
        }
        if (sessionReplayModeManager.getCurrentMode() == SessionReplayMode.ERROR && sessionReplayMode == SessionReplayMode.FULL) {
            stopSlidingWindowTimer();
            setTakeFullSnapshot(true);
        }
        return modeManager.transitionTo(sessionReplayMode, str);
    }

    private static void unregisterCallbacks() {
        application.unregisterActivityLifecycleCallbacks(sessionReplayActivityLifecycleCallbacks);
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationBackgrounded(ApplicationStateEvent applicationStateEvent) {
        log.debug("Deleting session replay working file on application backgrounded");
        SessionReplayFileManager sessionReplayFileManager = this.fileManager;
        if (sessionReplayFileManager != null) {
            sessionReplayFileManager.clearWorkingFile();
        }
        SessionReplayImageViewThingy.clearImageCache();
        ComposeImageThingy.clearImageCache();
    }

    @Override // com.newrelic.agent.android.background.ApplicationStateListener
    public void applicationForegrounded(ApplicationStateEvent applicationStateEvent) {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventAdded(AnalyticsEvent analyticsEvent) {
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventEvicted(AnalyticsEvent analyticsEvent) {
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventFlush() {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public boolean onEventOverflow(AnalyticsEvent analyticsEvent) {
        return true;
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueSizeExceeded(int i2) {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onEventQueueTimeExceeded(int i2) {
    }

    @Override // com.newrelic.agent.android.sessionReplay.internal.OnFrameTakenListener
    public void onFrameTaken(@NonNull SessionReplayFrame sessionReplayFrame) {
        SessionReplayProcessor sessionReplayProcessor = processor;
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{sessionReplayFrame}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        ArrayList arrayList2 = new ArrayList(Collections.unmodifiableList(arrayList));
        AtomicBoolean atomicBoolean = takeFullSnapshot;
        List<RRWebEvent> listProcessFrames = sessionReplayProcessor.processFrames(arrayList2, atomicBoolean.get());
        if (isHarvesting.get()) {
            log.audit("Frame received during harvest, buffering for later write");
            this.frameBufferDuringHarvest.add(listProcessFrames);
        } else {
            SessionReplayFileManager sessionReplayFileManager = this.fileManager;
            if (sessionReplayFileManager != null) {
                sessionReplayFileManager.addFrameToFile(listProcessFrames);
            }
        }
        atomicBoolean.set(false);
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null || sessionReplayModeManager.getCurrentMode() == SessionReplayMode.ERROR) {
            log.debug("SessionReplay: Skipping harvest - in Error mode (buffered data not ready)");
            return;
        }
        AgentLog agentLog = log;
        agentLog.debug("Harvest started, reading frames and touch data from file as JSON array");
        JsonArray eventsAsJsonArray = SessionReplayFileManager.readEventsAsJsonArray();
        if (eventsAsJsonArray.isEmpty()) {
            agentLog.debug("No events found in file to process.");
            return;
        }
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (!eventsAsJsonArray.isEmpty()) {
                JsonObject asJsonObject = eventsAsJsonArray.get(0).getAsJsonObject();
                if (asJsonObject.has("timestamp")) {
                    long asLong = asJsonObject.get("timestamp").getAsLong();
                    if (asLong > 0) {
                        jCurrentTimeMillis = asLong;
                    }
                }
            }
            agentLog.debug("Using first event timestamp from file: " + jCurrentTimeMillis);
        } catch (Exception unused) {
            log.warn("Failed to extract first event timestamp");
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            if (!eventsAsJsonArray.isEmpty()) {
                JsonObject asJsonObject2 = eventsAsJsonArray.get(eventsAsJsonArray.size() - 1).getAsJsonObject();
                if (asJsonObject2.has("timestamp")) {
                    long asLong2 = asJsonObject2.get("timestamp").getAsLong();
                    if (asLong2 > 0) {
                        jCurrentTimeMillis2 = asLong2;
                    }
                }
            }
            log.debug("Using last event timestamp from file: " + jCurrentTimeMillis2);
        } catch (Exception unused2) {
            log.warn("Failed to extract last event timestamp, using current time");
        }
        map.put(Constants.SessionReplay.FIRST_TIMESTAMP, Long.valueOf(jCurrentTimeMillis));
        map.put(Constants.SessionReplay.LAST_TIMESTAMP, Long.valueOf(jCurrentTimeMillis2));
        map.put(Constants.SessionReplay.IS_FIRST_CHUNK, Boolean.valueOf(isFirstChunk));
        AgentLog agentLog2 = log;
        StringBuilder sb = new StringBuilder("SessionReplay harvest: ");
        sb.append(eventsAsJsonArray.size());
        sb.append(" events, timestamps [");
        sb.append(jCurrentTimeMillis);
        l.C(jCurrentTimeMillis2, " - ", "], isFirstChunk=", sb);
        sb.append(isFirstChunk);
        agentLog2.info(sb.toString());
        SessionReplayReporter.reportSessionReplayData(new Gson().toJson((JsonElement) eventsAsJsonArray).getBytes(), map);
        this.fileManager.clearWorkingFileWhileRunningSession();
        isFirstChunk = false;
        persistSrState(true, false);
        takeFullSnapshot.set(true);
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestBefore() {
        SessionReplayModeManager sessionReplayModeManager = modeManager;
        if (sessionReplayModeManager == null || sessionReplayModeManager.getCurrentMode() != SessionReplayMode.FULL) {
            return;
        }
        isHarvesting.set(true);
        log.debug("SessionReplay: Harvest started, pausing frame writes");
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestFinalize() {
        isHarvesting.set(false);
        AgentLog agentLog = log;
        agentLog.debug("SessionReplay: Harvest finalized, resuming frame and touch writes");
        if (!this.frameBufferDuringHarvest.isEmpty()) {
            agentLog.debug("Flushing " + this.frameBufferDuringHarvest.size() + " buffered frames to file after harvest");
            for (List<RRWebEvent> list : this.frameBufferDuringHarvest) {
                SessionReplayFileManager sessionReplayFileManager = this.fileManager;
                if (sessionReplayFileManager != null) {
                    sessionReplayFileManager.addFrameToFile(list);
                }
            }
            this.frameBufferDuringHarvest.clear();
        }
        if (this.touchBufferDuringHarvest.isEmpty()) {
            return;
        }
        log.debug("Flushing " + this.touchBufferDuringHarvest.size() + " buffered touch data to file after harvest");
        for (TouchTracker touchTracker : this.touchBufferDuringHarvest) {
            SessionReplayFileManager sessionReplayFileManager2 = this.fileManager;
            if (sessionReplayFileManager2 != null) {
                sessionReplayFileManager2.addTouchToFile(touchTracker);
            }
        }
        this.touchBufferDuringHarvest.clear();
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onShutdown() {
    }

    @Override // com.newrelic.agent.android.analytics.EventListener
    public void onStart(EventManager eventManager) {
    }

    @Override // com.newrelic.agent.android.sessionReplay.touch.OnTouchRecordedListener
    public void onTouchRecorded(TouchTracker touchTracker) {
        if (isHarvesting.get()) {
            log.audit("Touch data received during harvest, buffering for later write");
            this.touchBufferDuringHarvest.add(touchTracker);
        } else {
            SessionReplayFileManager sessionReplayFileManager = this.fileManager;
            if (sessionReplayFileManager != null) {
                sessionReplayFileManager.addTouchToFile(touchTracker);
            }
        }
    }
}
