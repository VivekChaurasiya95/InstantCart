package com.google.firebase.components;

/* JADX INFO: loaded from: classes.dex */
public final class Preconditions {
    public static void checkArgument(boolean z, String str) {
        if (z) {
            return;
        }
        com.google.gson.internal.c.t(str);
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        com.google.gson.internal.c.s(str);
        return null;
    }

    public static void checkState(boolean z, String str) {
        if (z) {
            return;
        }
        defpackage.e.f(str);
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }
}
