package in.swiggy.kmm.asseturlbuilder.v2.transformer.core;

import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f84741a;

    static {
        int[] iArr = new int[NetworkQuality.values().length];
        try {
            iArr[NetworkQuality.POOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NetworkQuality.MODERATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NetworkQuality.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NetworkQuality.GOOD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[NetworkQuality.EXCELLENT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f84741a = iArr;
    }
}
