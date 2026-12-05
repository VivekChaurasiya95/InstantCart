package io.reactivex.internal.schedulers;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class ExecutorScheduler$ExecutorWorker$BooleanRunnable extends AtomicBoolean implements Runnable, io.reactivex.disposables.b {
    private static final long serialVersionUID = -2421395018820541164L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86790a;

    public ExecutorScheduler$ExecutorWorker$BooleanRunnable(Runnable runnable) {
        this.f86790a = runnable;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        lazySet(true);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get()) {
            return;
        }
        try {
            this.f86790a.run();
        } finally {
            lazySet(true);
        }
    }
}
