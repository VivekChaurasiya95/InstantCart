package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayRoot {
    public Data data;
    public long timestamp;
    public int type;

    public SessionReplayRoot(int i2, Data data, long j2) {
        this.type = i2;
        this.data = data;
        this.timestamp = j2;
    }

    public Data getData() {
        return this.data;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getType() {
        return this.type;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setTimestamp(long j2) {
        this.timestamp = j2;
    }

    public void setType(int i2) {
        this.type = i2;
    }
}
