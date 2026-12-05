package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
abstract class FlowableObserveOn$BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements io.reactivex.f, Runnable {
    private static final long serialVersionUID = -8241002408341274697L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.r f86506a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f86508d = new AtomicLong();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.reactivestreams.c f86509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.reactivex.internal.fuseable.g f86510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f86511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f86512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Throwable f86513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f86514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f86515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f86516l;

    public FlowableObserveOn$BaseObserveOnSubscriber(io.reactivex.r rVar, int i2) {
        this.f86506a = rVar;
        this.b = i2;
        this.f86507c = i2 - (i2 >> 2);
    }

    public final boolean a(boolean z, boolean z2, org.reactivestreams.b bVar) {
        if (this.f86511g) {
            clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f86513i;
        if (th != null) {
            this.f86511g = true;
            clear();
            bVar.onError(th);
            this.f86506a.dispose();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.f86511g = true;
        bVar.onComplete();
        this.f86506a.dispose();
        return true;
    }

    public abstract void c();

    @Override // org.reactivestreams.c
    public final void cancel() {
        if (this.f86511g) {
            return;
        }
        this.f86511g = true;
        this.f86509e.cancel();
        this.f86506a.dispose();
        if (getAndIncrement() == 0) {
            this.f86510f.clear();
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        this.f86510f.clear();
    }

    public abstract void d();

    public abstract void e();

    public final void f() {
        if (getAndIncrement() != 0) {
            return;
        }
        this.f86506a.a(this);
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return this.f86510f.isEmpty();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86512h) {
            return;
        }
        this.f86512h = true;
        f();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86512h) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.f86513i = th;
        this.f86512h = true;
        f();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86512h) {
            return;
        }
        if (this.f86514j == 2) {
            f();
            return;
        }
        if (!this.f86510f.offer(obj)) {
            this.f86509e.cancel();
            this.f86513i = new MissingBackpressureException("Queue is full?!");
            this.f86512h = true;
        }
        f();
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this.f86508d, j2);
            f();
        }
    }

    @Override // io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        this.f86516l = true;
        return 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f86516l) {
            d();
        } else if (this.f86514j == 1) {
            e();
        } else {
            c();
        }
    }
}
