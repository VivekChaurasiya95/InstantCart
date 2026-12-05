package io.reactivex.processors;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import io.reactivex.f;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends b {
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f86901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f86902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f86903e;

    public d(b bVar) {
        this.b = bVar;
    }

    @Override // io.reactivex.d
    public final void o(f fVar) {
        this.b.a(fVar);
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (this.f86903e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f86903e) {
                    return;
                }
                this.f86903e = true;
                if (!this.f86901c) {
                    this.f86901c = true;
                    this.b.onComplete();
                    return;
                }
                j jVar = this.f86902d;
                if (jVar == null) {
                    jVar = new j(16);
                    this.f86902d = jVar;
                }
                jVar.c(NotificationLite.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86903e) {
            com.facebook.appevents.j.G(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.f86903e) {
                    this.f86903e = true;
                    if (this.f86901c) {
                        j jVar = this.f86902d;
                        if (jVar == null) {
                            jVar = new j(16);
                            this.f86902d = jVar;
                        }
                        jVar.L(NotificationLite.error(th));
                        return;
                    }
                    this.f86901c = true;
                    z = false;
                }
                if (z) {
                    com.facebook.appevents.j.G(th);
                } else {
                    this.b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86903e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f86903e) {
                    return;
                }
                if (!this.f86901c) {
                    this.f86901c = true;
                    this.b.onNext(obj);
                    s();
                } else {
                    j jVar = this.f86902d;
                    if (jVar == null) {
                        jVar = new j(16);
                        this.f86902d = jVar;
                    }
                    jVar.c(NotificationLite.next(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        boolean z = true;
        if (!this.f86903e) {
            synchronized (this) {
                try {
                    if (!this.f86903e) {
                        if (this.f86901c) {
                            j jVar = this.f86902d;
                            if (jVar == null) {
                                jVar = new j(16);
                                this.f86902d = jVar;
                            }
                            jVar.c(NotificationLite.subscription(cVar));
                            return;
                        }
                        this.f86901c = true;
                        z = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            cVar.cancel();
        } else {
            this.b.onSubscribe(cVar);
            s();
        }
    }

    public final void s() {
        j jVar;
        while (true) {
            synchronized (this) {
                try {
                    jVar = this.f86902d;
                    if (jVar == null) {
                        this.f86901c = false;
                        return;
                    }
                    this.f86902d = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            jVar.b(this.b);
        }
    }
}
