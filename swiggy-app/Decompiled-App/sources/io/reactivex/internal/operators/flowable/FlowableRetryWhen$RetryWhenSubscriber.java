package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableRetryWhen$RetryWhenSubscriber<T> extends FlowableRepeatWhen$WhenSourceSubscriber<T, Throwable> {
    private static final long serialVersionUID = -2680129890138081029L;

    @Override // org.reactivestreams.b
    public final void onComplete() {
        ((FlowableRepeatWhen$WhenReceiver) this.f86547k).cancel();
        this.f86545i.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        e(EmptySubscription.INSTANCE);
        long j2 = this.f86548l;
        if (j2 != 0) {
            this.f86548l = 0L;
            d(j2);
        }
        ((FlowableRepeatWhen$WhenReceiver) this.f86547k).request(1L);
        this.f86546j.onNext(th);
    }
}
