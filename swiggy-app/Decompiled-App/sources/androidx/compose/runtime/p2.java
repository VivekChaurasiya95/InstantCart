package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends androidx.compose.runtime.snapshots.e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6627c;

    public p2(long j2, float f2) {
        super(j2);
        this.f6627c = f2;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.f6627c = ((p2) e0Var).f6627c;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final androidx.compose.runtime.snapshots.e0 b(long j2) {
        return new p2(j2, this.f6627c);
    }
}
