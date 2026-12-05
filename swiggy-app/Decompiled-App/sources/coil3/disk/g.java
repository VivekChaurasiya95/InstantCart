package coil3.disk;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13589a;

    public g(c cVar) {
        this.f13589a = cVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13589a.close();
    }
}
