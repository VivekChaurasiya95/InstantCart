package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: classes8.dex */
abstract class FlowableRepeatWhen$WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements io.reactivex.f {
    private static final long serialVersionUID = -5604623027276966720L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.subscribers.c f86545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.processors.d f86546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final org.reactivestreams.c f86547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f86548l;

    public FlowableRepeatWhen$WhenSourceSubscriber(io.reactivex.subscribers.c cVar, io.reactivex.processors.d dVar, org.reactivestreams.c cVar2) {
        super(false);
        this.f86545i = cVar;
        this.f86546j = dVar;
        this.f86547k = cVar2;
    }

    @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.c
    public final void cancel() {
        super.cancel();
        this.f86547k.cancel();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86548l++;
        this.f86545i.onNext(obj);
    }
}
