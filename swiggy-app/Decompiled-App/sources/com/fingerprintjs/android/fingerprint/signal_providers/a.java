package com.fingerprintjs.android.fingerprint.signal_providers;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16462a;

    static {
        int[] iArr = new int[StabilityLevel.values().length];
        try {
            iArr[StabilityLevel.STABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[StabilityLevel.OPTIMAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[StabilityLevel.UNIQUE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f16462a = iArr;
    }
}
