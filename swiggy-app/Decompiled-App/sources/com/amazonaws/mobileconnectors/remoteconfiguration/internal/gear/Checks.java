package com.amazonaws.mobileconnectors.remoteconfiguration.internal.gear;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes3.dex */
public final class Checks {
    public static void checkArgument(boolean z, String str) {
        if (z) {
            return;
        }
        c.t(str);
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        c.s(str);
    }
}
