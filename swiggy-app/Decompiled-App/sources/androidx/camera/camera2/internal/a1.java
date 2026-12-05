package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f915a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.core.s0 f917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i.c f918e;

    public a1(q qVar, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.utils.executor.d dVar, i.c cVar) {
        this.f915a = qVar;
        this.b = kVar;
        this.f916c = dVar;
        this.f918e = cVar;
        androidx.camera.core.s0 s0Var = qVar.q;
        Objects.requireNonNull(s0Var);
        this.f917d = s0Var;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final com.google.common.util.concurrent.j a(TotalCaptureResult totalCaptureResult) {
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
        AtomicReference atomicReference = new AtomicReference();
        final androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = l.class;
        try {
            atomicReference.set(new androidx.camera.core.t0() { // from class: androidx.camera.camera2.internal.z0
                @Override // androidx.camera.core.t0
                public final void d() {
                    in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
                    jVar.b(null);
                }
            });
            jVar.f8880a = "OnScreenFlashUiApplied";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        androidx.concurrent.futures.j jVar2 = new androidx.concurrent.futures.j();
        jVar2.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar2 = new androidx.concurrent.futures.m(jVar2);
        jVar2.b = mVar2;
        jVar2.f8880a = l.class;
        int i2 = 1;
        try {
            in.swiggy.android.dodineoutwidgets.di.a.C().execute(new h(i2, this, atomicReference, jVar2));
            jVar2.f8880a = "OnScreenFlashStart";
        } catch (Exception e3) {
            mVar2.a(e3);
        }
        androidx.camera.core.impl.utils.futures.d dVarA = androidx.camera.core.impl.utils.futures.d.a(mVar2);
        y0 y0Var = new y0(this, 0);
        Executor executor = this.b;
        androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(dVarA, y0Var, executor), new y0(this, i2), executor), new w(i2, this, mVar), executor), new y0(this, 2), executor), new y0(this, 3), executor);
        androidx.appcompat.app.c0 c0Var = new androidx.appcompat.app.c0(10);
        return androidx.camera.core.impl.utils.futures.k.f(bVarF, new i.c(c0Var, 8), in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    @Override // androidx.camera.camera2.internal.w0
    public final boolean b() {
        return false;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final void c() {
        q qVar = this.f915a;
        a2 a2Var = qVar.f1173h;
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
        if (this.f918e.M()) {
            qVar.o(false);
        }
        a2Var.c(false).addListener(new i(1), this.b);
        a2Var.a(false, true);
        androidx.camera.core.impl.utils.executor.d dVarC = in.swiggy.android.dodineoutwidgets.di.a.C();
        androidx.camera.core.s0 s0Var = this.f917d;
        Objects.requireNonNull(s0Var);
        dVarC.execute(new x(s0Var, 4));
    }
}
