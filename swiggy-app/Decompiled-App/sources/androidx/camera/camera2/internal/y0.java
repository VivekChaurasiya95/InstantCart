package androidx.camera.camera2.internal;

import com.payu.threedsui.constants.UIConstant;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y0 implements androidx.camera.core.impl.utils.futures.a, androidx.concurrent.futures.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1272a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ y0(a1 a1Var, int i2) {
        this.f1272a = i2;
        this.b = a1Var;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        int i2 = this.f1272a;
        a1 a1Var = this.b;
        switch (i2) {
            case 0:
                return a1Var.f915a.f1173h.c(true);
            case 1:
                return in.swiggy.android.network.interceptors.v.p(new y0(a1Var, 4));
            case 2:
                return a1Var.f915a.f1173h.e();
            default:
                ScheduledExecutorService scheduledExecutorService = a1Var.f916c;
                q qVar = a1Var.f915a;
                x0 x0Var = new x0(new androidx.appcompat.app.c0(11));
                qVar.m(x0Var);
                k kVar = new k(7, qVar, x0Var);
                androidx.camera.core.impl.utils.executor.k kVar2 = qVar.f1168c;
                androidx.concurrent.futures.m mVar = x0Var.b;
                mVar.addListener(kVar, kVar2);
                return in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.h(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, mVar, scheduledExecutorService, 0));
        }
    }

    @Override // androidx.concurrent.futures.k
    public Object attachCompleter(androidx.concurrent.futures.j jVar) {
        a1 a1Var = this.b;
        if (!a1Var.f918e.M()) {
            jVar.b(null);
            return "EnableTorchInternal";
        }
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
        a1Var.f915a.o(true);
        jVar.b(null);
        return "EnableTorchInternal";
    }
}
