package com.google.net.cronet.okhttptransport;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f23474a;

    static {
        int[] iArr = new int[UploadBodyDataBroker$ReadResult.values().length];
        f23474a = iArr;
        try {
            iArr[UploadBodyDataBroker$ReadResult.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f23474a[UploadBodyDataBroker$ReadResult.END_OF_BODY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
