package androidx.compose.runtime.snapshots;

/* JADX INFO: loaded from: classes.dex */
public final class g extends in.swiggy.android.network.interceptors.v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f6723d;

    public g(b bVar) {
        this.f6723d = bVar;
    }

    @Override // in.swiggy.android.network.interceptors.v
    public final void f() throws SnapshotApplyConflictException {
        this.f6723d.c();
        throw new SnapshotApplyConflictException();
    }
}
