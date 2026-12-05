package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import com.payu.threedsui.constants.UIConstant;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f943a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f944c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f947f;

    public c1(q qVar, int i2, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.utils.executor.d dVar, boolean z) {
        this.f943a = qVar;
        this.b = i2;
        this.f945d = kVar;
        this.f946e = dVar;
        this.f947f = z;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final com.google.common.util.concurrent.j a(TotalCaptureResult totalCaptureResult) {
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + d1.g(this.b, totalCaptureResult));
        if (d1.g(this.b, totalCaptureResult)) {
            if (!this.f943a.r) {
                in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "Turn on torch");
                final int i2 = 1;
                this.f944c = true;
                androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
                jVar.f8881c = new androidx.concurrent.futures.o();
                androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
                jVar.b = mVar;
                jVar.f8880a = l.class;
                try {
                    this.f943a.f1175j.a(jVar, true);
                    jVar.f8880a = "TorchOn";
                } catch (Exception e2) {
                    mVar.a(e2);
                }
                androidx.camera.core.impl.utils.futures.d dVarA = androidx.camera.core.impl.utils.futures.d.a(mVar);
                final int i3 = 0;
                return androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.k.f(dVarA, new androidx.camera.core.impl.utils.futures.a(this) { // from class: androidx.camera.camera2.internal.b1
                    public final /* synthetic */ c1 b;

                    {
                        this.b = this;
                    }

                    @Override // androidx.camera.core.impl.utils.futures.a
                    public final com.google.common.util.concurrent.j apply(Object obj) {
                        int i4 = i3;
                        c1 c1Var = this.b;
                        switch (i4) {
                            case 0:
                                return c1Var.f947f ? c1Var.f943a.f1173h.e() : androidx.camera.core.impl.utils.futures.m.f1593c;
                            default:
                                ScheduledExecutorService scheduledExecutorService = c1Var.f946e;
                                q qVar = c1Var.f943a;
                                x0 x0Var = new x0(new androidx.appcompat.app.c0(12));
                                qVar.m(x0Var);
                                k kVar = new k(7, qVar, x0Var);
                                androidx.camera.core.impl.utils.executor.k kVar2 = qVar.f1168c;
                                androidx.concurrent.futures.m mVar2 = x0Var.b;
                                mVar2.addListener(kVar, kVar2);
                                return in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.h(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, mVar2, scheduledExecutorService, 0));
                        }
                    }
                }, this.f945d), new androidx.camera.core.impl.utils.futures.a(this) { // from class: androidx.camera.camera2.internal.b1
                    public final /* synthetic */ c1 b;

                    {
                        this.b = this;
                    }

                    @Override // androidx.camera.core.impl.utils.futures.a
                    public final com.google.common.util.concurrent.j apply(Object obj) {
                        int i4 = i2;
                        c1 c1Var = this.b;
                        switch (i4) {
                            case 0:
                                return c1Var.f947f ? c1Var.f943a.f1173h.e() : androidx.camera.core.impl.utils.futures.m.f1593c;
                            default:
                                ScheduledExecutorService scheduledExecutorService = c1Var.f946e;
                                q qVar = c1Var.f943a;
                                x0 x0Var = new x0(new androidx.appcompat.app.c0(12));
                                qVar.m(x0Var);
                                k kVar = new k(7, qVar, x0Var);
                                androidx.camera.core.impl.utils.executor.k kVar2 = qVar.f1168c;
                                androidx.concurrent.futures.m mVar2 = x0Var.b;
                                mVar2.addListener(kVar, kVar2);
                                return in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.h(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, mVar2, scheduledExecutorService, 0));
                        }
                    }
                }, this.f945d), new i.c(new androidx.appcompat.app.c0(10), 8), in.swiggy.android.dodineoutwidgets.di.a.m());
            }
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "Torch already on, not turn on");
        }
        return androidx.camera.core.impl.utils.futures.k.c(Boolean.FALSE);
    }

    @Override // androidx.camera.camera2.internal.w0
    public final boolean b() {
        return this.b == 0;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final void c() {
        if (this.f944c) {
            q qVar = this.f943a;
            qVar.f1175j.a(null, false);
            in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "Turning off torch");
            if (this.f947f) {
                qVar.f1173h.a(false, true);
            }
        }
    }
}
