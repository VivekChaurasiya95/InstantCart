package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f14556a;

    static {
        int[] iArr = new int[OffscreenLayer$RenderStrategy.values().length];
        f14556a = iArr;
        try {
            iArr[OffscreenLayer$RenderStrategy.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f14556a[OffscreenLayer$RenderStrategy.SAVE_LAYER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f14556a[OffscreenLayer$RenderStrategy.BITMAP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f14556a[OffscreenLayer$RenderStrategy.RENDER_NODE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
