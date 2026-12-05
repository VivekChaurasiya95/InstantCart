package com.newrelic.agent.android.sessioncontext;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface SessionContextStore {
    void clear();

    int count();

    void delete(String str);

    List<SessionManifest> fetchAll();

    SessionManifest get(String str);

    void updateExitReason(String str, int i2);

    void updateSessionReplayState(String str, boolean z, boolean z2);

    boolean upsert(SessionManifest sessionManifest);
}
