package com.facebook.appevents.ml;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16189a;

    static {
        int[] iArr = new int[ModelManager$Task.values().length];
        try {
            iArr[ModelManager$Task.MTML_INTEGRITY_DETECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ModelManager$Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f16189a = iArr;
    }
}
