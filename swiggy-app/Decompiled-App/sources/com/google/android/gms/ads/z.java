package com.google.android.gms.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.internal.ads.zzbui;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20274a;
    public final /* synthetic */ j b;

    public /* synthetic */ z(j jVar, int i2) {
        this.f20274a = i2;
        this.b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f20274a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                try {
                    b2 b2Var = jVar.f20226a;
                    b2Var.getClass();
                    try {
                        j0 j0Var = (j0) b2Var.f20069k;
                        if (j0Var != null) {
                            j0Var.zzB();
                        }
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
                    }
                } catch (IllegalStateException e3) {
                    zzbui.zza(jVar.getContext()).zzh(e3, "BaseAdView.resume");
                    return;
                }
                break;
            case 1:
                try {
                    b2 b2Var2 = jVar.f20226a;
                    b2Var2.getClass();
                    try {
                        j0 j0Var2 = (j0) b2Var2.f20069k;
                        if (j0Var2 != null) {
                            j0Var2.zzx();
                        }
                    } catch (RemoteException e4) {
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e4);
                    }
                } catch (IllegalStateException e5) {
                    zzbui.zza(jVar.getContext()).zzh(e5, "BaseAdView.destroy");
                    return;
                }
                break;
            default:
                try {
                    b2 b2Var3 = jVar.f20226a;
                    b2Var3.getClass();
                    try {
                        j0 j0Var3 = (j0) b2Var3.f20069k;
                        if (j0Var3 != null) {
                            j0Var3.zzz();
                        }
                    } catch (RemoteException e6) {
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e6);
                        return;
                    }
                } catch (IllegalStateException e7) {
                    zzbui.zza(jVar.getContext()).zzh(e7, "BaseAdView.pause");
                    return;
                }
                zzbui.zza(jVar.getContext()).zzh(e7, "BaseAdView.pause");
                break;
        }
    }
}
