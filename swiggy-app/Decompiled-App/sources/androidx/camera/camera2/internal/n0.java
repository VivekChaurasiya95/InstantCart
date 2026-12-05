package androidx.camera.camera2.internal;

import com.newrelic.agent.android.util.Constants;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n0 implements androidx.camera.core.impl.utils.futures.a, androidx.camera.core.impl.q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1149a;

    public /* synthetic */ n0(Object obj) {
        this.f1149a = obj;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        v0 v0Var = (v0) this.f1149a;
        if (!Boolean.TRUE.equals((Boolean) obj)) {
            return androidx.camera.core.impl.utils.futures.m.f1593c;
        }
        long j2 = v0Var.f1255g;
        ScheduledExecutorService scheduledExecutorService = v0Var.f1251c;
        q qVar = v0Var.f1252d;
        androidx.appcompat.app.c0 c0Var = new androidx.appcompat.app.c0(8);
        long j3 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
        x0 x0Var = new x0(c0Var);
        qVar.m(x0Var);
        k kVar = new k(7, qVar, x0Var);
        androidx.camera.core.impl.utils.executor.k kVar2 = qVar.f1168c;
        androidx.concurrent.futures.m mVar = x0Var.b;
        mVar.addListener(kVar, kVar2);
        return in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.h(j3, mVar, scheduledExecutorService, 0));
    }

    @Override // androidx.camera.core.impl.q0
    public void d(androidx.camera.core.impl.r0 r0Var) throws Exception {
        u2 u2Var = (u2) this.f1149a;
        u2Var.getClass();
        try {
            androidx.camera.core.x0 x0VarA = r0Var.a();
            if (x0VarA != null) {
                u2Var.b.I(x0VarA);
            }
        } catch (IllegalStateException e2) {
            in.swiggy.android.instamart_widgets.di.b.u("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e2.getMessage());
        }
    }
}
