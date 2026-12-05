package androidx.compose.runtime.snapshots;

/* JADX INFO: loaded from: classes.dex */
public final class z extends e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c f6794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6796e;

    public z(long j2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar) {
        super(j2);
        this.f6794c = cVar;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(e0 e0Var) {
        synchronized (q.f6759a) {
            e0Var.getClass();
            this.f6794c = ((z) e0Var).f6794c;
            this.f6795d = ((z) e0Var).f6795d;
            this.f6796e = ((z) e0Var).f6796e;
        }
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final e0 b(long j2) {
        return new z(j2, this.f6794c);
    }
}
