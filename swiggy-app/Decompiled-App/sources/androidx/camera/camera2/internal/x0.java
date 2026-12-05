package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.concurrent.futures.j f1266a;
    public final androidx.concurrent.futures.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.app.c0 f1267c;

    public x0(androidx.appcompat.app.c0 c0Var) {
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        try {
            this.f1266a = jVar;
            jVar.f8880a = "waitFor3AResult";
        } catch (Exception e2) {
            mVar.a(e2);
        }
        this.b = mVar;
        this.f1267c = c0Var;
    }

    @Override // androidx.camera.camera2.internal.p
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        boolean zF;
        androidx.appcompat.app.c0 c0Var = this.f1267c;
        if (c0Var != null) {
            switch (c0Var.f230a) {
                case 8:
                    zF = d1.f(totalCaptureResult, false);
                    break;
                case 11:
                    zF = d1.f(totalCaptureResult, false);
                    break;
                default:
                    zF = d1.f(totalCaptureResult, true);
                    break;
            }
            if (!zF) {
                return false;
            }
        }
        this.f1266a.b(totalCaptureResult);
        return true;
    }
}
