package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.ads.zzbuk;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f20116c;

    public p(r rVar, Context context) {
        this.b = context;
        this.f20116c = rVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object a() {
        r.d(this.b, "mobile_ads_settings");
        return new j2("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        a1 z0Var;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(9, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            z0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            z0Var = iInterfaceQueryLocalInterface instanceof a1 ? (a1) iInterfaceQueryLocalInterface : new z0(strongBinder);
        }
        parcelZzda.recycle();
        return z0Var;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        Context context = this.b;
        zzbcv.zza(context);
        boolean zBooleanValue = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzkW)).booleanValue();
        r rVar = this.f20116c;
        if (!zBooleanValue) {
            f2 f2Var = (f2) rVar.f20124d;
            try {
                com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(context);
                b1 b1Var = (b1) f2Var.getRemoteCreatorInstance(context);
                Parcel parcelZza = b1Var.zza();
                zzaym.zzf(parcelZza, bVar);
                parcelZza.writeInt(251815200);
                Parcel parcelZzda = b1Var.zzda(1, parcelZza);
                IBinder strongBinder = parcelZzda.readStrongBinder();
                parcelZzda.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
                return iInterfaceQueryLocalInterface instanceof a1 ? (a1) iInterfaceQueryLocalInterface : new z0(strongBinder);
            } catch (RemoteException e2) {
                e = e2;
                com.google.android.gms.ads.internal.util.client.e.f("Could not get remote MobileAdsSettingManager.", e);
                return null;
            } catch (RemoteCreator$RemoteCreatorException e3) {
                e = e3;
                com.google.android.gms.ads.internal.util.client.e.f("Could not get remote MobileAdsSettingManager.", e);
                return null;
            }
        }
        try {
            com.google.android.gms.dynamic.b bVar2 = new com.google.android.gms.dynamic.b(context);
            b1 b1Var2 = (b1) in.swiggy.android.feature.fingerprint.e.y0(context, "com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl", new o(0));
            Parcel parcelZza2 = b1Var2.zza();
            zzaym.zzf(parcelZza2, bVar2);
            parcelZza2.writeInt(251815200);
            Parcel parcelZzda2 = b1Var2.zzda(1, parcelZza2);
            IBinder strongBinder2 = parcelZzda2.readStrongBinder();
            parcelZzda2.recycle();
            if (strongBinder2 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            return iInterfaceQueryLocalInterface2 instanceof a1 ? (a1) iInterfaceQueryLocalInterface2 : new z0(strongBinder2);
        } catch (RemoteException e4) {
            e = e4;
            zzbuk zzbukVarZza = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza;
            zzbukVarZza.zzh(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e5) {
            e = e5;
            zzbuk zzbukVarZza2 = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza2;
            zzbukVarZza2.zzh(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        } catch (NullPointerException e6) {
            e = e6;
            zzbuk zzbukVarZza3 = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza3;
            zzbukVarZza3.zzh(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        }
    }
}
