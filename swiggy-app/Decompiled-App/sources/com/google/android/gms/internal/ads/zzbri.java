package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.u1;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbri extends zzayk implements zzbrk {
    public zzbri(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final v1 zze() throws RemoteException {
        Parcel parcelZzda = zzda(5, zza());
        v1 v1VarZzb = u1.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return v1VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final zzbrz zzf() throws RemoteException {
        Parcel parcelZzda = zzda(2, zza());
        zzbrz zzbrzVar = (zzbrz) zzaym.zza(parcelZzda, zzbrz.CREATOR);
        parcelZzda.recycle();
        return zzbrzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final zzbrz zzg() throws RemoteException {
        Parcel parcelZzda = zzda(3, zza());
        zzbrz zzbrzVar = (zzbrz) zzaym.zza(parcelZzda, zzbrz.CREATOR);
        parcelZzda.recycle();
        return zzbrzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzh(com.google.android.gms.dynamic.a aVar, String str, Bundle bundle, Bundle bundle2, zzr zzrVar, zzbrn zzbrnVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        parcelZza.writeString(str);
        zzaym.zzd(parcelZza, bundle);
        zzaym.zzd(parcelZza, bundle2);
        zzaym.zzd(parcelZza, zzrVar);
        zzaym.zzf(parcelZza, zzbrnVar);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzi(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqv zzbqvVar, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbqvVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzj(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqy zzbqyVar, zzbpr zzbprVar, zzr zzrVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbqyVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzaym.zzd(parcelZza, zzrVar);
        zzdb(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzk(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbqy zzbqyVar, zzbpr zzbprVar, zzr zzrVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbqyVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzaym.zzd(parcelZza, zzrVar);
        zzdb(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzl(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrb zzbrbVar, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbrbVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzm(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbre zzbreVar, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbreVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(18, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzn(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbre zzbreVar, zzbpr zzbprVar, zzbfv zzbfvVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbreVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzaym.zzd(parcelZza, zzbfvVar);
        zzdb(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzo(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrh zzbrhVar, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbrhVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzp(String str, String str2, zzm zzmVar, com.google.android.gms.dynamic.a aVar, zzbrh zzbrhVar, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzd(parcelZza, zzmVar);
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbrhVar);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(16, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzq(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzdb(19, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final boolean zzr(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        Parcel parcelZzda = zzda(24, parcelZza);
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final boolean zzs(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        Parcel parcelZzda = zzda(15, parcelZza);
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final boolean zzt(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        Parcel parcelZzda = zzda(17, parcelZza);
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }
}
