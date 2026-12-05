package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends k0 {
    @Override // androidx.camera.core.k0
    public final x0 a(androidx.camera.core.impl.r0 r0Var) {
        return r0Var.o();
    }

    @Override // androidx.camera.core.k0
    public final void c() {
    }

    @Override // androidx.camera.core.k0
    public final void f(x0 x0Var) throws Throwable {
        com.google.common.util.concurrent.j jVarB = b(x0Var);
        com.airbnb.lottie.network.d dVar = new com.airbnb.lottie.network.d(x0Var, 6);
        jVarB.addListener(new androidx.camera.core.impl.utils.futures.j(0, jVarB, dVar), in.swiggy.android.dodineoutwidgets.di.a.m());
    }
}
