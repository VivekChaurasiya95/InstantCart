package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
final class FlowableOnBackpressureBuffer$BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements io.reactivex.f {
    private static final long serialVersionUID = -2514538129242366402L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86519a;
    public final io.reactivex.internal.fuseable.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.a f86520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.reactivestreams.c f86521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f86523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f86524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLong f86525h = new AtomicLong();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f86526i;

    public FlowableOnBackpressureBuffer$BackpressureBufferSubscriber(org.reactivestreams.b bVar, int i2, boolean z, io.reactivex.internal.functions.a aVar) {
        this.f86519a = bVar;
        this.f86520c = aVar;
        this.b = z ? new io.reactivex.internal.queue.b(i2) : new SpscArrayQueue(i2);
    }

    public final boolean a(boolean z, boolean z2, org.reactivestreams.b bVar) {
        if (this.f86522e) {
            this.b.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f86524g;
        if (th != null) {
            this.b.clear();
            bVar.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        bVar.onComplete();
        return true;
    }

    public final void c() {
        if (getAndIncrement() == 0) {
            io.reactivex.internal.fuseable.f fVar = this.b;
            org.reactivestreams.b bVar = this.f86519a;
            int iAddAndGet = 1;
            while (!a(this.f86523f, fVar.isEmpty(), bVar)) {
                long j2 = this.f86525h.get();
                long j3 = 0;
                while (j3 != j2) {
                    boolean z = this.f86523f;
                    Object objPoll = fVar.poll();
                    boolean z2 = objPoll == null;
                    if (a(z, z2, bVar)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    bVar.onNext(objPoll);
                    j3++;
                }
                if (j3 == j2 && a(this.f86523f, fVar.isEmpty(), bVar)) {
                    return;
                }
                if (j3 != 0 && j2 != Long.MAX_VALUE) {
                    this.f86525h.addAndGet(-j3);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        if (this.f86522e) {
            return;
        }
        this.f86522e = true;
        this.f86521d.cancel();
        if (getAndIncrement() == 0) {
            this.b.clear();
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        this.b.clear();
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86523f = true;
        if (this.f86526i) {
            this.f86519a.onComplete();
        } else {
            c();
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86524g = th;
        this.f86523f = true;
        if (this.f86526i) {
            this.f86519a.onError(th);
        } else {
            c();
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.b.offer(obj)) {
            if (this.f86526i) {
                this.f86519a.onNext(null);
                return;
            } else {
                c();
                return;
            }
        }
        this.f86521d.cancel();
        MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
        try {
            this.f86520c.run();
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            missingBackpressureException.initCause(th);
        }
        onError(missingBackpressureException);
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86521d, cVar)) {
            this.f86521d = cVar;
            this.f86519a.onSubscribe(this);
            cVar.request(Long.MAX_VALUE);
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        return this.b.poll();
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (this.f86526i || !SubscriptionHelper.validate(j2)) {
            return;
        }
        com.facebook.appevents.f.d(this.f86525h, j2);
        c();
    }

    @Override // io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        this.f86526i = true;
        return 2;
    }
}
