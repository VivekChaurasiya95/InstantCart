package io.reactivex.internal.subscribers;

import com.facebook.appevents.j;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class LambdaSubscriber<T> extends AtomicReference<org.reactivestreams.c> implements f, org.reactivestreams.c, io.reactivex.disposables.b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.functions.b f86848a;
    public final io.reactivex.functions.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.a f86849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.functions.b f86850d;

    public LambdaSubscriber(io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.a aVar, io.reactivex.functions.b bVar3) {
        this.f86848a = bVar;
        this.b = bVar2;
        this.f86849c = aVar;
        this.f86850d = bVar3;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        org.reactivestreams.c cVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (cVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.f86849c.run();
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                j.G(th);
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        org.reactivestreams.c cVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (cVar == subscriptionHelper) {
            j.G(th);
            return;
        }
        lazySet(subscriptionHelper);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            j.G(new CompositeException(th, th2));
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.f86848a.accept(obj);
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.setOnce(this, cVar)) {
            try {
                this.f86850d.accept(this);
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                cVar.cancel();
                onError(th);
            }
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        get().request(j2);
    }
}
