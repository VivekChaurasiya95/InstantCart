package io.reactivex.processors;

import com.facebook.appevents.f;
import com.facebook.appevents.j;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends b {
    public final io.reactivex.internal.queue.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f86904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f86905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Throwable f86907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f86908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f86909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f86910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BasicIntQueueSubscription f86911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicLong f86912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f86913l;

    public e() {
        io.reactivex.internal.functions.d.c(8, "capacityHint");
        this.b = new io.reactivex.internal.queue.b(8);
        this.f86904c = new AtomicReference(null);
        this.f86905d = true;
        this.f86908g = new AtomicReference();
        this.f86910i = new AtomicBoolean();
        this.f86911j = new BasicIntQueueSubscription<Object>() { // from class: io.reactivex.processors.UnicastProcessor$UnicastQueueSubscription
            private static final long serialVersionUID = -4896760517184205454L;

            @Override // org.reactivestreams.c
            public final void cancel() {
                if (this.f86889a.f86909h) {
                    return;
                }
                this.f86889a.f86909h = true;
                Runnable runnable = (Runnable) this.f86889a.f86904c.getAndSet(null);
                if (runnable != null) {
                    runnable.run();
                }
                e eVar = this.f86889a;
                if (eVar.f86913l || eVar.f86911j.getAndIncrement() != 0) {
                    return;
                }
                this.f86889a.b.clear();
                this.f86889a.f86908g.lazySet(null);
            }

            @Override // io.reactivex.internal.fuseable.g
            public final void clear() {
                this.f86889a.b.clear();
            }

            @Override // io.reactivex.internal.fuseable.g
            public final boolean isEmpty() {
                return this.f86889a.b.isEmpty();
            }

            @Override // io.reactivex.internal.fuseable.g
            public final Object poll() {
                return this.f86889a.b.poll();
            }

            @Override // org.reactivestreams.c
            public final void request(long j2) {
                if (SubscriptionHelper.validate(j2)) {
                    e eVar = this.f86889a;
                    f.d(eVar.f86912k, j2);
                    eVar.t();
                }
            }

            @Override // io.reactivex.internal.fuseable.c
            public final int requestFusion(int i2) {
                this.f86889a.f86913l = true;
                return 2;
            }
        };
        this.f86912k = new AtomicLong();
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        if (this.f86910i.get() || !this.f86910i.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), fVar);
            return;
        }
        fVar.onSubscribe(this.f86911j);
        this.f86908g.set(fVar);
        if (this.f86909h) {
            this.f86908g.lazySet(null);
        } else {
            t();
        }
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86906e || this.f86909h) {
            return;
        }
        this.f86906e = true;
        Runnable runnable = (Runnable) this.f86904c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        t();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        io.reactivex.internal.functions.d.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f86906e || this.f86909h) {
            j.G(th);
            return;
        }
        this.f86907f = th;
        this.f86906e = true;
        Runnable runnable = (Runnable) this.f86904c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        t();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        io.reactivex.internal.functions.d.b(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f86906e || this.f86909h) {
            return;
        }
        this.b.offer(obj);
        t();
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (this.f86906e || this.f86909h) {
            cVar.cancel();
        } else {
            cVar.request(Long.MAX_VALUE);
        }
    }

    public final boolean s(boolean z, boolean z2, boolean z3, org.reactivestreams.b bVar, io.reactivex.internal.queue.b bVar2) {
        if (this.f86909h) {
            bVar2.clear();
            this.f86908g.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.f86907f != null) {
            bVar2.clear();
            this.f86908g.lazySet(null);
            bVar.onError(this.f86907f);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.f86907f;
        this.f86908g.lazySet(null);
        if (th != null) {
            bVar.onError(th);
            return true;
        }
        bVar.onComplete();
        return true;
    }

    public final void t() {
        if (this.f86911j.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        org.reactivestreams.b bVar = (org.reactivestreams.b) this.f86908g.get();
        int iAddAndGet2 = 1;
        while (bVar == null) {
            iAddAndGet2 = this.f86911j.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                bVar = (org.reactivestreams.b) this.f86908g.get();
            }
        }
        boolean z = this.f86913l;
        io.reactivex.internal.queue.b bVar2 = this.b;
        boolean z2 = this.f86905d;
        if (z) {
            while (!this.f86909h) {
                boolean z3 = this.f86906e;
                if (!z2 && z3 && this.f86907f != null) {
                    bVar2.clear();
                    this.f86908g.lazySet(null);
                    bVar.onError(this.f86907f);
                    return;
                }
                bVar.onNext(null);
                if (z3) {
                    this.f86908g.lazySet(null);
                    Throwable th = this.f86907f;
                    if (th != null) {
                        bVar.onError(th);
                        return;
                    } else {
                        bVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = this.f86911j.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            bVar2.clear();
            this.f86908g.lazySet(null);
            return;
        }
        boolean z4 = !z2;
        int iAddAndGet3 = 1;
        while (true) {
            long j2 = this.f86912k.get();
            long j3 = 0;
            while (j2 != j3) {
                boolean z5 = this.f86906e;
                Object objPoll = bVar2.poll();
                boolean z6 = objPoll == null;
                if (s(z4, z5, z6, bVar, bVar2)) {
                    return;
                }
                if (z6) {
                    break;
                }
                bVar.onNext(objPoll);
                j3++;
            }
            if (j2 == j3 && s(z4, this.f86906e, bVar2.isEmpty(), bVar, bVar2)) {
                return;
            }
            if (j3 != 0 && j2 != Long.MAX_VALUE) {
                this.f86912k.addAndGet(-j3);
            }
            iAddAndGet3 = this.f86911j.addAndGet(-iAddAndGet3);
            if (iAddAndGet3 == 0) {
                return;
            } else {
                z4 = z4;
            }
        }
    }
}
