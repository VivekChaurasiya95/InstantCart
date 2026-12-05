package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbkz extends zzayk implements zzblb {
    public zzbkz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzblb
    public final zzbky zze(com.google.android.gms.dynamic.a aVar, zzbpl zzbplVar, int i2, zzbkv zzbkvVar) throws RemoteException {
        zzbky zzbkwVar;
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbplVar);
        parcelZza.writeInt(251815200);
        zzaym.zzf(parcelZza, zzbkvVar);
        Parcel parcelZzda = zzda(1, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbkwVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
            zzbkwVar = iInterfaceQueryLocalInterface instanceof zzbky ? (zzbky) iInterfaceQueryLocalInterface : new zzbkw(strongBinder);
        }
        parcelZzda.recycle();
        return zzbkwVar;
    }
}
