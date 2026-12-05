package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements io.reactivex.f, org.reactivestreams.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86652a;
    public org.reactivestreams.c b;

    public v(org.reactivestreams.b bVar) {
        this.f86652a = bVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.b.cancel();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86652a.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86652a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86652a.onNext(obj);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            this.f86652a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        this.b.request(j2);
    }
}
