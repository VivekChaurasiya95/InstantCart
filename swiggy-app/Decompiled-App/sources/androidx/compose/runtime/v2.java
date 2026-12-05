package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class v2 extends androidx.compose.runtime.snapshots.e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6819c;

    public v2(long j2, Object obj) {
        super(j2);
        this.f6819c = obj;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.f6819c = ((v2) e0Var).f6819c;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final androidx.compose.runtime.snapshots.e0 b(long j2) {
        return new v2(androidx.compose.runtime.snapshots.m.j().g(), this.f6819c);
    }
}
