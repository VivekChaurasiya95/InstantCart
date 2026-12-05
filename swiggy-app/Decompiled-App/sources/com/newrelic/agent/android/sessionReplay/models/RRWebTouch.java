package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebTouch implements RRWebEvent {
    public RRWebTouchData data;
    public long timestamp;
    public int type;

    public RRWebTouch(long j2, int i2, RRWebTouchData rRWebTouchData) {
        this.timestamp = j2;
        this.type = i2;
        this.data = rRWebTouchData;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.RRWebEvent
    public long getTimestamp() {
        return this.timestamp;
    }
}
