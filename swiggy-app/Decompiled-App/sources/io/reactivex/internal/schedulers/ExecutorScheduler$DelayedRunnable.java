package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class ExecutorScheduler$DelayedRunnable extends AtomicReference<Runnable> implements Runnable, io.reactivex.disposables.b {
    private static final long serialVersionUID = -4101336210206799084L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SequentialDisposable f86789a;
    public final SequentialDisposable b;

    public ExecutorScheduler$DelayedRunnable(Runnable runnable) {
        super(runnable);
        this.f86789a = new SequentialDisposable();
        this.b = new SequentialDisposable();
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (getAndSet(null) != null) {
            SequentialDisposable sequentialDisposable = this.f86789a;
            sequentialDisposable.getClass();
            DisposableHelper.dispose(sequentialDisposable);
            SequentialDisposable sequentialDisposable2 = this.b;
            sequentialDisposable2.getClass();
            DisposableHelper.dispose(sequentialDisposable2);
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SequentialDisposable sequentialDisposable = this.b;
        SequentialDisposable sequentialDisposable2 = this.f86789a;
        Runnable runnable = get();
        if (runnable != null) {
            try {
                runnable.run();
                lazySet(null);
                sequentialDisposable2.lazySet(DisposableHelper.DISPOSED);
            } finally {
                lazySet(null);
                sequentialDisposable2.lazySet(DisposableHelper.DISPOSED);
                sequentialDisposable.lazySet(DisposableHelper.DISPOSED);
            }
        }
    }
}
