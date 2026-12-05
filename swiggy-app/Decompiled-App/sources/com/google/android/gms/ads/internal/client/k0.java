package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayk;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbpl;

/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends zzayk {
    public k0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator");
    }

    public final IBinder d(com.google.android.gms.dynamic.b bVar, zzr zzrVar, String str, zzbpl zzbplVar, int i2) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, bVar);
        zzaym.zzd(parcelZza, zzrVar);
        parcelZza.writeString(str);
        zzaym.zzf(parcelZza, zzbplVar);
        parcelZza.writeInt(251815200);
        parcelZza.writeInt(i2);
        Parcel parcelZzda = zzda(2, parcelZza);
        IBinder strongBinder = parcelZzda.readStrongBinder();
        parcelZzda.recycle();
        return strongBinder;
    }
}
