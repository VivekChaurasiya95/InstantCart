package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class x2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21717a;
    public final /* synthetic */ zzp b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f21719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractSafeParcelable f21720e;

    public x2(u2 u2Var, zzp zzpVar, boolean z, zzaf zzafVar, zzaf zzafVar2) {
        this.f21717a = 1;
        this.b = zzpVar;
        this.f21718c = z;
        this.f21720e = zzafVar;
        this.f21719d = u2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i2 = this.f21717a;
        boolean z = this.f21718c;
        u2 u2Var = this.f21719d;
        zzp zzpVar = this.b;
        AbstractSafeParcelable abstractSafeParcelable = this.f21720e;
        switch (i2) {
            case 0:
                c0 c0Var = u2Var.f21653e;
                if (c0Var != null) {
                    u2Var.D(c0Var, z ? null : (zzok) abstractSafeParcelable, zzpVar);
                    u2Var.N();
                } else {
                    u2Var.zzj().f21443g.b("Discarding data. Failed to set user property");
                }
                break;
            case 1:
                c0 c0Var2 = u2Var.f21653e;
                if (c0Var2 != null) {
                    u2Var.D(c0Var2, z ? null : (zzaf) abstractSafeParcelable, zzpVar);
                    u2Var.N();
                } else {
                    u2Var.zzj().f21443g.b("Discarding data. Failed to send conditional user property to service");
                }
                break;
            default:
                zzbh zzbhVar = (zzbh) abstractSafeParcelable;
                c0 c0Var3 = u2Var.f21653e;
                if (c0Var3 != null) {
                    u2Var.D(c0Var3, z ? null : zzbhVar, zzpVar);
                    u2Var.N();
                } else {
                    u2Var.zzj().f21443g.b("Discarding data. Failed to send event to service");
                }
                break;
        }
    }

    public /* synthetic */ x2(u2 u2Var, zzp zzpVar, boolean z, AbstractSafeParcelable abstractSafeParcelable, int i2) {
        this.f21717a = i2;
        this.b = zzpVar;
        this.f21718c = z;
        this.f21720e = abstractSafeParcelable;
        this.f21719d = u2Var;
    }
}
