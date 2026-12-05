package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends io.reactivex.r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f86809a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f86810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f86811d = new AtomicInteger();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.disposables.a f86812e = new io.reactivex.disposables.a();
    public final io.reactivex.internal.queue.a b = new io.reactivex.internal.queue.a();

    public g(Executor executor) {
        this.f86809a = executor;
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b a(Runnable runnable) {
        if (this.f86810c) {
            return EmptyDisposable.INSTANCE;
        }
        ExecutorScheduler$ExecutorWorker$BooleanRunnable executorScheduler$ExecutorWorker$BooleanRunnable = new ExecutorScheduler$ExecutorWorker$BooleanRunnable(runnable);
        this.b.offer(executorScheduler$ExecutorWorker$BooleanRunnable);
        if (this.f86811d.getAndIncrement() != 0) {
            return executorScheduler$ExecutorWorker$BooleanRunnable;
        }
        try {
            this.f86809a.execute(this);
            return executorScheduler$ExecutorWorker$BooleanRunnable;
        } catch (RejectedExecutionException e2) {
            this.f86810c = true;
            this.b.clear();
            com.facebook.appevents.j.G(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b b(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (j2 <= 0) {
            return a(runnable);
        }
        if (this.f86810c) {
            return EmptyDisposable.INSTANCE;
        }
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new androidx.core.provider.j(this, sequentialDisposable2, runnable, false, 20), this.f86812e);
        this.f86812e.b(scheduledRunnable);
        Executor executor = this.f86809a;
        if (executor instanceof ScheduledExecutorService) {
            try {
                scheduledRunnable.a(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j2, timeUnit));
            } catch (RejectedExecutionException e2) {
                this.f86810c = true;
                com.facebook.appevents.j.G(e2);
                return EmptyDisposable.INSTANCE;
            }
        } else {
            scheduledRunnable.a(new e(h.f86813c.c(scheduledRunnable, j2, timeUnit)));
        }
        DisposableHelper.replace(sequentialDisposable, scheduledRunnable);
        return sequentialDisposable2;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86810c) {
            return;
        }
        this.f86810c = true;
        this.f86812e.dispose();
        if (this.f86811d.getAndIncrement() == 0) {
            this.b.clear();
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86810c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.reactivex.internal.queue.a aVar = this.b;
        int iAddAndGet = 1;
        while (!this.f86810c) {
            while (true) {
                Runnable runnable = (Runnable) aVar.poll();
                if (runnable == null) {
                    break;
                }
                runnable.run();
                if (this.f86810c) {
                    aVar.clear();
                    return;
                }
            }
            if (this.f86810c) {
                aVar.clear();
                return;
            } else {
                iAddAndGet = this.f86811d.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        aVar.clear();
    }
}
