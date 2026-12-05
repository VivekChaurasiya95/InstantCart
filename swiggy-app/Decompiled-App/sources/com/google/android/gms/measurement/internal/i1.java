package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21468a;
    public /* synthetic */ zzp b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ h1 f21469c;

    public /* synthetic */ i1(h1 h1Var, zzp zzpVar, int i2) {
        this.f21468a = i2;
        this.b = zzpVar;
        this.f21469c = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21468a) {
            case 0:
                h1 h1Var = this.f21469c;
                zzp zzpVar = this.b;
                u3 u3Var = h1Var.f21450a;
                u3Var.X();
                u3Var.Q(zzpVar);
                break;
            case 1:
                u3 u3Var2 = this.f21469c.f21450a;
                u3Var2.X();
                zzp zzpVar2 = this.b;
                u3Var2.zzl().v();
                u3Var2.Y();
                com.google.android.gms.common.internal.c0.i(zzpVar2);
                String str = zzpVar2.f21758a;
                com.google.android.gms.common.internal.c0.f(str);
                if (u3Var2.M().I(null, t.f1)) {
                    int i2 = 0;
                    if (u3Var2.M().I(null, t.i0)) {
                        ((com.google.android.gms.common.util.c) u3Var2.zzb()).getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int iC = u3Var2.M().C(null, t.U);
                        u3Var2.M();
                        long jLongValue = jCurrentTimeMillis - ((Long) t.f21625e.a(null)).longValue();
                        while (i2 < iC && u3Var2.v(jLongValue, null)) {
                            i2++;
                        }
                    } else {
                        u3Var2.M();
                        long jIntValue = ((Integer) t.f21632l.a(null)).intValue();
                        while (i2 < jIntValue && u3Var2.v(0L, str)) {
                            i2++;
                        }
                    }
                    if (u3Var2.M().I(null, t.j0)) {
                        u3Var2.z();
                    }
                    break;
                }
                break;
            default:
                u3 u3Var3 = this.f21469c.f21450a;
                u3Var3.X();
                zzp zzpVar3 = this.b;
                u3Var3.zzl().v();
                u3Var3.Y();
                com.google.android.gms.common.internal.c0.f(zzpVar3.f21758a);
                u3Var3.R(zzpVar3);
                u3Var3.Q(zzpVar3);
                break;
        }
    }
}
