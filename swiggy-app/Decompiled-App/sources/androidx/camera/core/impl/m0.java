package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 implements w1, p0, androidx.camera.core.internal.m {
    public static final c b = new c("camerax.core.imageAnalysis.backpressureStrategy", androidx.camera.core.e0.class, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f1495c = new c("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f1496d = new c("camerax.core.imageAnalysis.imageReaderProxyProvider", androidx.camera.core.y0.class, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f1497e = new c("camerax.core.imageAnalysis.outputImageFormat", androidx.camera.core.h0.class, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f1498f = new c("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f1499g = new c("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f1500a;

    public m0(a1 a1Var) {
        this.f1500a = a1Var;
    }

    @Override // androidx.camera.core.impl.g1
    public final e0 k() {
        return this.f1500a;
    }

    @Override // androidx.camera.core.impl.o0
    public final int l() {
        return 35;
    }
}
