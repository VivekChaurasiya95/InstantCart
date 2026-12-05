package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 implements io.reactivex.f, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.u f86614a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f86616d;

    public j0(io.reactivex.u uVar) {
        this.f86614a = uVar;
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
        if (this.f86615c) {
            return;
        }
        this.f86615c = true;
        this.b = SubscriptionHelper.CANCELLED;
        Object obj = this.f86616d;
        this.f86616d = null;
        if (obj == null) {
            obj = null;
        }
        io.reactivex.u uVar = this.f86614a;
        if (obj != null) {
            uVar.onSuccess(obj);
        } else {
            uVar.onError(new NoSuchElementException());
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86615c) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86615c = true;
        this.b = SubscriptionHelper.CANCELLED;
        this.f86614a.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86615c) {
            return;
        }
        if (this.f86616d == null) {
            this.f86616d = obj;
            return;
        }
        this.f86615c = true;
        this.b.cancel();
        this.b = SubscriptionHelper.CANCELLED;
        this.f86614a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            this.f86614a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }
}
