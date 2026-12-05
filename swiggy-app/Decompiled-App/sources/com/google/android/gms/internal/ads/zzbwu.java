package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbwu extends zzayk implements IInterface {
    public zzbwu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
    }

    public final IBinder zze(com.google.android.gms.dynamic.a aVar, String str, zzbpl zzbplVar, int i2) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        parcelZza.writeString(str);
        zzaym.zzf(parcelZza, zzbplVar);
        parcelZza.writeInt(251815200);
        Parcel parcelZzda = zzda(1, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        parcelZzda.recycle();
        return strongBinder;
    }
}
