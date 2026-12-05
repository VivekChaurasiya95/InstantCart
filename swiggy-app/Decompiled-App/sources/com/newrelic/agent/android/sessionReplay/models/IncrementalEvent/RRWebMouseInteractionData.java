package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebMouseInteractionData extends RRWebIncrementalData {
    public int id;
    public int type;
    public float x;
    public float y;

    public RRWebMouseInteractionData(int i2, int i3, float f2, float f3) {
        this.source = 6;
        this.type = i2;
        this.id = i3;
        this.x = f2;
        this.y = f3;
    }
}
