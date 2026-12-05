package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableRepeatWhen$WhenReceiver<T, U> extends AtomicInteger implements io.reactivex.f, org.reactivestreams.c {
    private static final long serialVersionUID = 2827772011130406689L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.a f86542a;
    public final AtomicReference b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f86543c = new AtomicLong();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FlowableRetryWhen$RetryWhenSubscriber f86544d;

    public FlowableRepeatWhen$WhenReceiver(org.reactivestreams.a aVar) {
        this.f86542a = aVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        SubscriptionHelper.cancel(this.b);
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86544d.cancel();
        this.f86544d.f86545i.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86544d.cancel();
        this.f86544d.f86545i.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (getAndIncrement() == 0) {
            while (this.b.get() != SubscriptionHelper.CANCELLED) {
                this.f86542a.a(this.f86544d);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        SubscriptionHelper.deferredSetOnce(this.b, this.f86543c, cVar);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        SubscriptionHelper.deferredRequest(this.b, this.f86543c, j2);
    }
}
