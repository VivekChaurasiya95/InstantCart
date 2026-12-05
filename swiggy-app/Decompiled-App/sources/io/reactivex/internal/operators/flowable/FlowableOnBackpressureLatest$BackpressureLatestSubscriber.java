package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class FlowableOnBackpressureLatest$BackpressureLatestSubscriber<T> extends AtomicInteger implements io.reactivex.f, org.reactivestreams.c {
    private static final long serialVersionUID = 163080509307634843L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86532a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f86533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f86534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicLong f86536f = new AtomicLong();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f86537g = new AtomicReference();

    public FlowableOnBackpressureLatest$BackpressureLatestSubscriber(org.reactivestreams.b bVar) {
        this.f86532a = bVar;
    }

    public final boolean a(boolean z, boolean z2, org.reactivestreams.b bVar, AtomicReference atomicReference) {
        if (this.f86535e) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f86534d;
        if (th != null) {
            atomicReference.lazySet(null);
            bVar.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        bVar.onComplete();
        return true;
    }

    public final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        org.reactivestreams.b bVar = this.f86532a;
        AtomicLong atomicLong = this.f86536f;
        AtomicReference atomicReference = this.f86537g;
        int iAddAndGet = 1;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == atomicLong.get()) {
                    break;
                }
                boolean z = this.f86533c;
                Object andSet = atomicReference.getAndSet(null);
                boolean z2 = andSet == null;
                if (a(z, z2, bVar, atomicReference)) {
                    return;
                }
                if (z2) {
                    break;
                }
                bVar.onNext(andSet);
                j2++;
            }
            if (j2 == atomicLong.get()) {
                if (a(this.f86533c, atomicReference.get() == null, bVar, atomicReference)) {
                    return;
                }
            }
            if (j2 != 0) {
                com.facebook.appevents.f.N(atomicLong, j2);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        if (this.f86535e) {
            return;
        }
        this.f86535e = true;
        this.b.cancel();
        if (getAndIncrement() == 0) {
            this.f86537g.lazySet(null);
        }
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86533c = true;
        c();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86534d = th;
        this.f86533c = true;
        c();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86537g.lazySet(obj);
        c();
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            this.f86532a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this.f86536f, j2);
            c();
        }
    }
}
