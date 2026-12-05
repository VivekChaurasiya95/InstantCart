package com.newrelic.agent.android.sessionReplay.models.IncrementalEvent;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebInputData extends RRWebIncrementalData {
    public int id;
    public boolean isChecked;
    public String text;

    public RRWebInputData(int i2, String str, boolean z) {
        this.source = 5;
        this.id = i2;
        this.text = str;
        this.isChecked = z;
    }
}
