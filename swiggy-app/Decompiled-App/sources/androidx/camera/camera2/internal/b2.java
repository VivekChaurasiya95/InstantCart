package androidx.camera.camera2.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 extends m0 {
    public static final b2 b = new b2();

    @Override // androidx.camera.camera2.internal.m0
    public final void a(androidx.camera.core.impl.w1 w1Var, d1 d1Var) {
        super.a(w1Var, d1Var);
        if (!(w1Var instanceof androidx.camera.core.impl.n0)) {
            com.google.gson.internal.c.t("config is not ImageCaptureConfig");
            return;
        }
        androidx.camera.core.impl.n0 n0Var = (androidx.camera.core.impl.n0) w1Var;
        androidx.camera.camera2.impl.a aVar = new androidx.camera.camera2.impl.a(0);
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.n0.b;
        if (n0Var.c(cVar)) {
            androidx.camera.camera2.internal.compat.workaround.d.a(((Integer) n0Var.e(cVar)).intValue(), aVar);
        }
        d1Var.c(new androidx.camera.camera2.impl.b(androidx.camera.core.impl.a1.b(aVar.b), 7));
    }
}
