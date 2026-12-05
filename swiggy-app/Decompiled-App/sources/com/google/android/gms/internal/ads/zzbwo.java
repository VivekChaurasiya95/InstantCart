package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.l1;
import com.google.android.gms.ads.internal.client.n1;
import com.google.android.gms.ads.internal.client.r1;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbwo extends zzayk implements zzbwq {
    public zzbwo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final Bundle zzb() throws RemoteException {
        Parcel parcelZzda = zzda(9, zza());
        Bundle bundle = (Bundle) zzaym.zza(parcelZzda, Bundle.CREATOR);
        parcelZzda.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final s1 zzc() throws RemoteException {
        Parcel parcelZzda = zzda(12, zza());
        s1 s1VarD = r1.d(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return s1VarD;
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final zzbwn zzd() throws RemoteException {
        zzbwn zzbwlVar;
        Parcel parcelZzda = zzda(11, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbwlVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
            zzbwlVar = iInterfaceQueryLocalInterface instanceof zzbwn ? (zzbwn) iInterfaceQueryLocalInterface : new zzbwl(strongBinder);
        }
        parcelZzda.recycle();
        return zzbwlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final String zze() throws RemoteException {
        Parcel parcelZzda = zzda(16, zza());
        String string = parcelZzda.readString();
        parcelZzda.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final String zzf() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzg(zzm zzmVar, zzbwx zzbwxVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, zzbwxVar);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzh(zzm zzmVar, zzbwx zzbwxVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, zzbwxVar);
        zzdb(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzi(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzaym.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzdb(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzj(l1 l1Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, l1Var);
        zzdb(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzk(n1 n1Var) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, n1Var);
        zzdb(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzl(zzbwt zzbwtVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, zzbwtVar);
        zzdb(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzm(zzbxe zzbxeVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzbxeVar);
        zzdb(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzn(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzo(com.google.android.gms.dynamic.a aVar, boolean z) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final boolean zzp() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbwq
    public final void zzq(zzbwy zzbwyVar) throws RemoteException {
        throw null;
    }
}
