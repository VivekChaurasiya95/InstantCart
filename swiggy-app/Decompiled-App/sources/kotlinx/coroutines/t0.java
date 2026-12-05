package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t0 extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f88276d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f88277a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.collections.r f88278c;

    public final void U(boolean z) {
        long j2 = this.f88277a - (z ? 4294967296L : 1L);
        this.f88277a = j2;
        if (j2 <= 0 && this.b) {
            shutdown();
        }
    }

    public final void V(m0 m0Var) {
        kotlin.collections.r rVar = this.f88278c;
        if (rVar == null) {
            rVar = new kotlin.collections.r();
            this.f88278c = rVar;
        }
        rVar.addLast(m0Var);
    }

    public final void W(boolean z) {
        this.f88277a = (z ? 4294967296L : 1L) + this.f88277a;
        if (z) {
            return;
        }
        this.b = true;
    }

    public abstract long X();

    public final boolean b0() {
        kotlin.collections.r rVar = this.f88278c;
        if (rVar == null) {
            return false;
        }
        m0 m0Var = (m0) (rVar.isEmpty() ? null : rVar.removeFirst());
        if (m0Var == null) {
            return false;
        }
        m0Var.run();
        return true;
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        kotlinx.coroutines.internal.f.a(i2);
        return str != null ? new kotlinx.coroutines.internal.n(this, str) : this;
    }

    public abstract void shutdown();
}
