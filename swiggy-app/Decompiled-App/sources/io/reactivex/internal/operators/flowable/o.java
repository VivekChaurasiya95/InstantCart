package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements io.reactivex.f, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.u f86640a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f86641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86642d;

    public o(io.reactivex.u uVar) {
        this.f86640a = uVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.b.cancel();
        this.b = SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.b = SubscriptionHelper.CANCELLED;
        if (this.f86642d) {
            return;
        }
        this.f86642d = true;
        this.f86640a.onError(new NoSuchElementException());
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86642d) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86642d = true;
        this.b = SubscriptionHelper.CANCELLED;
        this.f86640a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86642d) {
            return;
        }
        long j2 = this.f86641c;
        if (j2 != 0) {
            this.f86641c = j2 + 1;
            return;
        }
        this.f86642d = true;
        this.b.cancel();
        this.b = SubscriptionHelper.CANCELLED;
        this.f86640a.onSuccess(obj);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            this.f86640a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }
}
