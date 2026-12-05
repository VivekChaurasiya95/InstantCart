package androidx.compose.runtime;

/* JADX INFO: loaded from: classes3.dex */
public final class n2 extends androidx.compose.runtime.snapshots.e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f6619c;

    public n2(long j2, double d2) {
        super(j2);
        this.f6619c = d2;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.f6619c = ((n2) e0Var).f6619c;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final androidx.compose.runtime.snapshots.e0 b(long j2) {
        return new n2(j2, this.f6619c);
    }
}
