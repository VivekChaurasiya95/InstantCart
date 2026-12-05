package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableRetryPredicate$RetrySubscriber<T> extends AtomicInteger implements io.reactivex.f {
    private static final long serialVersionUID = -7098360935104053232L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86549a;
    public final SubscriptionArbiter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.reactivestreams.a f86550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.functions.d f86551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f86553f;

    public FlowableRetryPredicate$RetrySubscriber(org.reactivestreams.b bVar, long j2, in.swiggy.android.analytics.gtm.b bVar2, SubscriptionArbiter subscriptionArbiter, org.reactivestreams.a aVar) {
        this.f86549a = bVar;
        this.b = subscriptionArbiter;
        this.f86550c = aVar;
        this.f86551d = bVar2;
        this.f86552e = j2;
    }

    public final void a() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.b.f86871g) {
                long j2 = this.f86553f;
                if (j2 != 0) {
                    this.f86553f = 0L;
                    this.b.d(j2);
                }
                this.f86550c.a(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86549a.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        long j2 = this.f86552e;
        if (j2 != Long.MAX_VALUE) {
            this.f86552e = j2 - 1;
        }
        org.reactivestreams.b bVar = this.f86549a;
        if (j2 == 0) {
            bVar.onError(th);
            return;
        }
        try {
            if (this.f86551d.test(th)) {
                a();
            } else {
                bVar.onError(th);
            }
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            bVar.onError(new CompositeException(th, th2));
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86553f++;
        this.f86549a.onNext(obj);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        this.b.e(cVar);
    }
}
