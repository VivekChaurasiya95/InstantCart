package androidx.work.impl.utils;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f12779a;
    public final androidx.work.impl.model.k b;

    public u(v vVar, androidx.work.impl.model.k kVar) {
        this.f12779a = vVar;
        this.b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f12779a.f12783d) {
            try {
                if (((u) this.f12779a.b.remove(this.b)) != null) {
                    androidx.work.impl.background.systemalarm.f fVar = (androidx.work.impl.background.systemalarm.f) this.f12779a.f12782c.remove(this.b);
                    if (fVar != null) {
                        androidx.work.impl.model.k kVar = this.b;
                        androidx.work.r.e().a(androidx.work.impl.background.systemalarm.f.o, "Exceeded time limits on execution for " + kVar);
                        fVar.f12469h.execute(new androidx.work.impl.background.systemalarm.e(fVar, 0));
                    }
                } else {
                    androidx.work.r.e().a("WrkTimerRunnable", "Timer with " + this.b + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
