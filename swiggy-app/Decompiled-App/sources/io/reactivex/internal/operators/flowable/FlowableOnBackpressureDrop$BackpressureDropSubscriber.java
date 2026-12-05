package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
final class FlowableOnBackpressureDrop$BackpressureDropSubscriber<T> extends AtomicLong implements io.reactivex.f, org.reactivestreams.c {
    private static final long serialVersionUID = -6246093802440953054L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86527a;
    public final io.reactivex.functions.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.reactivestreams.c f86528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86529d;

    public FlowableOnBackpressureDrop$BackpressureDropSubscriber(org.reactivestreams.b bVar, c0 c0Var) {
        this.f86527a = bVar;
        this.b = c0Var;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.f86528c.cancel();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86529d) {
            return;
        }
        this.f86529d = true;
        this.f86527a.onComplete();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86529d) {
            com.facebook.appevents.j.G(th);
        } else {
            this.f86529d = true;
            this.f86527a.onError(th);
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86529d) {
            return;
        }
        if (get() != 0) {
            this.f86527a.onNext(obj);
            com.facebook.appevents.f.N(this, 1L);
            return;
        }
        try {
            this.b.accept(obj);
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            cancel();
            onError(th);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86528c, cVar)) {
            this.f86528c = cVar;
            this.f86527a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this, j2);
        }
    }
}
