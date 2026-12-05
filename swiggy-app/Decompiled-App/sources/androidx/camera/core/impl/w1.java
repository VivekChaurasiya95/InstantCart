package androidx.camera.core.impl;

import android.util.Range;

/* JADX INFO: loaded from: classes3.dex */
public interface w1 extends androidx.camera.core.internal.l, o0 {
    public static final c B0;
    public static final c D0;
    public static final c E0;
    public static final c F0;
    public static final c G0;
    public static final c H0;
    public static final c v0 = new c("camerax.core.useCase.defaultSessionConfig", o1.class, null);
    public static final c w0 = new c("camerax.core.useCase.defaultCaptureConfig", c0.class, null);
    public static final c x0 = new c("camerax.core.useCase.sessionConfigUnpacker", androidx.camera.camera2.internal.e1.class, null);
    public static final c y0 = new c("camerax.core.useCase.captureConfigUnpacker", androidx.camera.camera2.internal.m0.class, null);
    public static final c z0;

    static {
        Class cls = Integer.TYPE;
        z0 = new c("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        B0 = new c("camerax.core.useCase.targetFrameRate", Range.class, null);
        Class cls2 = Boolean.TYPE;
        D0 = new c("camerax.core.useCase.zslDisabled", cls2, null);
        E0 = new c("camerax.core.useCase.highResolutionDisabled", cls2, null);
        F0 = new c("camerax.core.useCase.captureType", UseCaseConfigFactory$CaptureType.class, null);
        G0 = new c("camerax.core.useCase.previewStabilizationMode", cls, null);
        H0 = new c("camerax.core.useCase.videoStabilizationMode", cls, null);
    }

    default int s() {
        return ((Integer) i(G0, 0)).intValue();
    }

    default UseCaseConfigFactory$CaptureType x() {
        return (UseCaseConfigFactory$CaptureType) e(F0);
    }
}
