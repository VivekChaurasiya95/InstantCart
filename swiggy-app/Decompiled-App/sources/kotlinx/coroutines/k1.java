package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends i1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m1 f88148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1 f88149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f88150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f88151h;

    public k1(m1 m1Var, l1 l1Var, r rVar, Object obj) {
        this.f88148e = m1Var;
        this.f88149f = l1Var;
        this.f88150g = rVar;
        this.f88151h = obj;
    }

    @Override // kotlinx.coroutines.i1
    public final boolean j() {
        return false;
    }

    @Override // kotlinx.coroutines.i1
    public final void k(Throwable th) {
        r rVar = this.f88150g;
        r rVarZ = m1.Z(rVar);
        m1 m1Var = this.f88148e;
        l1 l1Var = this.f88149f;
        Object obj = this.f88151h;
        if (rVarZ == null || !m1Var.h0(l1Var, rVarZ, obj)) {
            l1Var.f88155a.d(new kotlinx.coroutines.internal.h(2), 2);
            r rVarZ2 = m1.Z(rVar);
            if (rVarZ2 == null || !m1Var.h0(l1Var, rVarZ2, obj)) {
                m1Var.p(m1Var.F(l1Var, obj));
            }
        }
    }
}
