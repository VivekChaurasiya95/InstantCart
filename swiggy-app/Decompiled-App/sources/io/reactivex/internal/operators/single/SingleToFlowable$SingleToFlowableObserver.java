package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.u;

/* JADX INFO: loaded from: classes8.dex */
final class SingleToFlowable$SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements u {
    private static final long serialVersionUID = 187782011903685568L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86757c;

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.c
    public final void cancel() {
        super.cancel();
        this.f86757c.dispose();
    }

    @Override // io.reactivex.u
    public final void onError(Throwable th) {
        this.f86864a.onError(th);
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f86757c, bVar)) {
            this.f86757c = bVar;
            this.f86864a.onSubscribe(this);
        }
    }
}
