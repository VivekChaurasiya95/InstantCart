package com.newrelic.agent.android.stores;

import android.content.Context;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.crash.Crash;
import com.newrelic.agent.android.crash.CrashStore;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FileCrashStore extends AbstractFileStore<Crash> implements CrashStore {
    public static final String DIR_NAME = "nr_crash_cache";
    public static final String LEGACY_PREFS_NAME = "NRCrashStore";

    public FileCrashStore(Context context, AgentConfiguration agentConfiguration) {
        super(context, DIR_NAME, resolveCap(agentConfiguration), MetricNames.SUPPORTABILITY_CRASH_REMOVED_EVICTED, MetricNames.SUPPORTABILITY_CRASH_CORRUPTED, "FileCrashStore");
    }

    private static int resolveCap(AgentConfiguration agentConfiguration) {
        int maxCachedCrashCount = agentConfiguration.getMaxCachedCrashCount();
        if (maxCachedCrashCount > 0) {
            return maxCachedCrashCount;
        }
        return Integer.MAX_VALUE;
    }

    @Override // com.newrelic.agent.android.crash.CrashStore, com.newrelic.agent.android.payload.PayloadStore
    public void clear() {
        clearInternal();
    }

    @Override // com.newrelic.agent.android.crash.CrashStore, com.newrelic.agent.android.payload.PayloadStore
    public int count() {
        return countInternal();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.crash.CrashStore, com.newrelic.agent.android.payload.PayloadStore
    public void delete(Crash crash) {
        if (crash == null || crash.getUuid() == null) {
            return;
        }
        deleteInternal(crash.getUuid().toString());
    }

    @Override // com.newrelic.agent.android.crash.CrashStore, com.newrelic.agent.android.payload.PayloadStore
    public List<Crash> fetchAll() {
        return fetchAllInternal();
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String keyOf(Crash crash) {
        return crash.getUuid().toString();
    }

    public void migrateFromSharedPrefs(Context context, String str) {
        try {
            Map<String, ?> all = context.getSharedPreferences(str, 0).getAll();
            if (all != null && !all.isEmpty()) {
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        try {
                            storeInternal(Crash.crashFromJsonString((String) value));
                        } catch (Exception e2) {
                            AbstractFileStore.log.debug("FileCrashStore.migrateFromSharedPrefs: skipping corrupt entry [" + entry.getKey() + "]: " + e2);
                            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_CRASH_CORRUPTED);
                        }
                    }
                }
            }
        } catch (Exception e3) {
            AbstractFileStore.log.error("FileCrashStore.migrateFromSharedPrefs: ", e3);
        }
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String serialize(Crash crash) {
        JsonObject jsonObjectAsJsonObject = crash.asJsonObject();
        jsonObjectAsJsonObject.add("uploadCount", SafeJsonPrimitive.factory(Integer.valueOf(crash.getUploadCount())));
        return jsonObjectAsJsonObject.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.crash.CrashStore, com.newrelic.agent.android.payload.PayloadStore
    public boolean store(Crash crash) {
        if (crash == null) {
            return false;
        }
        StatsEngine.get().inc(MetricNames.SUPPORTABILITY_CRASH_SIZE_UNCOMPRESSED, serialize(crash).length());
        return storeInternal(crash);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public Crash deserialize(String str, String str2) {
        return Crash.crashFromJsonString(str2);
    }
}
