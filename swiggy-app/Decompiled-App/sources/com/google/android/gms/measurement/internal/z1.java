package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21731a;
    public /* synthetic */ AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ x1 f21732c;

    public /* synthetic */ z1(x1 x1Var, AtomicReference atomicReference, int i2) {
        this.f21731a = i2;
        this.b = atomicReference;
        this.f21732c = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21731a) {
            case 0:
                x1 x1Var = this.f21732c;
                AtomicReference atomicReference = this.b;
                Bundle bundleJ0 = x1Var.t().p.j0();
                u2 u2VarM = ((f1) x1Var.b).m();
                if (bundleJ0 == null) {
                    bundleJ0 = new Bundle();
                }
                u2VarM.v();
                u2VarM.z();
                u2VarM.E(new androidx.appcompat.view.menu.f(u2VarM, atomicReference, u2VarM.O(false), bundleJ0, 6));
                return;
            case 1:
                synchronized (this.b) {
                    try {
                        try {
                            AtomicReference atomicReference2 = this.b;
                            f1 f1Var = (f1) this.f21732c.b;
                            f fVar = f1Var.f21416g;
                            String strC = f1Var.j().C();
                            fVar.getClass();
                            atomicReference2.set(Boolean.valueOf(fVar.I(strC, t.M)));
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
            case 2:
                synchronized (this.b) {
                    try {
                        try {
                            AtomicReference atomicReference3 = this.b;
                            f1 f1Var2 = (f1) this.f21732c.b;
                            f fVar2 = f1Var2.f21416g;
                            String strC2 = f1Var2.j().C();
                            fVar2.getClass();
                            atomicReference3.set(fVar2.F(strC2, t.N));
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
            default:
                synchronized (this.b) {
                    try {
                        try {
                            AtomicReference atomicReference4 = this.b;
                            f1 f1Var3 = (f1) this.f21732c.b;
                            atomicReference4.set(Integer.valueOf(f1Var3.f21416g.C(f1Var3.j().C(), t.P)));
                            this.b.notify();
                        } catch (Throwable th5) {
                            this.b.notify();
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return;
        }
    }

    public /* synthetic */ z1() {
        this.f21731a = 0;
    }
}
