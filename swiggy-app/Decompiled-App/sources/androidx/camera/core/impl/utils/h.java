package androidx.camera.core.impl.utils;

import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1605a;

    static {
        int[] iArr = new int[CameraCaptureMetaData$FlashState.values().length];
        f1605a = iArr;
        try {
            iArr[CameraCaptureMetaData$FlashState.READY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1605a[CameraCaptureMetaData$FlashState.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1605a[CameraCaptureMetaData$FlashState.FIRED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
