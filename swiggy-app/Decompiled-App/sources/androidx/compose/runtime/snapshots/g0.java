package androidx.compose.runtime.snapshots;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b f6724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6725d;

    public g0(long j2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar) {
        super(j2);
        this.f6724c = bVar;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(e0 e0Var) {
        synchronized (t.b) {
            e0Var.getClass();
            this.f6724c = ((g0) e0Var).f6724c;
            this.f6725d = ((g0) e0Var).f6725d;
        }
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final e0 b(long j2) {
        return new g0(j2, this.f6724c);
    }
}
