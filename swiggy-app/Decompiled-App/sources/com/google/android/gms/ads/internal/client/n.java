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
public final class n extends t {
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbph f20112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f20113d;

    public n(r rVar, Context context, zzbph zzbphVar) {
        this.b = context;
        this.f20112c = zzbphVar;
        this.f20113d = rVar;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final /* bridge */ /* synthetic */ Object a() {
        r.d(this.b, "ads_preloader");
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object b(s0 s0Var) throws RemoteException {
        n0 n0Var;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(this.b);
        Parcel parcelZza = s0Var.zza();
        zzaym.zzf(parcelZza, bVar);
        zzbph zzbphVar = this.f20112c;
        zzaym.zzf(parcelZza, zzbphVar);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = s0Var.zzda(18, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            n0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
            n0Var = iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new n0(strongBinder);
        }
        parcelZzda.recycle();
        Parcel parcelZza2 = n0Var.zza();
        zzaym.zzf(parcelZza2, zzbphVar);
        n0Var.zzdb(8, parcelZza2);
        return n0Var;
    }

    @Override // com.google.android.gms.ads.internal.client.t
    public final Object c() {
        n0 n0Var;
        n0 n0Var2;
        Context context = this.b;
        com.google.android.gms.dynamic.b bVar = new com.google.android.gms.dynamic.b(context);
        zzbcv.zza(context);
        boolean zBooleanValue = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzkW)).booleanValue();
        r rVar = this.f20113d;
        zzbph zzbphVar = this.f20112c;
        if (!zBooleanValue) {
            f2 f2Var = (f2) rVar.f20128h;
            try {
                com.google.android.gms.dynamic.b bVar2 = new com.google.android.gms.dynamic.b(context);
                o0 o0Var = (o0) f2Var.getRemoteCreatorInstance(context);
                Parcel parcelZza = o0Var.zza();
                zzaym.zzf(parcelZza, bVar2);
                zzaym.zzf(parcelZza, zzbphVar);
                parcelZza.writeInt(251815200);
                Parcel parcelZzda = o0Var.zzda(1, parcelZza);
                IBinder strongBinder = parcelZzda.readStrongBinder();
                parcelZzda.recycle();
                if (strongBinder == null) {
                    n0Var2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                    n0Var2 = iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new n0(strongBinder);
                }
                Parcel parcelZza2 = n0Var2.zza();
                zzaym.zzf(parcelZza2, zzbphVar);
                n0Var2.zzdb(8, parcelZza2);
                return n0Var2;
            } catch (RemoteException e2) {
                e = e2;
                com.google.android.gms.ads.internal.util.client.e.f("Could not get remote AdPreloaderCreator.", e);
                return null;
            } catch (RemoteCreator$RemoteCreatorException e3) {
                e = e3;
                com.google.android.gms.ads.internal.util.client.e.f("Could not get remote AdPreloaderCreator.", e);
                return null;
            }
        }
        try {
            o0 o0Var2 = (o0) in.swiggy.android.feature.fingerprint.e.y0(context, "com.google.android.gms.ads.ChimeraAdPreloaderCreatorImpl", new m(0));
            Parcel parcelZza3 = o0Var2.zza();
            zzaym.zzf(parcelZza3, bVar);
            zzaym.zzf(parcelZza3, zzbphVar);
            parcelZza3.writeInt(251815200);
            Parcel parcelZzda2 = o0Var2.zzda(1, parcelZza3);
            IBinder strongBinder2 = parcelZzda2.readStrongBinder();
            parcelZzda2.recycle();
            if (strongBinder2 == null) {
                n0Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
                n0Var = iInterfaceQueryLocalInterface2 instanceof n0 ? (n0) iInterfaceQueryLocalInterface2 : new n0(strongBinder2);
            }
            Parcel parcelZza4 = n0Var.zza();
            zzaym.zzf(parcelZza4, zzbphVar);
            n0Var.zzdb(8, parcelZza4);
            return n0Var;
        } catch (RemoteException e4) {
            e = e4;
            zzbuk zzbukVarZza = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza;
            zzbukVarZza.zzh(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (com.google.android.gms.ads.internal.util.client.zzr e5) {
            e = e5;
            zzbuk zzbukVarZza2 = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza2;
            zzbukVarZza2.zzh(e, "ClientApiBroker.getAdPreloader");
            return null;
        } catch (NullPointerException e6) {
            e = e6;
            zzbuk zzbukVarZza3 = zzbui.zza(context);
            rVar.f20127g = zzbukVarZza3;
            zzbukVarZza3.zzh(e, "ClientApiBroker.getAdPreloader");
            return null;
        }
    }
}
