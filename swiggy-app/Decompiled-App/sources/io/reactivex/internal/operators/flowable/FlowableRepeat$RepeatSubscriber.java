package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableRepeat$RepeatSubscriber<T> extends AtomicInteger implements io.reactivex.f {
    private static final long serialVersionUID = -7098360935104053232L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86538a;
    public final SubscriptionArbiter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.reactivestreams.a f86539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f86540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86541e;

    public FlowableRepeat$RepeatSubscriber(org.reactivestreams.b bVar, long j2, SubscriptionArbiter subscriptionArbiter, org.reactivestreams.a aVar) {
        this.f86538a = bVar;
        this.b = subscriptionArbiter;
        this.f86539c = aVar;
        this.f86540d = j2;
    }

    public final void a() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.b.f86871g) {
                long j2 = this.f86541e;
                if (j2 != 0) {
                    this.f86541e = 0L;
                    this.b.d(j2);
                }
                this.f86539c.a(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        long j2 = this.f86540d;
        if (j2 != Long.MAX_VALUE) {
            this.f86540d = j2 - 1;
        }
        if (j2 != 0) {
            a();
        } else {
            this.f86538a.onComplete();
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86538a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86541e++;
        this.f86538a.onNext(obj);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        this.b.e(cVar);
    }
}
