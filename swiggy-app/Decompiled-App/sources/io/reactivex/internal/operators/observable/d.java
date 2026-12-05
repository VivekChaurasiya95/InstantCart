package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends io.reactivex.j implements io.reactivex.internal.fuseable.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f86707a = new d();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return null;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        EmptyDisposable.complete(nVar);
    }
}
