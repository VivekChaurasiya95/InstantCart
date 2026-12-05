package androidx.compose.runtime.snapshots;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c f6760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6761d;

    public r(long j2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.c cVar) {
        super(j2);
        this.f6760c = cVar;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(e0 e0Var) {
        e0Var.getClass();
        r rVar = (r) e0Var;
        synchronized (t.f6765a) {
            this.f6760c = rVar.f6760c;
            this.f6761d = rVar.f6761d;
        }
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final e0 b(long j2) {
        return new r(j2, this.f6760c);
    }
}
