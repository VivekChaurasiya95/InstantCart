package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends io.reactivex.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final io.reactivex.s f86813c = io.reactivex.schedulers.f.f86926a;
    public final Executor b;

    public h(Executor executor) {
        this.b = executor;
    }

    @Override // io.reactivex.s
    public final io.reactivex.r a() {
        return new g(this.b);
    }

    @Override // io.reactivex.s
    public final io.reactivex.disposables.b b(Runnable runnable) {
        Executor executor = this.b;
        try {
            if (executor instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
                scheduledDirectTask.a(((ExecutorService) executor).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            ExecutorScheduler$ExecutorWorker$BooleanRunnable executorScheduler$ExecutorWorker$BooleanRunnable = new ExecutorScheduler$ExecutorWorker$BooleanRunnable(runnable);
            executor.execute(executorScheduler$ExecutorWorker$BooleanRunnable);
            return executorScheduler$ExecutorWorker$BooleanRunnable;
        } catch (RejectedExecutionException e2) {
            com.facebook.appevents.j.G(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.s
    public final io.reactivex.disposables.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        Executor executor = this.b;
        if (executor instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
                scheduledDirectTask.a(((ScheduledExecutorService) executor).schedule(scheduledDirectTask, j2, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e2) {
                com.facebook.appevents.j.G(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
        ExecutorScheduler$DelayedRunnable executorScheduler$DelayedRunnable = new ExecutorScheduler$DelayedRunnable(runnable);
        io.reactivex.disposables.b bVarC = f86813c.c(new f(this, executorScheduler$DelayedRunnable), j2, timeUnit);
        SequentialDisposable sequentialDisposable = executorScheduler$DelayedRunnable.f86789a;
        sequentialDisposable.getClass();
        DisposableHelper.replace(sequentialDisposable, bVarC);
        return executorScheduler$DelayedRunnable;
    }

    @Override // io.reactivex.s
    public final io.reactivex.disposables.b d(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        Executor executor = this.b;
        if (!(executor instanceof ScheduledExecutorService)) {
            return super.d(runnable, j2, j3, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable);
            scheduledDirectPeriodicTask.a(((ScheduledExecutorService) executor).scheduleAtFixedRate(scheduledDirectPeriodicTask, j2, j3, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            com.facebook.appevents.j.G(e2);
            return EmptyDisposable.INSTANCE;
        }
    }
}
