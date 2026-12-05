package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21646a;
    public /* synthetic */ u2 b;

    public /* synthetic */ t2(int i2) {
        this.f21646a = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21646a;
        u2 u2Var = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = u2Var.f21653e;
                if (c0Var == null) {
                    u2Var.zzj().f21443g.b("Failed to send storage consent settings to service");
                } else {
                    try {
                        c0Var.m0(u2Var.O(false));
                        u2Var.N();
                    } catch (RemoteException e2) {
                        u2Var.zzj().f21443g.c("Failed to send storage consent settings to the service", e2);
                        return;
                    }
                }
                break;
            default:
                c0 c0Var2 = u2Var.f21653e;
                if (c0Var2 == null) {
                    u2Var.zzj().f21443g.b("Failed to send Dma consent settings to service");
                } else {
                    try {
                        c0Var2.z0(u2Var.O(false));
                        u2Var.N();
                    } catch (RemoteException e3) {
                        u2Var.zzj().f21443g.c("Failed to send Dma consent settings to the service", e3);
                    }
                }
                break;
        }
    }
}
