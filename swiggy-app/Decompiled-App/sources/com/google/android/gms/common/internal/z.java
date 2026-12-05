package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends zza implements b0 {
    public final boolean d(zzt zztVar, com.google.android.gms.dynamic.b bVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzc(parcelZza, zztVar);
        zzc.zze(parcelZza, bVar);
        Parcel parcelZzB = zzB(5, parcelZza);
        boolean zZza = zzc.zza(parcelZzB);
        parcelZzB.recycle();
        return zZza;
    }

    public final zzr k(zzp zzpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzc(parcelZza, zzpVar);
        Parcel parcelZzB = zzB(6, parcelZza);
        zzr zzrVar = (zzr) zzc.zzb(parcelZzB, zzr.CREATOR);
        parcelZzB.recycle();
        return zzrVar;
    }

    public final boolean q() throws RemoteException {
        Parcel parcelZzB = zzB(7, zza());
        boolean zZza = zzc.zza(parcelZzB);
        parcelZzB.recycle();
        return zZza;
    }

    public final zzr r(zzp zzpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzc.zzc(parcelZza, zzpVar);
        Parcel parcelZzB = zzB(8, parcelZza);
        zzr zzrVar = (zzr) zzc.zzb(parcelZzB, zzr.CREATOR);
        parcelZzB.recycle();
        return zzrVar;
    }
}
