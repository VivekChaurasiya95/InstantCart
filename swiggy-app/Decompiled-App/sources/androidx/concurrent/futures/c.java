package androidx.concurrent.futures;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final c b = new c(new Throwable() { // from class: androidx.concurrent.futures.AbstractResolvableFuture$Failure$1
        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f8869a;

    public c(Throwable th) {
        this.f8869a = (Throwable) i.checkNotNull(th);
    }
}
