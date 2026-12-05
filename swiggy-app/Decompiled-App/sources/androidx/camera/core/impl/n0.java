package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements w1, p0, androidx.camera.core.internal.g {
    public static final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f1501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f1502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f1503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f1504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f1505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f1506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f1507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f1508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f1509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f1510l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f1511a;

    static {
        Class cls = Integer.TYPE;
        b = new c("camerax.core.imageCapture.captureMode", cls, null);
        f1501c = new c("camerax.core.imageCapture.flashMode", cls, null);
        f1502d = new c("camerax.core.imageCapture.captureBundle", androidx.camera.core.v.class, null);
        f1503e = new c("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        f1504f = new c("camerax.core.imageCapture.outputFormat", Integer.class, null);
        f1505g = new c("camerax.core.imageCapture.imageReaderProxyProvider", androidx.camera.core.y0.class, null);
        f1506h = new c("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        f1507i = new c("camerax.core.imageCapture.flashType", cls, null);
        f1508j = new c("camerax.core.imageCapture.jpegCompressionQuality", cls, null);
        f1509k = new c("camerax.core.imageCapture.screenFlash", androidx.camera.core.s0.class, null);
        f1510l = new c("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public n0(a1 a1Var) {
        this.f1511a = a1Var;
    }

    @Override // androidx.camera.core.impl.g1
    public final e0 k() {
        return this.f1511a;
    }

    @Override // androidx.camera.core.impl.o0
    public final int l() {
        return ((Integer) e(o0.i0)).intValue();
    }
}
