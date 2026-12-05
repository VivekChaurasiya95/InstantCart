package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbtf extends zzayk implements zzbth {
    public zzbtf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbth
    public final zzbte zze(com.google.android.gms.dynamic.a aVar, zzbpl zzbplVar, int i2) throws RemoteException {
        zzbte zzbtcVar;
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbplVar);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = zzda(1, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbtcVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            zzbtcVar = iInterfaceQueryLocalInterface instanceof zzbte ? (zzbte) iInterfaceQueryLocalInterface : new zzbtc(strongBinder);
        }
        parcelZzda.recycle();
        return zzbtcVar;
    }
}
