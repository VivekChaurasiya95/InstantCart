package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableTake$TakeSubscriber<T> extends AtomicBoolean implements io.reactivex.f, org.reactivestreams.c {
    private static final long serialVersionUID = -5636543848937116287L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86562a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.reactivestreams.c f86564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86565e;

    public FlowableTake$TakeSubscriber(org.reactivestreams.b bVar, long j2) {
        this.f86562a = bVar;
        this.b = j2;
        this.f86565e = j2;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.f86564d.cancel();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86563c) {
            return;
        }
        this.f86563c = true;
        this.f86562a.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86563c) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86563c = true;
        this.f86564d.cancel();
        this.f86562a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86563c) {
            return;
        }
        long j2 = this.f86565e;
        long j3 = j2 - 1;
        this.f86565e = j3;
        if (j2 > 0) {
            boolean z = j3 == 0;
            this.f86562a.onNext(obj);
            if (z) {
                this.f86564d.cancel();
                onComplete();
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86564d, cVar)) {
            this.f86564d = cVar;
            long j2 = this.b;
            org.reactivestreams.b bVar = this.f86562a;
            if (j2 != 0) {
                bVar.onSubscribe(this);
                return;
            }
            cVar.cancel();
            this.f86563c = true;
            EmptySubscription.complete(bVar);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            if (get() || !compareAndSet(false, true) || j2 < this.b) {
                this.f86564d.request(j2);
            } else {
                this.f86564d.request(Long.MAX_VALUE);
            }
        }
    }
}
