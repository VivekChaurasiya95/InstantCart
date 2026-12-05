package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21706a = 0;
    public /* synthetic */ Object b;

    public x0(h1 h1Var, zzbh zzbhVar, String str) {
        this.b = h1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f21706a) {
            case 0:
                return new com.google.android.gms.internal.measurement.zzr(((v0) this.b).f21679l);
            default:
                u3 u3Var = ((h1) this.b).f21450a;
                u3Var.X();
                p2 p2Var = u3Var.f21665h;
                u3.p(p2Var);
                p2Var.v();
                ((f1) p2Var.b).getClass();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public /* synthetic */ x0() {
    }
}
