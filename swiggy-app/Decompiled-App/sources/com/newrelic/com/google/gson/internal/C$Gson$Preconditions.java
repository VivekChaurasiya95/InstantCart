package com.newrelic.com.google.gson.internal;

import kotlinx.io.a;

/* JADX INFO: renamed from: com.newrelic.com.google.gson.internal.$Gson$Preconditions, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class C$Gson$Preconditions {
    private C$Gson$Preconditions() {
        throw new UnsupportedOperationException();
    }

    public static void checkArgument(boolean z) {
        if (z) {
            return;
        }
        a.w();
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }
}
