package com.airbnb.lottie.compose;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f14237a;

    static {
        int[] iArr = new int[LottieCancellationBehavior.values().length];
        try {
            iArr[LottieCancellationBehavior.OnIterationFinish.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LottieCancellationBehavior.Immediately.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f14237a = iArr;
    }
}
