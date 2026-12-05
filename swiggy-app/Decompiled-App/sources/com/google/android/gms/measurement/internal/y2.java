package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class y2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21724a;
    public final /* synthetic */ zzp b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u2 f21725c;

    public /* synthetic */ y2(u2 u2Var, zzp zzpVar, int i2) {
        this.f21724a = i2;
        this.b = zzpVar;
        this.f21725c = u2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21724a;
        u2 u2Var = this.f21725c;
        zzp zzpVar = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = u2Var.f21653e;
                if (c0Var != null) {
                    try {
                        c0Var.O(zzpVar);
                    } catch (RemoteException e2) {
                        u2Var.zzj().f21443g.c("Failed to reset data on the service: remote exception", e2);
                    }
                    u2Var.N();
                } else {
                    u2Var.zzj().f21443g.b("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                c0 c0Var2 = u2Var.f21653e;
                if (c0Var2 == null) {
                    u2Var.zzj().f21446j.b("Failed to send app backgrounded");
                } else {
                    try {
                        c0Var2.G(zzpVar);
                        u2Var.N();
                    } catch (RemoteException e3) {
                        u2Var.zzj().f21443g.c("Failed to send app backgrounded to the service", e3);
                        return;
                    }
                }
                break;
            default:
                c0 c0Var3 = u2Var.f21653e;
                if (c0Var3 == null) {
                    u2Var.zzj().f21443g.b("Failed to send measurementEnabled to service");
                } else {
                    try {
                        c0Var3.i0(zzpVar);
                        u2Var.N();
                    } catch (RemoteException e4) {
                        u2Var.zzj().f21443g.c("Failed to send measurementEnabled to the service", e4);
                    }
                }
                break;
        }
    }
}
