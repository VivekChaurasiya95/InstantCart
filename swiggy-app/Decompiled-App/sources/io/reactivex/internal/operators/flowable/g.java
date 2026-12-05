package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements io.reactivex.f, org.reactivestreams.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86597a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f86598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.r f86599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.reactivestreams.c f86600e;

    public g(org.reactivestreams.b bVar, long j2, TimeUnit timeUnit, io.reactivex.r rVar) {
        this.f86597a = bVar;
        this.b = j2;
        this.f86598c = timeUnit;
        this.f86599d = rVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.f86600e.cancel();
        this.f86599d.dispose();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86599d.b(new com.google.android.material.snackbar.g(this, 19), this.b, this.f86598c);
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86599d.b(new in.swiggy.android.imshoppinglist.shoppingListV2.popup.f(this, th, false, 4), 0L, this.f86598c);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86599d.b(new in.swiggy.android.commonsui.utils.itemanimators.c(8, this, obj), this.b, this.f86598c);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86600e, cVar)) {
            this.f86600e = cVar;
            this.f86597a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        this.f86600e.request(j2);
    }
}
