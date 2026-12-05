package io.reactivex.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements io.reactivex.disposables.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FutureTask f86786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FutureTask f86787d;
    private static final long serialVersionUID = 1811839108042568751L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86788a;
    public Thread b;

    static {
        io.reactivex.internal.functions.b bVar = io.reactivex.internal.functions.c.b;
        f86786c = new FutureTask(bVar, null);
        f86787d = new FutureTask(bVar, null);
    }

    public AbstractDirectTask(Runnable runnable) {
        this.f86788a = runnable;
    }

    public final void a(Future future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f86786c) {
                return;
            }
            if (future2 == f86787d) {
                future.cancel(this.b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        FutureTask futureTask;
        Future<?> future = get();
        if (future == f86786c || future == (futureTask = f86787d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.b != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        Future<?> future = get();
        return future == f86786c || future == f86787d;
    }
}
