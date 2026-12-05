package com.newrelic.agent.android.stores;

import android.content.Context;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.sessionReplay.OfflineSessionReplayPayload;
import com.newrelic.agent.android.sessionReplay.OfflineSessionReplayStore;
import com.newrelic.com.google.gson.JsonParser;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileOfflineSessionReplayStore extends AbstractFileStore<OfflineSessionReplayPayload> implements OfflineSessionReplayStore {
    public static final String DIR_NAME = "nr_offline_session_replay_cache";
    public static final int MAX_COUNT = 50;

    public FileOfflineSessionReplayStore(Context context) {
        super(context, DIR_NAME, 50, MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_EVICTED, MetricNames.SUPPORTABILITY_SESSION_REPLAY_OFFLINE_CORRUPTED, "FileOfflineSessionReplayStore");
    }

    @Override // com.newrelic.agent.android.sessionReplay.OfflineSessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public void clear() {
        clearInternal();
    }

    @Override // com.newrelic.agent.android.sessionReplay.OfflineSessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public int count() {
        return countInternal();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.sessionReplay.OfflineSessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public void delete(OfflineSessionReplayPayload offlineSessionReplayPayload) {
        if (offlineSessionReplayPayload == null) {
            return;
        }
        deleteInternal(keyOf(offlineSessionReplayPayload));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public OfflineSessionReplayPayload deserialize(String str, String str2) {
        return OfflineSessionReplayPayload.fromJsonObject(JsonParser.parseString(str2).getAsJsonObject());
    }

    @Override // com.newrelic.agent.android.sessionReplay.OfflineSessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public List<OfflineSessionReplayPayload> fetchAll() {
        return fetchAllInternal();
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String serialize(OfflineSessionReplayPayload offlineSessionReplayPayload) {
        return offlineSessionReplayPayload.asJsonObject().toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.sessionReplay.OfflineSessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public boolean store(OfflineSessionReplayPayload offlineSessionReplayPayload) {
        if (offlineSessionReplayPayload == null) {
            return false;
        }
        return storeInternal(offlineSessionReplayPayload);
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String keyOf(OfflineSessionReplayPayload offlineSessionReplayPayload) {
        return offlineSessionReplayPayload.getUuid();
    }
}
