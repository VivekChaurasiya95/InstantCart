package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends i1 implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m1 f88181e;

    public r(m1 m1Var) {
        this.f88181e = m1Var;
    }

    @Override // kotlinx.coroutines.q
    public final boolean b(Throwable th) {
        return i().B(th);
    }

    @Override // kotlinx.coroutines.i1
    public final boolean j() {
        return true;
    }

    @Override // kotlinx.coroutines.i1
    public final void k(Throwable th) {
        this.f88181e.x(i());
    }
}
