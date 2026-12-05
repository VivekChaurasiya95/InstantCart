package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes3.dex */
public enum ShapeTrimPath$Type {
    SIMULTANEOUSLY,
    INDIVIDUALLY;

    public static ShapeTrimPath$Type forId(int i2) {
        if (i2 == 1) {
            return SIMULTANEOUSLY;
        }
        if (i2 == 2) {
            return INDIVIDUALLY;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown trim path type "));
        return null;
    }
}
