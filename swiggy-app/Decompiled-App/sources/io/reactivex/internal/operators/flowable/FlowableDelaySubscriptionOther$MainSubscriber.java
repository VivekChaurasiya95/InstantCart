package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableDelaySubscriptionOther$MainSubscriber<T> extends AtomicLong implements io.reactivex.f, org.reactivestreams.c {
    private static final long serialVersionUID = 2259811067697317255L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86481a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OtherSubscriber f86482c = new OtherSubscriber();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f86483d = new AtomicReference();

    public final class OtherSubscriber extends AtomicReference<org.reactivestreams.c> implements io.reactivex.f {
        private static final long serialVersionUID = -3892798459447644106L;

        public OtherSubscriber() {
        }

        @Override // org.reactivestreams.b
        public final void onComplete() {
            if (get() != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther$MainSubscriber flowableDelaySubscriptionOther$MainSubscriber = FlowableDelaySubscriptionOther$MainSubscriber.this;
                flowableDelaySubscriptionOther$MainSubscriber.b.a(flowableDelaySubscriptionOther$MainSubscriber);
            }
        }

        @Override // org.reactivestreams.b
        public final void onError(Throwable th) {
            if (get() != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther$MainSubscriber.this.f86481a.onError(th);
            } else {
                com.facebook.appevents.j.G(th);
            }
        }

        @Override // org.reactivestreams.b
        public final void onNext(Object obj) {
            org.reactivestreams.c cVar = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (cVar != subscriptionHelper) {
                lazySet(subscriptionHelper);
                cVar.cancel();
                FlowableDelaySubscriptionOther$MainSubscriber flowableDelaySubscriptionOther$MainSubscriber = FlowableDelaySubscriptionOther$MainSubscriber.this;
                flowableDelaySubscriptionOther$MainSubscriber.b.a(flowableDelaySubscriptionOther$MainSubscriber);
            }
        }

        @Override // org.reactivestreams.b
        public final void onSubscribe(org.reactivestreams.c cVar) {
            if (SubscriptionHelper.setOnce(this, cVar)) {
                cVar.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableDelaySubscriptionOther$MainSubscriber(org.reactivestreams.b bVar, t tVar) {
        this.f86481a = bVar;
        this.b = tVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        SubscriptionHelper.cancel(this.f86482c);
        SubscriptionHelper.cancel(this.f86483d);
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86481a.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86481a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86481a.onNext(obj);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        SubscriptionHelper.deferredSetOnce(this.f86483d, this, cVar);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            SubscriptionHelper.deferredRequest(this.f86483d, this, j2);
        }
    }
}
