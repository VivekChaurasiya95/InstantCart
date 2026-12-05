package io.reactivex.processors;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import com.facebook.appevents.f;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
final class BehaviorProcessor$BehaviorSubscription<T> extends AtomicLong implements org.reactivestreams.c, io.reactivex.internal.util.a {
    private static final long serialVersionUID = 3293175281126227086L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86881a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f86883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f86884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f86885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f86886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f86887h;

    public BehaviorProcessor$BehaviorSubscription(org.reactivestreams.b bVar, a aVar) {
        this.f86881a = bVar;
        this.b = aVar;
    }

    public final void a(long j2, Object obj) {
        if (this.f86886g) {
            return;
        }
        if (!this.f86885f) {
            synchronized (this) {
                try {
                    if (this.f86886g) {
                        return;
                    }
                    if (this.f86887h == j2) {
                        return;
                    }
                    if (this.f86883d) {
                        j jVar = this.f86884e;
                        if (jVar == null) {
                            jVar = new j(16);
                            this.f86884e = jVar;
                        }
                        jVar.c(obj);
                        return;
                    }
                    this.f86882c = true;
                    this.f86885f = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        if (this.f86886g) {
            return;
        }
        this.f86886g = true;
        this.b.u(this);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            f.d(this, j2);
        }
    }

    @Override // io.reactivex.functions.d
    public final boolean test(Object obj) {
        if (this.f86886g) {
            return true;
        }
        if (NotificationLite.isComplete(obj)) {
            this.f86881a.onComplete();
            return true;
        }
        if (NotificationLite.isError(obj)) {
            this.f86881a.onError(NotificationLite.getError(obj));
            return true;
        }
        long j2 = get();
        if (j2 == 0) {
            cancel();
            this.f86881a.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            return true;
        }
        this.f86881a.onNext(NotificationLite.getValue(obj));
        if (j2 == Long.MAX_VALUE) {
            return false;
        }
        decrementAndGet();
        return false;
    }
}
