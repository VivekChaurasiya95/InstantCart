package com.airbnb.lottie.model.content;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes3.dex */
public enum ShapeStroke$LineCapType {
    BUTT,
    ROUND,
    UNKNOWN;

    public Paint.Cap toPaintCap() {
        int i2 = p.f14404a[ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
        }
        return Paint.Cap.BUTT;
    }
}
