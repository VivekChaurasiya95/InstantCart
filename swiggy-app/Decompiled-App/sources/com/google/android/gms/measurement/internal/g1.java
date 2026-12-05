package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21431a;
    public /* synthetic */ zzp b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ h1 f21432c;

    public /* synthetic */ g1(h1 h1Var, zzp zzpVar, int i2) {
        this.f21431a = i2;
        this.b = zzpVar;
        this.f21432c = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21431a) {
            case 0:
                h1 h1Var = this.f21432c;
                zzp zzpVar = this.b;
                u3 u3Var = h1Var.f21450a;
                u3Var.X();
                u3Var.R(zzpVar);
                break;
            case 1:
                u3 u3Var2 = this.f21432c.f21450a;
                u3Var2.X();
                zzp zzpVar2 = this.b;
                u3Var2.zzl().v();
                u3Var2.Y();
                com.google.android.gms.common.internal.c0.f(zzpVar2.f21758a);
                u3Var2.d(zzpVar2);
                break;
            case 2:
                u3 u3Var3 = this.f21432c.f21450a;
                u3Var3.X();
                u3Var3.L(this.b);
                break;
            default:
                u3 u3Var4 = this.f21432c.f21450a;
                u3Var4.X();
                u3Var4.N(this.b);
                break;
        }
    }
}
