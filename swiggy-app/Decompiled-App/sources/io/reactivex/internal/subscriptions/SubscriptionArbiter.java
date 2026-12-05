package io.reactivex.internal.subscriptions;

import com.facebook.appevents.f;
import io.reactivex.internal.functions.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.c;

/* JADX INFO: loaded from: classes3.dex */
public class SubscriptionArbiter extends AtomicInteger implements c {
    private static final long serialVersionUID = -2189523197179400958L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f86866a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f86867c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f86868d = new AtomicLong();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicLong f86869e = new AtomicLong();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f86870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f86871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f86872h;

    public SubscriptionArbiter(boolean z) {
        this.f86870f = z;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        c();
    }

    public final void c() {
        int iAddAndGet = 1;
        long jE = 0;
        c cVar = null;
        do {
            c cVar2 = (c) this.f86867c.get();
            if (cVar2 != null) {
                cVar2 = (c) this.f86867c.getAndSet(null);
            }
            long andSet = this.f86868d.get();
            if (andSet != 0) {
                andSet = this.f86868d.getAndSet(0L);
            }
            long andSet2 = this.f86869e.get();
            if (andSet2 != 0) {
                andSet2 = this.f86869e.getAndSet(0L);
            }
            c cVar3 = this.f86866a;
            if (this.f86871g) {
                if (cVar3 != null) {
                    cVar3.cancel();
                    this.f86866a = null;
                }
                if (cVar2 != null) {
                    cVar2.cancel();
                }
            } else {
                long jE2 = this.b;
                if (jE2 != Long.MAX_VALUE) {
                    jE2 = f.e(jE2, andSet);
                    if (jE2 != Long.MAX_VALUE) {
                        jE2 -= andSet2;
                        if (jE2 < 0) {
                            SubscriptionHelper.reportMoreProduced(jE2);
                            jE2 = 0;
                        }
                    }
                    this.b = jE2;
                }
                if (cVar2 != null) {
                    if (cVar3 != null && this.f86870f) {
                        cVar3.cancel();
                    }
                    this.f86866a = cVar2;
                    if (jE2 != 0) {
                        jE = f.e(jE, jE2);
                        cVar = cVar2;
                    }
                } else if (cVar3 != null && andSet != 0) {
                    jE = f.e(jE, andSet);
                    cVar = cVar3;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jE != 0) {
            cVar.request(jE);
        }
    }

    public void cancel() {
        if (this.f86871g) {
            return;
        }
        this.f86871g = true;
        a();
    }

    public final void d(long j2) {
        if (this.f86872h) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            f.d(this.f86869e, j2);
            a();
            return;
        }
        long j3 = this.b;
        if (j3 != Long.MAX_VALUE) {
            long j4 = j3 - j2;
            if (j4 < 0) {
                SubscriptionHelper.reportMoreProduced(j4);
                j4 = 0;
            }
            this.b = j4;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        c();
    }

    public final void e(c cVar) {
        if (this.f86871g) {
            cVar.cancel();
            return;
        }
        d.b(cVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            c cVar2 = (c) this.f86867c.getAndSet(cVar);
            if (cVar2 != null && this.f86870f) {
                cVar2.cancel();
            }
            a();
            return;
        }
        c cVar3 = this.f86866a;
        if (cVar3 != null && this.f86870f) {
            cVar3.cancel();
        }
        this.f86866a = cVar;
        long j2 = this.b;
        if (decrementAndGet() != 0) {
            c();
        }
        if (j2 != 0) {
            cVar.request(j2);
        }
    }

    public void onSubscribe(c cVar) {
        e(cVar);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (!SubscriptionHelper.validate(j2) || this.f86872h) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            f.d(this.f86868d, j2);
            a();
            return;
        }
        long j3 = this.b;
        if (j3 != Long.MAX_VALUE) {
            long jE = f.e(j3, j2);
            this.b = jE;
            if (jE == Long.MAX_VALUE) {
                this.f86872h = true;
            }
        }
        c cVar = this.f86866a;
        if (decrementAndGet() != 0) {
            c();
        }
        if (cVar != null) {
            cVar.request(j2);
        }
    }
}
