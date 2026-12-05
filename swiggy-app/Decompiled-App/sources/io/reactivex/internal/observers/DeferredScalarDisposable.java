package io.reactivex.internal.observers;

import io.reactivex.n;

/* JADX INFO: loaded from: classes3.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    private static final long serialVersionUID = -5502432239815349361L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f86447a;
    public Object b;

    public DeferredScalarDisposable(n nVar) {
        this.f86447a = nVar;
    }

    public final void a(Object obj) {
        int i2 = get();
        if ((i2 & 54) != 0) {
            return;
        }
        n nVar = this.f86447a;
        if (i2 == 8) {
            this.b = obj;
            lazySet(16);
            nVar.onNext(null);
        } else {
            lazySet(2);
            nVar.onNext(obj);
        }
        if (get() != 4) {
            nVar.onComplete();
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    @Override // io.reactivex.disposables.b
    public void dispose() {
        set(4);
        this.b = null;
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(Object obj) {
        a(obj);
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.b;
        this.b = null;
        lazySet(32);
        return obj;
    }

    @Override // io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        lazySet(8);
        return 2;
    }
}
