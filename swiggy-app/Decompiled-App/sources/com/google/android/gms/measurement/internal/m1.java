package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class m1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21528a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21529c;

    public /* synthetic */ m1(int i2, Object obj, Object obj2) {
        this.f21528a = i2;
        this.f21529c = obj2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f21528a;
        Object obj = this.f21529c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                u3 u3Var = ((h1) obj2).f21450a;
                u3Var.X();
                return new zzak(u3Var.b(((zzp) obj).f21758a));
            case 1:
                u3 u3Var2 = ((h1) obj2).f21450a;
                u3Var2.X();
                i iVar = u3Var2.f21660c;
                u3.p(iVar);
                return iVar.z0((String) obj);
            default:
                u3 u3Var3 = (u3) obj2;
                zzp zzpVar = (zzp) obj;
                String str = zzpVar.f21758a;
                com.google.android.gms.common.internal.c0.i(str);
                q1 q1VarC = u3Var3.C(str);
                zzjc$zza zzjc_zza = zzjc$zza.ANALYTICS_STORAGE;
                if (q1VarC.i(zzjc_zza) && q1.e(100, zzpVar.v).i(zzjc_zza)) {
                    return u3Var3.d(zzpVar).g();
                }
                u3Var3.zzj().o.b("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }
}
