package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbmn extends zzayk implements zzbmp {
    public zzbmn(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbmp
    public final void zze(int i2) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i2);
        zzdb(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbmp
    public final void zzf(zze zzeVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzeVar);
        zzdb(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbmp
    public final void zzg(zzbmj zzbmjVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzbmjVar);
        zzdb(1, parcelZza);
    }
}
