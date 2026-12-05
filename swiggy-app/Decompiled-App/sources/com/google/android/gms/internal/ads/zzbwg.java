package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbwg extends zzayk implements zzbwi {
    public zzbwg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zze(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzf(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzg(com.google.android.gms.dynamic.a aVar, int i2) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        parcelZza.writeInt(i2);
        zzdb(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzh(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzi(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzj(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzk(com.google.android.gms.dynamic.a aVar, int i2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzl(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzm(com.google.android.gms.dynamic.a aVar, zzbwj zzbwjVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzbwjVar);
        zzdb(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzn(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzo(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(11, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwi
    public final void zzp(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(5, parcelZza);
    }
}
