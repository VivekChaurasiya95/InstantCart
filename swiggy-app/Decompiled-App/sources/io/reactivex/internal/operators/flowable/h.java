package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends io.reactivex.d {
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p0 f86603c;

    public h(t tVar, p0 p0Var) {
        this.b = tVar;
        this.f86603c = p0Var;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        FlowableDelaySubscriptionOther$MainSubscriber flowableDelaySubscriptionOther$MainSubscriber = new FlowableDelaySubscriptionOther$MainSubscriber(fVar, this.b);
        fVar.onSubscribe(flowableDelaySubscriptionOther$MainSubscriber);
        this.f86603c.a(flowableDelaySubscriptionOther$MainSubscriber.f86482c);
    }
}
