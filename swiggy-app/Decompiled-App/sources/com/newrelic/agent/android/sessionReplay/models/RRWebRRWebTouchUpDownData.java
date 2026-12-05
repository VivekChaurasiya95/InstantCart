package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebRRWebTouchUpDownData implements RRWebTouchData {
    public int id;
    public int source;
    public int type;
    public float x;
    public float y;

    public RRWebRRWebTouchUpDownData(int i2, int i3, int i4, float f2, float f3) {
        this.source = i2;
        this.type = i3;
        this.id = i4;
        this.x = f2;
        this.y = f3;
    }
}
