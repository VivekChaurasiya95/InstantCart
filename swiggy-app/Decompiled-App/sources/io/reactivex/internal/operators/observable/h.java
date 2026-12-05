package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements io.reactivex.n, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86717a;
    public io.reactivex.disposables.b b;

    public h(io.reactivex.n nVar) {
        this.f86717a = nVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        this.f86717a.onComplete();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        this.f86717a.onError(th);
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        this.f86717a.onNext(obj);
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.b, bVar)) {
            this.b = bVar;
            this.f86717a.onSubscribe(this);
        }
    }
}
