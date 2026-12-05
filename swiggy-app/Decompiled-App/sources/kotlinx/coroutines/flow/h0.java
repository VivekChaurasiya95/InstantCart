package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements kotlinx.coroutines.q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f87963a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f87964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.m f87965d;

    public h0(j0 j0Var, long j2, Object obj, kotlinx.coroutines.m mVar) {
        this.f87963a = j0Var;
        this.b = j2;
        this.f87964c = obj;
        this.f87965d = mVar;
    }

    @Override // kotlinx.coroutines.q0
    public final void dispose() {
        j0 j0Var = this.f87963a;
        synchronized (j0Var) {
            if (this.b >= j0Var.p()) {
                Object[] objArr = j0Var.f88047h;
                objArr.getClass();
                long j2 = this.b;
                if (objArr[((int) j2) & (objArr.length - 1)] == this) {
                    k.c(objArr, j2, k.b);
                    j0Var.k();
                }
            }
        }
    }
}
