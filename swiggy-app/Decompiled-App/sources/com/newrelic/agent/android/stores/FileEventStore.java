package com.newrelic.agent.android.stores;

import android.content.Context;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.analytics.AnalyticsEventStore;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.NamedThreadFactory;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class FileEventStore extends AbstractFileStore<AnalyticsEvent> implements AnalyticsEventStore {
    public static final String DIR_NAME = "nr_event_cache";
    private final ExecutorService writeExecutor;

    public FileEventStore(Context context, AgentConfiguration agentConfiguration) {
        super(context, DIR_NAME, resolveCap(agentConfiguration), MetricNames.SUPPORTABILITY_EVENT_STORE_EVICTED, MetricNames.SUPPORTABILITY_EVENT_STORE_CORRUPTED, "FileEventStore");
        this.writeExecutor = Executors.newSingleThreadExecutor(new NamedThreadFactory("EventStoreWriter"));
    }

    private static int resolveCap(AgentConfiguration agentConfiguration) {
        int maxCachedEventCount = agentConfiguration.getMaxCachedEventCount();
        if (maxCachedEventCount > 0) {
            return maxCachedEventCount;
        }
        return 1000;
    }

    public boolean awaitWrites(long j2) {
        try {
            this.writeExecutor.submit(new Runnable() { // from class: com.newrelic.agent.android.stores.FileEventStore.3
                @Override // java.lang.Runnable
                public void run() {
                }
            }).get(j2, TimeUnit.MILLISECONDS);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.newrelic.agent.android.analytics.AnalyticsEventStore, com.newrelic.agent.android.payload.PayloadStore
    public void clear() {
        clearInternal();
    }

    @Override // com.newrelic.agent.android.analytics.AnalyticsEventStore, com.newrelic.agent.android.payload.PayloadStore
    public int count() {
        return countInternal();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.analytics.AnalyticsEventStore, com.newrelic.agent.android.payload.PayloadStore
    public void delete(final AnalyticsEvent analyticsEvent) {
        if (analyticsEvent == null) {
            return;
        }
        this.writeExecutor.execute(new Runnable() { // from class: com.newrelic.agent.android.stores.FileEventStore.2
            @Override // java.lang.Runnable
            public void run() {
                FileEventStore.this.deleteInternal(analyticsEvent.getEventUUID());
            }
        });
    }

    @Override // com.newrelic.agent.android.analytics.AnalyticsEventStore, com.newrelic.agent.android.payload.PayloadStore
    public List<AnalyticsEvent> fetchAll() {
        return fetchAllInternal();
    }

    @Override // com.newrelic.agent.android.analytics.AnalyticsEventStore
    public void flush(long j2) {
        awaitWrites(j2);
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String serialize(AnalyticsEvent analyticsEvent) {
        return analyticsEvent.asJsonObject().toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.analytics.AnalyticsEventStore, com.newrelic.agent.android.payload.PayloadStore
    public boolean store(final AnalyticsEvent analyticsEvent) {
        if (analyticsEvent == null) {
            return false;
        }
        this.writeExecutor.execute(new Runnable() { // from class: com.newrelic.agent.android.stores.FileEventStore.1
            @Override // java.lang.Runnable
            public void run() {
                StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_EVENT_SIZE_UNCOMPRESSED, FileEventStore.this.serialize(analyticsEvent).length());
                FileEventStore.this.storeInternal(analyticsEvent);
            }
        });
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public AnalyticsEvent deserialize(String str, String str2) {
        return AnalyticsEvent.eventFromJsonString(str, str2);
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String keyOf(AnalyticsEvent analyticsEvent) {
        return analyticsEvent.getEventUUID();
    }
}
