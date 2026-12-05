package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.t;
import io.reactivex.u;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class SingleSubscribeOn$SubscribeOnObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements u, io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = 7000911171163930287L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86752a;
    public final SequentialDisposable b = new SequentialDisposable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f86753c;

    public SingleSubscribeOn$SubscribeOnObserver(u uVar, t tVar) {
        this.f86752a = uVar;
        this.f86753c = tVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this);
        SequentialDisposable sequentialDisposable = this.b;
        sequentialDisposable.getClass();
        DisposableHelper.dispose(sequentialDisposable);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.u
    public final void onError(Throwable th) {
        this.f86752a.onError(th);
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // io.reactivex.u
    public final void onSuccess(Object obj) {
        this.f86752a.onSuccess(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f86753c.c(this);
    }
}
