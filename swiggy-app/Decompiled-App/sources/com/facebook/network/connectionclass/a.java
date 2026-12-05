package com.facebook.network.connectionclass;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16361a;

    static {
        int[] iArr = new int[ConnectionQuality.values().length];
        f16361a = iArr;
        try {
            iArr[ConnectionQuality.POOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f16361a[ConnectionQuality.MODERATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f16361a[ConnectionQuality.GOOD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f16361a[ConnectionQuality.EXCELLENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
