package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.payload.PayloadStore;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface OfflineSessionReplayStore extends PayloadStore<OfflineSessionReplayPayload> {
    @Override // com.newrelic.agent.android.payload.PayloadStore
    void clear();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    int count();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    void delete(OfflineSessionReplayPayload offlineSessionReplayPayload);

    @Override // com.newrelic.agent.android.payload.PayloadStore
    List<OfflineSessionReplayPayload> fetchAll();

    @Override // com.newrelic.agent.android.payload.PayloadStore
    boolean store(OfflineSessionReplayPayload offlineSessionReplayPayload);
}
