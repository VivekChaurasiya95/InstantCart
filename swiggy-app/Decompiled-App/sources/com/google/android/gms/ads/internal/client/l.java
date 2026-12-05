package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbph;
import com.google.android.gms.internal.ads.zzbui;
import com.google.android.gms.internal.ads.zzbuk;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zzbph f20109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f20110e;

    public l(r rVar, Context context, String str, zzbph zzbphVar) {
        this.b = context;
        this.f20108c = str;
        this.f20109d = zzbphVar;
        this.f20110e = rVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object a() {
        r.d(this.b, "native_ad");
        return new h2();
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        g0 f0Var;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        parcelZza.writeString(this.f20108c);
        zzaym.zzf(parcelZza, this.f20109d);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(3, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            f0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            f0Var = iInterfaceQueryLocalInterface instanceof g0 ? (g0) iInterfaceQueryLocalInterface : new f0(strongBinder);
        }
        parcelZzda.recycle();
        return f0Var;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        Context context = this.b;
        zzbcv.zza(context);
        boolean zBooleanValue = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzkW)).booleanValue();
        r rVar = this.f20110e;
        zzbph zzbphVar = this.f20109d;
        String str = this.f20108c;
        if (!zBooleanValue) {
            f2 f2Var = (f2) rVar.f20123c;
            try {
                com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(context);
                h0 h0Var = (h0) f2Var.getRemoteCreatorInstance(context);
                Parcel parcelZza = h0Var.zza();
                zzaym.zzf(parcelZza, bVar);
                parcelZza.writeString(str);
                zzaym.zzf(parcelZza, zzbphVar);
                parcelZza.writeInt(251815200);
                Parcel parcelZzda = h0Var.zzda(1, parcelZza);
                IBinder strongBinder = parcelZzda.readStrongBinder();
                parcelZzda.recycle();
                if (strongBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
                return iInterfaceQueryLocalInterface instanceof g0 ? (g0) iInterfaceQueryLocalInterface : new f0(strongBinder);
            } catch (RemoteException e2) {
                e = e2;
                com.google.android.gms.ads.internal.util.client.e.f("Could not create remote builder for AdLoader.", e);
                return null;
            } catch (RemoteCreator$RemoteCreatorException e3) {
                e = e3;
                com.google.android.gms.ads.internal.util.client.e.f("Could not create remote builder for AdLoader.", e);
                return null;
            }
        }
        try {
            com.google.android.gms.dynamic.b bVar2 = new com.google.android.gms.dynamic.b(context);
            h0 h0Var2 = (h0) in.swiggy.android.feature.fingerprint.e.y0(context, "com.google.android.gms.ads.ChimeraAdLoaderBuilderCreatorImpl", new k(0));
            Parcel parcelZza2 = h0Var2.zza();
            zzaym.zzf(parcelZza2, bVar2);
            parcelZza2.writeString(str);
            zzaym.zzf(parcelZza2, zzbphVar);
            parcelZza2.writeInt(251815200);
            Parcel parcelZzda2 = h0Var2.zzda(1, parcelZza2);
            IBinder strongBinder2 = parcelZzda2.readStrongBinder();
            parcelZzda2.recycle();
            if (strongBinder2 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            return iInterfaceQueryLocalInterface2 instanceof g0 ? (g0) iInterfaceQueryLocalInterface2 : new f0(strongBinder2);
        } catch (RemoteException e4) {
            e = e4;
            zzbuk zzbukVarZza = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza;
            zzbukVarZza.zzh(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e5) {
            e = e5;
            zzbuk zzbukVarZza2 = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza2;
            zzbukVarZza2.zzh(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        } catch (NullPointerException e6) {
            e = e6;
            zzbuk zzbukVarZza3 = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza3;
            zzbukVarZza3.zzh(e, "ClientApiBroker.createAdLoaderBuilder");
            return null;
        }
    }
}
