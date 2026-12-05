package com.bureau.checkRoot;

import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import io.michaelrocks.paranoid.Deobfuscator$checkRoot$Release;

/* JADX INFO: loaded from: classes3.dex */
public class VerifyRootNative {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f15683a;

    static {
        try {
            System.loadLibrary(Deobfuscator$checkRoot$Release.getString(-3544614585L));
            f15683a = true;
        } catch (UnsatisfiedLinkError e2) {
            h.m(e2);
        }
    }

    public native int checkForRoot(Object[] objArr);

    public native int setLogDebugMessages(boolean z);
}
