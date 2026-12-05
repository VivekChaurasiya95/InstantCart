package com.bureauidx.globalfpid;

/* JADX INFO: loaded from: classes3.dex */
public final class GlobalFPID {
    static {
        System.loadLibrary("globalfpid");
    }

    private GlobalFPID() {
    }

    public static native boolean h1();

    public static native String[] h2();

    public static native String q1();

    public static native String q2();

    public static native String q3();

    public static native boolean q4();

    public static native boolean q5();

    public static native boolean q6();

    public static native boolean q7();

    public static native boolean q8();
}
