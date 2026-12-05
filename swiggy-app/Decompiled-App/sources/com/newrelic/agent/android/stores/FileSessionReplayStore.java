package com.newrelic.agent.android.stores;

import android.content.Context;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.sessionReplay.SessionReplayStore;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileSessionReplayStore extends AbstractFileStore<Object> implements SessionReplayStore<Object> {
    public static final String DIR_NAME = "nr_session_replay_cache";
    static final String FIXED_KEY = "session_replay_frame";

    public FileSessionReplayStore(Context context) {
        super(context, DIR_NAME, 1, null, null, "FileSessionReplayStore");
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public void clear() {
        clearInternal();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public int count() {
        return countInternal();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public void delete(Object obj) {
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public Object deserialize(String str, String str2) {
        return str2;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public List<Object> fetchAll() {
        return fetchAllInternal();
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String keyOf(Object obj) {
        return FIXED_KEY;
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String serialize(Object obj) {
        return obj.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayStore, com.newrelic.agent.android.payload.PayloadStore
    public boolean store(Object obj) {
        if (obj == null) {
            return false;
        }
        return storeInternal(obj);
    }
}
