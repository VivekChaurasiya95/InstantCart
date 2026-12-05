package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f86595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86596d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(io.reactivex.d dVar) {
        super(dVar);
        this.f86595c = 0;
        this.f86596d = Long.MAX_VALUE;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        int i2 = this.f86595c;
        io.reactivex.d dVar = this.b;
        long j2 = this.f86596d;
        switch (i2) {
            case 0:
                SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
                fVar.onSubscribe(subscriptionArbiter);
                new FlowableRepeat$RepeatSubscriber(fVar, j2 != Long.MAX_VALUE ? j2 - 1 : Long.MAX_VALUE, subscriptionArbiter, this.b).a();
                break;
            case 1:
                dVar.n(new FlowableTake$TakeSubscriber(fVar, j2));
                break;
            default:
                dVar.n(new l0(fVar, j2));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(io.reactivex.d dVar, int i2) {
        super(dVar);
        this.f86595c = i2;
        this.f86596d = 1L;
    }
}
