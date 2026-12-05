package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.core.impl.SurfaceConfig$ConfigType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1029a;

    static {
        int[] iArr = new int[SurfaceConfig$ConfigType.values().length];
        f1029a = iArr;
        try {
            iArr[SurfaceConfig$ConfigType.PRIV.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1029a[SurfaceConfig$ConfigType.YUV.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1029a[SurfaceConfig$ConfigType.JPEG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
