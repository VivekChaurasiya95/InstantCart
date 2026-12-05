package com.fingerprintjs.android.fingerprint.tools;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16464a;

    static {
        int[] iArr = new int[Fingerprinter$Version.values().length];
        try {
            iArr[Fingerprinter$Version.V_1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f16464a = iArr;
    }
}
