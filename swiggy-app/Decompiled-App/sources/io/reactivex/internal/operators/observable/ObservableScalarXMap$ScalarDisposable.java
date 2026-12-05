package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class ObservableScalarXMap$ScalarDisposable<T> extends AtomicInteger implements io.reactivex.internal.fuseable.b, Runnable {
    private static final long serialVersionUID = 3880992722410194083L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86695a;
    public final Object b;

    public ObservableScalarXMap$ScalarDisposable(Object obj, io.reactivex.n nVar) {
        this.f86695a = nVar;
        this.b = obj;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        lazySet(3);
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        set(3);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == 3;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return get() != 1;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.b;
    }

    @Override // io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        lazySet(1);
        return 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            Object obj = this.b;
            io.reactivex.n nVar = this.f86695a;
            nVar.onNext(obj);
            if (get() == 2) {
                lazySet(3);
                nVar.onComplete();
            }
        }
    }
}
