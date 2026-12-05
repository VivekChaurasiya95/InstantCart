package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class FlowableSubscribeOn$SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements io.reactivex.f, org.reactivestreams.c, Runnable {
    private static final long serialVersionUID = 8094547886072529208L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86557a;
    public final io.reactivex.r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f86558c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f86559d = new AtomicLong();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f86560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.reactivestreams.a f86561f;

    public FlowableSubscribeOn$SubscribeOnSubscriber(org.reactivestreams.b bVar, io.reactivex.r rVar, org.reactivestreams.a aVar, boolean z) {
        this.f86557a = bVar;
        this.b = rVar;
        this.f86561f = aVar;
        this.f86560e = !z;
    }

    public final void a(long j2, org.reactivestreams.c cVar) {
        if (this.f86560e || Thread.currentThread() == get()) {
            cVar.request(j2);
        } else {
            this.b.a(new com.google.android.gms.measurement.internal.u(cVar, j2, 4));
        }
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        SubscriptionHelper.cancel(this.f86558c);
        this.b.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86557a.onComplete();
        this.b.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86557a.onError(th);
        this.b.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86557a.onNext(obj);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.setOnce(this.f86558c, cVar)) {
            long andSet = this.f86559d.getAndSet(0L);
            if (andSet != 0) {
                a(andSet, cVar);
            }
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            AtomicReference atomicReference = this.f86558c;
            org.reactivestreams.c cVar = (org.reactivestreams.c) atomicReference.get();
            if (cVar != null) {
                a(j2, cVar);
                return;
            }
            AtomicLong atomicLong = this.f86559d;
            com.facebook.appevents.f.d(atomicLong, j2);
            org.reactivestreams.c cVar2 = (org.reactivestreams.c) atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    a(andSet, cVar2);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        lazySet(Thread.currentThread());
        org.reactivestreams.a aVar = this.f86561f;
        this.f86561f = null;
        aVar.a(this);
    }
}
