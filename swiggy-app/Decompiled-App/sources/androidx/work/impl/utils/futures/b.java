package androidx.work.impl.utils.futures;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f12738a;

    static {
        new b(new Throwable() { // from class: androidx.work.impl.utils.futures.AbstractFuture$Failure$1
            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        });
    }

    public b(Throwable th) {
        boolean z = g.f12749d;
        th.getClass();
        this.f12738a = th;
    }
}
