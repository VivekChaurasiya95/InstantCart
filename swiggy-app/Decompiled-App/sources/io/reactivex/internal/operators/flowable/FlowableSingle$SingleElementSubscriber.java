package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableSingle$SingleElementSubscriber<T> extends DeferredScalarSubscription<T> implements io.reactivex.f {
    private static final long serialVersionUID = -5526049321428043809L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.reactivestreams.c f86555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f86556e;

    public FlowableSingle$SingleElementSubscriber(org.reactivestreams.b bVar, boolean z) {
        super(bVar);
        this.f86554c = z;
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.c
    public final void cancel() {
        super.cancel();
        this.f86555d.cancel();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86556e) {
            return;
        }
        this.f86556e = true;
        Object obj = this.b;
        this.b = null;
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            a(obj);
            return;
        }
        boolean z = this.f86554c;
        org.reactivestreams.b bVar = this.f86864a;
        if (z) {
            bVar.onError(new NoSuchElementException());
        } else {
            bVar.onComplete();
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86556e) {
            com.facebook.appevents.j.G(th);
        } else {
            this.f86556e = true;
            this.f86864a.onError(th);
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86556e) {
            return;
        }
        if (this.b == null) {
            this.b = obj;
            return;
        }
        this.f86556e = true;
        this.f86555d.cancel();
        this.f86864a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86555d, cVar)) {
            this.f86555d = cVar;
            this.f86864a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }
}
