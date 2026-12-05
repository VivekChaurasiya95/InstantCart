package io.reactivex.internal.subscribers;

import com.facebook.appevents.j;
import io.reactivex.f;
import io.reactivex.internal.fuseable.d;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements f, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86859a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f86860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86861d;

    public b(org.reactivestreams.b bVar) {
        this.f86859a = bVar;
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
        this.f86860c.clear();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return this.f86860c.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.b
    public void onComplete() {
        if (this.f86861d) {
            return;
        }
        this.f86861d = true;
        this.f86859a.onComplete();
    }

    @Override // org.reactivestreams.b
    public void onError(Throwable th) {
        if (this.f86861d) {
            j.G(th);
        } else {
            this.f86861d = true;
            this.f86859a.onError(th);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            if (cVar instanceof d) {
                this.f86860c = (d) cVar;
            }
            this.f86859a.onSubscribe(this);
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
