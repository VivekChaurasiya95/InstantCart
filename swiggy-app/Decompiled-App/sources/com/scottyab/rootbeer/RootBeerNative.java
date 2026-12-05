package com.scottyab.rootbeer;

import in.swiggy.android.dish.dishviewmodels.s;

/* JADX INFO: loaded from: classes4.dex */
public class RootBeerNative {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f25432a;

    static {
        try {
            System.loadLibrary("toolChecker");
            f25432a = true;
        } catch (UnsatisfiedLinkError e2) {
            s.p(e2);
        }
    }

    public native int checkForRoot(Object[] objArr);

    public native int setLogDebugMessages(boolean z);
}
