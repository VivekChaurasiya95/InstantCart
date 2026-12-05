package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements Callable, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FutureTask f86814f = new FutureTask(io.reactivex.internal.functions.c.b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86815a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f86817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f86818e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f86816c = new AtomicReference();
    public final AtomicReference b = new AtomicReference();

    public i(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.f86815a = runnable;
        this.f86817d = scheduledExecutorService;
    }

    public final void a(Future future) {
        while (true) {
            AtomicReference atomicReference = this.f86816c;
            Future future2 = (Future) atomicReference.get();
            if (future2 == f86814f) {
                future.cancel(this.f86818e != Thread.currentThread());
                return;
            } else {
                while (!atomicReference.compareAndSet(future2, future)) {
                    if (atomicReference.get() != future2) {
                    }
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f86818e = Thread.currentThread();
        try {
            this.f86815a.run();
            Future futureSubmit = this.f86817d.submit(this);
            AtomicReference atomicReference = this.b;
            loop0: while (true) {
                Future future = (Future) atomicReference.get();
                if (future == f86814f) {
                    futureSubmit.cancel(this.f86818e != Thread.currentThread());
                    break;
                }
                do {
                    if (atomicReference.compareAndSet(future, futureSubmit)) {
                        break loop0;
                    }
                } while (atomicReference.get() == future);
            }
            this.f86818e = null;
            return null;
        } catch (Throwable th) {
            this.f86818e = null;
            com.facebook.appevents.j.G(th);
            return null;
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        AtomicReference atomicReference = this.f86816c;
        FutureTask futureTask = f86814f;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.f86818e != Thread.currentThread());
        }
        Future future2 = (Future) this.b.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.f86818e != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86816c.get() == f86814f;
    }
}
