package com.facebook.internal.instrument;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16287a;

    static {
        int[] iArr = new int[InstrumentData$Type.values().length];
        try {
            iArr[InstrumentData$Type.Analysis.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[InstrumentData$Type.AnrReport.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[InstrumentData$Type.CrashReport.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[InstrumentData$Type.CrashShield.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[InstrumentData$Type.ThreadCheck.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f16287a = iArr;
    }
}
