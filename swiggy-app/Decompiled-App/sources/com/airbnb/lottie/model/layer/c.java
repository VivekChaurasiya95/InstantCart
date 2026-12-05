package com.airbnb.lottie.model.layer;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f14436a;

    static {
        int[] iArr = new int[Layer$MatteType.values().length];
        f14436a = iArr;
        try {
            iArr[Layer$MatteType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f14436a[Layer$MatteType.INVERT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
