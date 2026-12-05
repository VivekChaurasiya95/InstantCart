package rx.android.schedulers;

import android.os.Handler;
import rx.exceptions.OnErrorNotImplementedException;
import rx.k;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Runnable, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rx.functions.a f90969a;
    public final Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f90970c;

    public c(rx.functions.a aVar, Handler handler) {
        this.f90969a = aVar;
        this.b = handler;
    }

    @Override // rx.k
    public final boolean a() {
        return this.f90970c;
    }

    @Override // rx.k
    public final void b() {
        this.f90970c = true;
        this.b.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f90969a.call();
        } catch (Throwable th) {
            IllegalStateException illegalStateException = th instanceof OnErrorNotImplementedException ? new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", th) : new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th);
            rx.plugins.c.f91072d.a().getClass();
            Thread threadCurrentThread = Thread.currentThread();
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, illegalStateException);
        }
    }
}
