package com.google.firebase.platforminfo;

import kotlin.h;

/* JADX INFO: loaded from: classes.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            h.f87381c.getClass();
            return "2.4.0";
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
