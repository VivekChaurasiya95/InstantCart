package io.reactivex.internal.subscribers;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import io.reactivex.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class StrictSubscriber<T> extends AtomicInteger implements f, org.reactivestreams.c {
    private static final long serialVersionUID = -4945028590049415624L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86851a;
    public final AtomicThrowable b = new AtomicThrowable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f86852c = new AtomicLong();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f86853d = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f86854e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f86855f;

    public StrictSubscriber(org.reactivestreams.b bVar) {
        this.f86851a = bVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        if (this.f86855f) {
            return;
        }
        SubscriptionHelper.cancel(this.f86853d);
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        this.f86855f = true;
        org.reactivestreams.b bVar = this.f86851a;
        AtomicThrowable atomicThrowable = this.b;
        if (getAndIncrement() == 0) {
            atomicThrowable.getClass();
            Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
            if (thB != null) {
                bVar.onError(thB);
            } else {
                bVar.onComplete();
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86855f = true;
        org.reactivestreams.b bVar = this.f86851a;
        AtomicThrowable atomicThrowable = this.b;
        atomicThrowable.getClass();
        if (!io.reactivex.internal.util.b.a(atomicThrowable, th)) {
            j.G(th);
        } else if (getAndIncrement() == 0) {
            bVar.onError(io.reactivex.internal.util.b.b(atomicThrowable));
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            org.reactivestreams.b bVar = this.f86851a;
            bVar.onNext(obj);
            if (decrementAndGet() != 0) {
                AtomicThrowable atomicThrowable = this.b;
                atomicThrowable.getClass();
                Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
                if (thB != null) {
                    bVar.onError(thB);
                } else {
                    bVar.onComplete();
                }
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (this.f86854e.compareAndSet(false, true)) {
            this.f86851a.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.f86853d, this.f86852c, cVar);
        } else {
            cVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (j2 > 0) {
            SubscriptionHelper.deferredRequest(this.f86853d, this.f86852c, j2);
        } else {
            cancel();
            onError(new IllegalArgumentException(l.k(j2, "§3.9 violated: positive request amount required but it was ")));
        }
    }
}
