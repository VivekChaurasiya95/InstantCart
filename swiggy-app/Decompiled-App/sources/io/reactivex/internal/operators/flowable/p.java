package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends io.reactivex.d implements io.reactivex.internal.fuseable.e {
    public static final p b = new p();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return null;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        EmptySubscription.complete(fVar);
    }
}
