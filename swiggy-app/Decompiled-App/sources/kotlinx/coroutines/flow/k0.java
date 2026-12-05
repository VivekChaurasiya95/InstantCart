package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends kotlinx.coroutines.flow.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f88053a;
    public kotlinx.coroutines.m b;

    @Override // kotlinx.coroutines.flow.internal.c
    public final boolean a(kotlinx.coroutines.flow.internal.a aVar) {
        j0 j0Var = (j0) aVar;
        if (this.f88053a >= 0) {
            return false;
        }
        long j2 = j0Var.f88048i;
        if (j2 < j0Var.f88049j) {
            j0Var.f88049j = j2;
        }
        this.f88053a = j2;
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public final kotlin.coroutines.d[] b(kotlinx.coroutines.flow.internal.a aVar) {
        long j2 = this.f88053a;
        this.f88053a = -1L;
        this.b = null;
        return ((j0) aVar).v(j2);
    }
}
