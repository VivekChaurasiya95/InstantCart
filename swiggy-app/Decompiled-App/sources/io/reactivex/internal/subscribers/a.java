package io.reactivex.internal.subscribers;

import com.facebook.appevents.j;
import io.reactivex.internal.fuseable.d;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements io.reactivex.internal.fuseable.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.internal.fuseable.a f86856a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f86857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86858d;

    public a(io.reactivex.internal.fuseable.a aVar) {
        this.f86856a = aVar;
    }

    public final void a(Throwable th) {
        in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
        this.b.cancel();
        onError(th);
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.b.cancel();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        this.f86857c.clear();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return this.f86857c.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.b
    public void onComplete() {
        if (this.f86858d) {
            return;
        }
        this.f86858d = true;
        this.f86856a.onComplete();
    }

    @Override // org.reactivestreams.b
    public void onError(Throwable th) {
        if (this.f86858d) {
            j.G(th);
        } else {
            this.f86858d = true;
            this.f86856a.onError(th);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            if (cVar instanceof d) {
                this.f86857c = (d) cVar;
            }
            this.f86856a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        this.b.request(j2);
    }

    public int requestFusion(int i2) {
        return 0;
    }
}
