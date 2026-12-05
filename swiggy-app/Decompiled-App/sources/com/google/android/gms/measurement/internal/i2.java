package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class i2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21470a;
    public final /* synthetic */ AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x1 f21471c;

    public /* synthetic */ i2(x1 x1Var, AtomicReference atomicReference, int i2) {
        this.f21470a = i2;
        this.b = atomicReference;
        this.f21471c = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21470a) {
            case 0:
                synchronized (this.b) {
                    try {
                        try {
                            AtomicReference atomicReference = this.b;
                            f1 f1Var = (f1) this.f21471c.b;
                            atomicReference.set(Long.valueOf(f1Var.f21416g.D(f1Var.j().C(), t.O)));
                            this.b.notify();
                        } catch (Throwable th) {
                            this.b.notify();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                synchronized (this.b) {
                    try {
                        try {
                            AtomicReference atomicReference2 = this.b;
                            f1 f1Var2 = (f1) this.f21471c.b;
                            atomicReference2.set(Double.valueOf(f1Var2.f21416g.w(f1Var2.j().C(), t.Q)));
                            this.b.notify();
                        } catch (Throwable th3) {
                            this.b.notify();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
        }
    }
}
