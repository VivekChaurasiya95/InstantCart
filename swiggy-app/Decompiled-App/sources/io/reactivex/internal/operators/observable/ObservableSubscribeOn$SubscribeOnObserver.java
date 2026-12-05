package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class ObservableSubscribeOn$SubscribeOnObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.n, io.reactivex.disposables.b {
    private static final long serialVersionUID = 8094547886072529208L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86696a;
    public final AtomicReference b = new AtomicReference();

    public ObservableSubscribeOn$SubscribeOnObserver(io.reactivex.n nVar) {
        this.f86696a = nVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this.b);
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        this.f86696a.onComplete();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        this.f86696a.onError(th);
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        this.f86696a.onNext(obj);
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.b, bVar);
    }
}
