package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends io.reactivex.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f86838a;
    public final io.reactivex.disposables.a b = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f86839c;

    public q(ScheduledExecutorService scheduledExecutorService) {
        this.f86838a = scheduledExecutorService;
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b b(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (this.f86839c) {
            return EmptyDisposable.INSTANCE;
        }
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnable, this.b);
        this.b.b(scheduledRunnable);
        ScheduledExecutorService scheduledExecutorService = this.f86838a;
        try {
            scheduledRunnable.a(j2 <= 0 ? scheduledExecutorService.submit((Callable) scheduledRunnable) : scheduledExecutorService.schedule((Callable) scheduledRunnable, j2, timeUnit));
            return scheduledRunnable;
        } catch (RejectedExecutionException e2) {
            dispose();
            com.facebook.appevents.j.G(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86839c) {
            return;
        }
        this.f86839c = true;
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86839c;
    }
}
