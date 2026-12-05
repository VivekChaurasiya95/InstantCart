package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableThrottleFirstTimed$DebounceTimedSubscriber<T> extends AtomicLong implements io.reactivex.f, org.reactivestreams.c, Runnable {
    private static final long serialVersionUID = -9102637559663639004L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.subscribers.c f86566a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f86567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.r f86568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.reactivestreams.c f86569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SequentialDisposable f86570f = new SequentialDisposable();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f86571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f86572h;

    public FlowableThrottleFirstTimed$DebounceTimedSubscriber(io.reactivex.subscribers.c cVar, long j2, TimeUnit timeUnit, io.reactivex.r rVar) {
        this.f86566a = cVar;
        this.b = j2;
        this.f86567c = timeUnit;
        this.f86568d = rVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.f86569e.cancel();
        this.f86568d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86572h) {
            return;
        }
        this.f86572h = true;
        this.f86566a.onComplete();
        this.f86568d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86572h) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86572h = true;
        this.f86566a.onError(th);
        this.f86568d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86572h || this.f86571g) {
            return;
        }
        this.f86571g = true;
        if (get() == 0) {
            this.f86572h = true;
            cancel();
            this.f86566a.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            return;
        }
        this.f86566a.onNext(obj);
        com.facebook.appevents.f.N(this, 1L);
        io.reactivex.disposables.b bVar = this.f86570f.get();
        if (bVar != null) {
            bVar.dispose();
        }
        SequentialDisposable sequentialDisposable = this.f86570f;
        io.reactivex.disposables.b bVarB = this.f86568d.b(this, this.b, this.f86567c);
        sequentialDisposable.getClass();
        DisposableHelper.replace(sequentialDisposable, bVarB);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86569e, cVar)) {
            this.f86569e = cVar;
            this.f86566a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this, j2);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f86571g = false;
    }
}
