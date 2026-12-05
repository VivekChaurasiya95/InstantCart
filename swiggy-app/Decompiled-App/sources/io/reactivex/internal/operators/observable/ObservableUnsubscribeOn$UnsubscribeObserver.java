package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
final class ObservableUnsubscribeOn$UnsubscribeObserver<T> extends AtomicBoolean implements io.reactivex.n, io.reactivex.disposables.b {
    private static final long serialVersionUID = 1015244841293359600L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86698a;
    public final io.reactivex.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86699c;

    public ObservableUnsubscribeOn$UnsubscribeObserver(io.reactivex.n nVar, io.reactivex.s sVar) {
        this.f86698a = nVar;
        this.b = sVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.b.b(new w(this));
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get();
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        if (get()) {
            return;
        }
        this.f86698a.onComplete();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        if (get()) {
            com.facebook.appevents.j.G(th);
        } else {
            this.f86698a.onError(th);
        }
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        if (get()) {
            return;
        }
        this.f86698a.onNext(obj);
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f86699c, bVar)) {
            this.f86699c = bVar;
            this.f86698a.onSubscribe(this);
        }
    }
}
