package in.swiggy.android.discovery.usecases;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f42796a;
    public final kotlinx.coroutines.flow.j0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j0 f42797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.u1 f42798d;

    public c1(in.swiggy.android.imCart.y yVar) {
        yVar.getClass();
        this.f42796a = yVar;
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.b = j0VarB;
        this.f42797c = j0VarB;
    }

    public final void a(kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        this.f42798d = kotlinx.coroutines.n.w(d0Var, null, null, new InstamartCartUseCase$listenForCartFailure$1(this, null), 3);
    }
}
