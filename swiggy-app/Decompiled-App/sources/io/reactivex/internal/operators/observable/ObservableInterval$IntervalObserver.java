package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class ObservableInterval$IntervalObserver extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = 346773832286157679L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86684a;
    public long b;

    public ObservableInterval$IntervalObserver(io.reactivex.n nVar) {
        this.f86684a = nVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() != DisposableHelper.DISPOSED) {
            long j2 = this.b;
            this.b = 1 + j2;
            this.f86684a.onNext(Long.valueOf(j2));
        }
    }
}
