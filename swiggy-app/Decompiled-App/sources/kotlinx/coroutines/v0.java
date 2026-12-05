package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f88287c;

    public v0(long j2, Runnable runnable) {
        super(j2);
        this.f88287c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f88287c.run();
    }

    @Override // kotlinx.coroutines.w0
    public final String toString() {
        return super.toString() + this.f88287c;
    }
}
