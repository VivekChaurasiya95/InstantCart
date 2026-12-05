package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 implements io.reactivex.f, org.reactivestreams.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86624a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.reactivestreams.c f86625c;

    public l0(org.reactivestreams.b bVar, long j2) {
        this.f86624a = bVar;
        this.b = j2;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.f86625c.cancel();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86624a.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86624a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        long j2 = this.b;
        if (j2 != 0) {
            this.b = j2 - 1;
        } else {
            this.f86624a.onNext(obj);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86625c, cVar)) {
            long j2 = this.b;
            this.f86625c = cVar;
            this.f86624a.onSubscribe(this);
            cVar.request(j2);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        this.f86625c.request(j2);
    }
}
