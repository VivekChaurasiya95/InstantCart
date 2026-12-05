package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableInterval$IntervalSubscriber extends AtomicLong implements org.reactivestreams.c, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86504a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f86505c = new AtomicReference();

    public FlowableInterval$IntervalSubscriber(org.reactivestreams.b bVar) {
        this.f86504a = bVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        DisposableHelper.dispose(this.f86505c);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this, j2);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f86505c;
        if (atomicReference.get() != DisposableHelper.DISPOSED) {
            long j2 = get();
            long j3 = this.b;
            org.reactivestreams.b bVar = this.f86504a;
            if (j2 == 0) {
                bVar.onError(new MissingBackpressureException(defpackage.w.h(j3, "Can't deliver value ", " due to lack of requests")));
                DisposableHelper.dispose(atomicReference);
            } else {
                this.b = j3 + 1;
                bVar.onNext(Long.valueOf(j3));
                com.facebook.appevents.f.N(this, 1L);
            }
        }
    }
}
