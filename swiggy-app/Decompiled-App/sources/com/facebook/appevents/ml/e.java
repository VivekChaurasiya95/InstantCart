package com.facebook.appevents.ml;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16197a;

    static {
        int[] iArr = new int[ModelManager$Task.values().length];
        try {
            iArr[ModelManager$Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ModelManager$Task.MTML_INTEGRITY_DETECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f16197a = iArr;
    }
}
