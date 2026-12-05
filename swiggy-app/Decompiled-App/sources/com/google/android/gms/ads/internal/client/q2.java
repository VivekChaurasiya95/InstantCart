package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbpl;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.ads.zzbuk;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes4.dex */
public final class q2 extends com.google.android.gms.dynamic.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zzbuk f20121a;

    /* JADX WARN: Code duplicated, block: B:37:0x0095  */
    public final j0 a(Context context, zzr zzrVar, String str, zzbpl zzbplVar, int i2) {
        Throwable th;
        zzbcv.zza(context);
        if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzkW)).booleanValue()) {
            try {
                IBinder iBinderD = ((k0) in.swiggy.android.feature.fingerprint.e.y0(context, "com.google.android.gms.ads.ChimeraAdManagerCreatorImpl", new m(1))).d(new com.google.android.gms.dynamic.b(context), zzrVar, str, zzbplVar, i2);
                if (iBinderD != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinderD.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                    return iInterfaceQueryLocalInterface instanceof j0 ? (j0) iInterfaceQueryLocalInterface : new i0(iBinderD);
                }
            } catch (RemoteException e2) {
                e = e2;
                Exception exc = e;
                zzbuk zzbukVarZza = zzbui.zza(context);
                this.f20121a = zzbukVarZza;
                zzbukVarZza.zzh(exc, "AdManagerCreator.newAdManagerByDynamiteLoader");
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", exc);
                return null;
            } catch (com.google.android.gms.ads.internal.util.client.zzr e3) {
                e = e3;
                Exception exc2 = e;
                zzbuk zzbukVarZza2 = zzbui.zza(context);
                this.f20121a = zzbukVarZza2;
                zzbukVarZza2.zzh(exc2, "AdManagerCreator.newAdManagerByDynamiteLoader");
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", exc2);
                return null;
            } catch (NullPointerException e4) {
                e = e4;
                Exception exc3 = e;
                zzbuk zzbukVarZza3 = zzbui.zza(context);
                this.f20121a = zzbukVarZza3;
                zzbukVarZza3.zzh(exc3, "AdManagerCreator.newAdManagerByDynamiteLoader");
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", exc3);
                return null;
            }
        } else {
            try {
                IBinder iBinderD2 = ((k0) getRemoteCreatorInstance(context)).d(new com.google.android.gms.dynamic.b(context), zzrVar, str, zzbplVar, i2);
                if (iBinderD2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderD2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                    return iInterfaceQueryLocalInterface2 instanceof j0 ? (j0) iInterfaceQueryLocalInterface2 : new i0(iBinderD2);
                }
            } catch (RemoteException e5) {
                e = e5;
                th = e;
                if (com.google.android.gms.ads.internal.util.client.e.h(3)) {
                    LogInstrumentation.d("Ads", "Could not create remote AdManager.", th);
                }
            } catch (RemoteCreator$RemoteCreatorException e6) {
                e = e6;
                th = e;
                if (com.google.android.gms.ads.internal.util.client.e.h(3)) {
                    LogInstrumentation.d("Ads", "Could not create remote AdManager.", th);
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.c
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
        return iInterfaceQueryLocalInterface instanceof k0 ? (k0) iInterfaceQueryLocalInterface : new k0(iBinder);
    }
}
