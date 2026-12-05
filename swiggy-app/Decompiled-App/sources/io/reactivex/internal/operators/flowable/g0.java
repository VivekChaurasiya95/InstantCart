package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.gtm.b f86601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86602d;

    public g0(z zVar) {
        super(zVar);
        this.f86601c = io.reactivex.internal.functions.c.f86444f;
        this.f86602d = 2L;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        fVar.onSubscribe(subscriptionArbiter);
        new FlowableRetryPredicate$RetrySubscriber(fVar, this.f86602d, this.f86601c, subscriptionArbiter, this.b).a();
    }
}
