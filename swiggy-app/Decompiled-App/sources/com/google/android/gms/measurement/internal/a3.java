package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class a3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21334a;
    public final /* synthetic */ zzp b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f21335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f21336d;

    public /* synthetic */ a3(u2 u2Var, zzp zzpVar, Bundle bundle, int i2) {
        this.f21334a = i2;
        this.b = zzpVar;
        this.f21335c = bundle;
        this.f21336d = u2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21334a;
        Bundle bundle = this.f21335c;
        u2 u2Var = this.f21336d;
        zzp zzpVar = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = u2Var.f21653e;
                if (c0Var == null) {
                    u2Var.zzj().f21443g.b("Failed to send default event parameters to service");
                } else {
                    try {
                        c0Var.mo237a(bundle, zzpVar);
                    } catch (RemoteException e2) {
                        u2Var.zzj().f21443g.c("Failed to send default event parameters to service", e2);
                        return;
                    }
                }
                break;
            default:
                c0 c0Var2 = u2Var.f21653e;
                if (c0Var2 == null) {
                    u2Var.zzj().f21443g.b("Failed to send default event parameters to service");
                } else {
                    try {
                        c0Var2.c0(bundle, zzpVar);
                    } catch (RemoteException e3) {
                        u2Var.zzj().f21443g.c("Failed to send default event parameters to service", e3);
                    }
                }
                break;
        }
    }
}
