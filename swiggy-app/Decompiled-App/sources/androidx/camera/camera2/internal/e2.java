package androidx.camera.camera2.internal;

import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 implements androidx.camera.core.impl.w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.v0 f1060a;

    public e2() {
        androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
        v0VarJ.r(androidx.camera.core.impl.w1.x0, new e1());
        v0VarJ.r(androidx.camera.core.impl.o0.i0, 34);
        v0VarJ.r(androidx.camera.core.internal.l.K0, f2.class);
        v0VarJ.r(androidx.camera.core.internal.l.J0, f2.class.getCanonicalName() + "-" + UUID.randomUUID());
        this.f1060a = v0VarJ;
    }

    @Override // androidx.camera.core.impl.g1
    public final androidx.camera.core.impl.e0 k() {
        return this.f1060a;
    }

    @Override // androidx.camera.core.impl.w1
    public final UseCaseConfigFactory$CaptureType x() {
        return UseCaseConfigFactory$CaptureType.METERING_REPEATING;
    }
}
