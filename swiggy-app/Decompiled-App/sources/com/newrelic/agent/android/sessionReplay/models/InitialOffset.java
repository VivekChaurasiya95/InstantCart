package com.newrelic.agent.android.sessionReplay.models;

/* JADX INFO: loaded from: classes4.dex */
public class InitialOffset {
    public int left;
    public int top;

    public InitialOffset(int i2, int i3) {
        this.top = i2;
        this.left = i3;
    }

    public int getLeft() {
        return this.left;
    }

    public int getTop() {
        return this.top;
    }

    public void setLeft(int i2) {
        this.left = i2;
    }

    public void setTop(int i2) {
        this.top = i2;
    }
}
