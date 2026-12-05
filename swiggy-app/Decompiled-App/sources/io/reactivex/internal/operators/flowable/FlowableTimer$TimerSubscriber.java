package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableTimer$TimerSubscriber extends AtomicReference<io.reactivex.disposables.b> implements org.reactivestreams.c, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86579a;
    public volatile boolean b;

    public FlowableTimer$TimerSubscriber(org.reactivestreams.b bVar) {
        this.f86579a = bVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        DisposableHelper.dispose(this);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            this.b = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() != DisposableHelper.DISPOSED) {
            if (!this.b) {
                lazySet(EmptyDisposable.INSTANCE);
                this.f86579a.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
            } else {
                this.f86579a.onNext(0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.f86579a.onComplete();
            }
        }
    }
}
