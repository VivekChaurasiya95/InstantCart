package com.fingerprintjs.android.fingerprint;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f16428a = 0;

    static {
        Fingerprinter$Version.Companion.getClass();
        Fingerprinter$Version.V_4.getIntValue();
    }

    public static final c a(Context context) {
        context.getClass();
        return new c(new FingerprinterFactory$createFingerprinter$1(context));
    }
}
