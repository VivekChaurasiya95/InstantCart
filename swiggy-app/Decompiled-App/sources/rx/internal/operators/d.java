package rx.internal.operators;

import androidx.camera.camera2.internal.l;
import java.util.AbstractQueue;
import java.util.concurrent.atomic.AtomicLong;
import rx.exceptions.MissingBackpressureException;
import rx.internal.util.unsafe.SpscArrayQueue;
import rx.internal.util.unsafe.UnsafeAccess;
import rx.j;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends j implements rx.functions.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f90990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rx.h f90991f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractQueue f90993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f90994i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f90995j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Throwable f90998m;
    public long n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicLong f90996k = new AtomicLong();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicLong f90997l = new AtomicLong();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f90992g = a.f90984a;

    public d(rx.i iVar, j jVar, int i2) {
        this.f90990e = jVar;
        this.f90991f = iVar.a();
        i2 = i2 <= 0 ? rx.internal.util.e.b : i2;
        this.f90994i = i2 - (i2 >> 2);
        if (UnsafeAccess.isUnsafeAvailable()) {
            this.f90993h = new SpscArrayQueue(i2);
        } else {
            this.f90993h = new rx.internal.util.atomic.a(i2);
        }
        e(i2);
    }

    @Override // rx.functions.a
    public final void call() {
        long j2;
        long j3;
        long j4;
        long j5 = this.n;
        AbstractQueue abstractQueue = this.f90993h;
        j jVar = this.f90990e;
        a aVar = this.f90992g;
        long jAddAndGet = 1;
        do {
            long j6 = this.f90996k.get();
            while (j6 != j5) {
                boolean z = this.f90995j;
                Object objPoll = abstractQueue.poll();
                boolean z2 = objPoll == null;
                if (g(z, z2, jVar, abstractQueue)) {
                    return;
                }
                if (z2) {
                    break;
                }
                aVar.getClass();
                if (objPoll == a.f90985c) {
                    objPoll = null;
                }
                jVar.onNext(objPoll);
                j5++;
                if (j5 == this.f90994i) {
                    AtomicLong atomicLong = this.f90996k;
                    do {
                        j2 = atomicLong.get();
                        if (j2 == Long.MAX_VALUE) {
                            j3 = Long.MAX_VALUE;
                            j4 = 0;
                            break;
                        } else {
                            j4 = 0;
                            j3 = j2 - j5;
                            if (j3 < 0) {
                                defpackage.e.f(l.k(j3, "More produced than requested: "));
                                return;
                            }
                        }
                    } while (!atomicLong.compareAndSet(j2, j3));
                    e(j5);
                    j6 = j3;
                    j5 = j4;
                }
            }
            if (j6 == j5 && g(this.f90995j, abstractQueue.isEmpty(), jVar, abstractQueue)) {
                return;
            }
            this.n = j5;
            jAddAndGet = this.f90997l.addAndGet(-jAddAndGet);
        } while (jAddAndGet != 0);
    }

    @Override // rx.e
    public final void d() {
        if (this.f91066a.b || this.f90995j) {
            return;
        }
        this.f90995j = true;
        h();
    }

    public final boolean g(boolean z, boolean z2, j jVar, AbstractQueue abstractQueue) {
        if (jVar.f91066a.b) {
            abstractQueue.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.f90998m;
        if (th != null) {
            abstractQueue.clear();
            try {
                jVar.onError(th);
                return true;
            } finally {
                this.f90991f.b();
            }
        }
        if (!z2) {
            return false;
        }
        try {
            jVar.d();
            return true;
        } finally {
            this.f90991f.b();
        }
    }

    public final void h() {
        if (this.f90997l.getAndIncrement() == 0) {
            this.f90991f.c(this);
        }
    }

    @Override // rx.e
    public final void onError(Throwable th) {
        if (this.f91066a.b || this.f90995j) {
            rx.plugins.c.f91072d.a().getClass();
            return;
        }
        this.f90998m = th;
        this.f90995j = true;
        h();
    }

    @Override // rx.e
    public final void onNext(Object obj) {
        if (this.f91066a.b || this.f90995j) {
            return;
        }
        AbstractQueue abstractQueue = this.f90993h;
        this.f90992g.getClass();
        if (obj == null) {
            obj = a.f90985c;
        }
        if (abstractQueue.offer(obj)) {
            h();
        } else {
            onError(new MissingBackpressureException());
        }
    }
}
