package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: classes4.dex */
public class RecordedTouchData {
    public int actionType;
    public int originatingViewId;
    public long timestamp;
    public float xCoordinate;
    public float yCoordinate;

    public RecordedTouchData(int i2, int i3, float f2, float f3, long j2) {
        this.actionType = i2;
        this.originatingViewId = i3;
        this.xCoordinate = f2;
        this.yCoordinate = f3;
        this.timestamp = j2;
    }
}
