package com.google.net.cronet.okhttptransport;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f23460a;

    static {
        int[] iArr = new int[OkHttpBridgeRequestCallback$CallbackStep.values().length];
        f23460a = iArr;
        try {
            iArr[OkHttpBridgeRequestCallback$CallbackStep.ON_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f23460a[OkHttpBridgeRequestCallback$CallbackStep.ON_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f23460a[OkHttpBridgeRequestCallback$CallbackStep.ON_CANCELED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f23460a[OkHttpBridgeRequestCallback$CallbackStep.ON_READ_COMPLETED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
