package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class z2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21733a;
    public final /* synthetic */ zzp b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u2 f21734c;

    public /* synthetic */ z2(u2 u2Var, zzp zzpVar, int i2) {
        this.f21733a = i2;
        this.b = zzpVar;
        this.f21734c = u2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i2 = this.f21733a;
        u2 u2Var = this.f21734c;
        zzp zzpVar = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = u2Var.f21653e;
                if (c0Var == null) {
                    u2Var.zzj().f21443g.b("Discarding data. Failed to send app launch");
                } else {
                    try {
                        c0Var.N(zzpVar);
                        ((f1) u2Var.b).k().F();
                        u2Var.D(c0Var, null, zzpVar);
                        u2Var.N();
                    } catch (RemoteException e2) {
                        u2Var.zzj().f21443g.c("Failed to send app launch to the service", e2);
                        return;
                    }
                }
                break;
            default:
                c0 c0Var2 = u2Var.f21653e;
                if (c0Var2 == null) {
                    u2Var.zzj().f21443g.b("Failed to send consent settings to service");
                } else {
                    try {
                        c0Var2.q0(zzpVar);
                        u2Var.N();
                    } catch (RemoteException e3) {
                        u2Var.zzj().f21443g.c("Failed to send consent settings to the service", e3);
                    }
                }
                break;
        }
    }
}
