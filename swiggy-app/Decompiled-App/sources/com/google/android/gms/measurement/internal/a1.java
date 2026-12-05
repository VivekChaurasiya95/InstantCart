package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends o1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicLong f21323l = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c1 f21324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c1 f21325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PriorityBlockingQueue f21326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedBlockingQueue f21327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b1 f21328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b1 f21329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f21330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Semaphore f21331k;

    public a1(f1 f1Var) {
        super(f1Var);
        this.f21330j = new Object();
        this.f21331k = new Semaphore(2);
        this.f21326f = new PriorityBlockingQueue();
        this.f21327g = new LinkedBlockingQueue();
        this.f21328h = new b1(this, "Thread death: Uncaught exception on worker thread");
        this.f21329i = new b1(this, "Thread death: Uncaught exception on network thread");
    }

    public final Object A(AtomicReference atomicReference, long j2, String str, Runnable runnable) {
        synchronized (atomicReference) {
            zzl().E(runnable);
            try {
                atomicReference.wait(j2);
            } catch (InterruptedException unused) {
                zzj().f21446j.b("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            zzj().f21446j.b("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void B(d1 d1Var) {
        synchronized (this.f21330j) {
            try {
                this.f21326f.add(d1Var);
                c1 c1Var = this.f21324d;
                if (c1Var == null) {
                    c1 c1Var2 = new c1(this, "Measurement Worker", this.f21326f);
                    this.f21324d = c1Var2;
                    c1Var2.setUncaughtExceptionHandler(this.f21328h);
                    this.f21324d.start();
                } else {
                    synchronized (c1Var.f21360a) {
                        c1Var.f21360a.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void C(Runnable runnable) {
        w();
        d1 d1Var = new d1(this, runnable, false, "Task exception on network thread");
        synchronized (this.f21330j) {
            try {
                this.f21327g.add(d1Var);
                c1 c1Var = this.f21325e;
                if (c1Var == null) {
                    c1 c1Var2 = new c1(this, "Measurement Network", this.f21327g);
                    this.f21325e = c1Var2;
                    c1Var2.setUncaughtExceptionHandler(this.f21329i);
                    this.f21325e.start();
                } else {
                    synchronized (c1Var.f21360a) {
                        c1Var.f21360a.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d1 D(Callable callable) {
        w();
        d1 d1Var = new d1(this, callable, true);
        if (Thread.currentThread() == this.f21324d) {
            d1Var.run();
            return d1Var;
        }
        B(d1Var);
        return d1Var;
    }

    public final void E(Runnable runnable) {
        w();
        com.google.android.gms.common.internal.c0.i(runnable);
        B(new d1(this, runnable, false, "Task exception on worker thread"));
    }

    public final void F(Runnable runnable) {
        w();
        B(new d1(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean G() {
        return Thread.currentThread() == this.f21324d;
    }

    public final void H() {
        if (Thread.currentThread() == this.f21325e) {
            return;
        }
        defpackage.e.f("Call expected from network thread");
    }

    @Override // androidx.compose.animation.core.v1
    public final void v() {
        if (Thread.currentThread() == this.f21324d) {
            return;
        }
        defpackage.e.f("Call expected from worker thread");
    }

    @Override // com.google.android.gms.measurement.internal.o1
    public final boolean y() {
        return false;
    }

    public final d1 z(Callable callable) {
        w();
        d1 d1Var = new d1(this, callable, false);
        if (Thread.currentThread() != this.f21324d) {
            B(d1Var);
            return d1Var;
        }
        if (!this.f21326f.isEmpty()) {
            zzj().f21446j.b("Callable skipped the worker queue.");
        }
        d1Var.run();
        return d1Var;
    }
}
