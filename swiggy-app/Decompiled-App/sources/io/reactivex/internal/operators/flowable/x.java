package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.ScalarSubscription;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends io.reactivex.d implements io.reactivex.internal.fuseable.e {
    public final Object b;

    public x(Object obj) {
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.b;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        fVar.onSubscribe(new ScalarSubscription(this.b, fVar));
    }
}
