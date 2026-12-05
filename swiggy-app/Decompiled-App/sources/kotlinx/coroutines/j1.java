package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 extends m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m1 f88147i;

    public j1(kotlin.coroutines.d dVar, m1 m1Var) {
        super(1, dVar);
        this.f88147i = m1Var;
    }

    @Override // kotlinx.coroutines.m
    public final String B() {
        return "AwaitContinuation";
    }

    @Override // kotlinx.coroutines.m
    public final Throwable r(m1 m1Var) {
        Throwable thD;
        m1 m1Var2 = this.f88147i;
        m1Var2.getClass();
        Object obj = m1.f88162a.get(m1Var2);
        if (!(obj instanceof l1) || (thD = ((l1) obj).d()) == null) {
            return obj instanceof v ? ((v) obj).f88286a : m1Var.q();
        }
        return thD;
    }
}
