package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class t2 extends androidx.compose.runtime.snapshots.e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6801c;

    public t2(long j2, long j3) {
        super(j2);
        this.f6801c = j3;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.f6801c = ((t2) e0Var).f6801c;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final androidx.compose.runtime.snapshots.e0 b(long j2) {
        return new t2(j2, this.f6801c);
    }
}
