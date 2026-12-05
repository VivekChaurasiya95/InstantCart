package com.airbnb.lottie.network;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f14455a;

    static {
        int[] iArr = new int[FileExtension.values().length];
        f14455a = iArr;
        try {
            iArr[FileExtension.ZIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f14455a[FileExtension.GZIP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
