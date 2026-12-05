package io.reactivex.subscribers;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import io.reactivex.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements f, org.reactivestreams.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86948a;
    public org.reactivestreams.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f86950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86951e;

    public c(org.reactivestreams.b bVar) {
        this.f86948a = bVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.b.cancel();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86951e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f86951e) {
                    return;
                }
                if (!this.f86949c) {
                    this.f86951e = true;
                    this.f86949c = true;
                    this.f86948a.onComplete();
                } else {
                    j jVar = this.f86950d;
                    if (jVar == null) {
                        jVar = new j(16);
                        this.f86950d = jVar;
                    }
                    jVar.c(NotificationLite.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86951e) {
            com.facebook.appevents.j.G(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f86951e) {
                    if (this.f86949c) {
                        this.f86951e = true;
                        j jVar = this.f86950d;
                        if (jVar == null) {
                            jVar = new j(16);
                            this.f86950d = jVar;
                        }
                        jVar.L(NotificationLite.error(th));
                        return;
                    }
                    this.f86951e = true;
                    this.f86949c = true;
                    z = false;
                }
                if (z) {
                    com.facebook.appevents.j.G(th);
                } else {
                    this.f86948a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        j jVar;
        if (this.f86951e) {
            return;
        }
        if (obj == null) {
            this.b.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f86951e) {
                    return;
                }
                if (this.f86949c) {
                    j jVar2 = this.f86950d;
                    if (jVar2 == null) {
                        jVar2 = new j(16);
                        this.f86950d = jVar2;
                    }
                    jVar2.c(NotificationLite.next(obj));
                    return;
                }
                this.f86949c = true;
                this.f86948a.onNext(obj);
                do {
                    synchronized (this) {
                        try {
                            jVar = this.f86950d;
                            if (jVar == null) {
                                this.f86949c = false;
                                return;
                            }
                            this.f86950d = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (!jVar.b(this.f86948a));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.b, cVar)) {
            this.b = cVar;
            this.f86948a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        this.b.request(j2);
    }
}
