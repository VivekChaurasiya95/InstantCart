package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class r2 extends androidx.compose.runtime.snapshots.e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6644c;

    public r2(long j2, int i2) {
        super(j2);
        this.f6644c = i2;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.f6644c = ((r2) e0Var).f6644c;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final androidx.compose.runtime.snapshots.e0 b(long j2) {
        return new r2(j2, this.f6644c);
    }
}
