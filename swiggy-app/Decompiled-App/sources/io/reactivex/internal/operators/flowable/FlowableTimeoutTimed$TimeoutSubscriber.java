package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableTimeoutTimed$TimeoutSubscriber<T> extends AtomicLong implements io.reactivex.f, org.reactivestreams.c, o0 {
    private static final long serialVersionUID = 3764492702657003550L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86573a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f86574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.r f86575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SequentialDisposable f86576e = new SequentialDisposable();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f86577f = new AtomicReference();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicLong f86578g = new AtomicLong();

    public FlowableTimeoutTimed$TimeoutSubscriber(org.reactivestreams.b bVar, long j2, TimeUnit timeUnit, io.reactivex.r rVar) {
        this.f86573a = bVar;
        this.b = j2;
        this.f86574c = timeUnit;
        this.f86575d = rVar;
    }

    @Override // io.reactivex.internal.operators.flowable.o0
    public final void a(long j2) {
        if (compareAndSet(j2, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.f86577f);
            this.f86573a.onError(new TimeoutException(io.reactivex.internal.util.b.c(this.b, this.f86574c)));
            this.f86575d.dispose();
        }
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        SubscriptionHelper.cancel(this.f86577f);
        this.f86575d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            SequentialDisposable sequentialDisposable = this.f86576e;
            sequentialDisposable.getClass();
            DisposableHelper.dispose(sequentialDisposable);
            this.f86573a.onComplete();
            this.f86575d.dispose();
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            com.facebook.appevents.j.G(th);
            return;
        }
        SequentialDisposable sequentialDisposable = this.f86576e;
        sequentialDisposable.getClass();
        DisposableHelper.dispose(sequentialDisposable);
        this.f86573a.onError(th);
        this.f86575d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        long j2 = get();
        if (j2 != Long.MAX_VALUE) {
            long j3 = 1 + j2;
            if (compareAndSet(j2, j3)) {
                SequentialDisposable sequentialDisposable = this.f86576e;
                sequentialDisposable.get().dispose();
                this.f86573a.onNext(obj);
                io.reactivex.disposables.b bVarB = this.f86575d.b(new com.google.android.gms.measurement.internal.u(j3, this), this.b, this.f86574c);
                sequentialDisposable.getClass();
                DisposableHelper.replace(sequentialDisposable, bVarB);
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        SubscriptionHelper.deferredSetOnce(this.f86577f, this.f86578g, cVar);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        SubscriptionHelper.deferredRequest(this.f86577f, this.f86578g, j2);
    }
}
