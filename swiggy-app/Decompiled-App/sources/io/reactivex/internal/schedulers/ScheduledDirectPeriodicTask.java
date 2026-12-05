package io.reactivex.internal.schedulers;

/* JADX INFO: loaded from: classes8.dex */
public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public ScheduledDirectPeriodicTask(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b = Thread.currentThread();
        try {
            this.f86788a.run();
            this.b = null;
        } catch (Throwable th) {
            this.b = null;
            lazySet(AbstractDirectTask.f86786c);
            com.facebook.appevents.j.G(th);
        }
    }
}
