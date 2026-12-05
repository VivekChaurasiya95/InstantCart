package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.u1;
import com.google.android.gms.ads.internal.client.v1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbpm extends zzayk implements zzbpo {
    public zzbpm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzA(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(28, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzB(zzm zzmVar, String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzC(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(32, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzD(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzE() throws RemoteException {
        zzdb(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzF() throws RemoteException {
        zzdb(9, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzG(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        int i2 = zzaym.zza;
        parcelZza.writeInt(z ? 1 : 0);
        zzdb(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzH(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(39, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzI() throws RemoteException {
        zzdb(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzJ(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(37, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzK(com.google.android.gms.dynamic.a aVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzdb(30, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzL() throws RemoteException {
        zzdb(12, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final boolean zzM() throws RemoteException {
        Parcel parcelZzda = zzda(22, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final boolean zzN() throws RemoteException {
        Parcel parcelZzda = zzda(13, zza());
        boolean zZzg = zzaym.zzg(parcelZzda);
        parcelZzda.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbpw zzO() throws RemoteException {
        zzbpw zzbpwVar;
        Parcel parcelZzda = zzda(15, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbpwVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            zzbpwVar = iInterfaceQueryLocalInterface instanceof zzbpw ? (zzbpw) iInterfaceQueryLocalInterface : new zzbpw(strongBinder);
        }
        parcelZzda.recycle();
        return zzbpwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbpx zzP() throws RemoteException {
        zzbpx zzbpxVar;
        Parcel parcelZzda = zzda(16, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbpxVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            zzbpxVar = iInterfaceQueryLocalInterface instanceof zzbpx ? (zzbpx) iInterfaceQueryLocalInterface : new zzbpx(strongBinder);
        }
        parcelZzda.recycle();
        return zzbpxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final Bundle zze() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final Bundle zzf() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final Bundle zzg() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final v1 zzh() throws RemoteException {
        Parcel parcelZzda = zzda(26, zza());
        v1 v1VarZzb = u1.zzb(parcelZzda.readStrongBinder());
        parcelZzda.recycle();
        return v1VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbha zzi() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbpu zzj() throws RemoteException {
        zzbpu zzbpsVar;
        Parcel parcelZzda = zzda(36, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbpsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            zzbpsVar = iInterfaceQueryLocalInterface instanceof zzbpu ? (zzbpu) iInterfaceQueryLocalInterface : new zzbps(strongBinder);
        }
        parcelZzda.recycle();
        return zzbpsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbqa zzk() throws RemoteException {
        zzbqa zzbpyVar;
        Parcel parcelZzda = zzda(27, zza());
        IBinder strongBinder = parcelZzda.readStrongBinder();
        if (strongBinder == null) {
            zzbpyVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            zzbpyVar = iInterfaceQueryLocalInterface instanceof zzbqa ? (zzbqa) iInterfaceQueryLocalInterface : new zzbpy(strongBinder);
        }
        parcelZzda.recycle();
        return zzbpyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbrz zzl() throws RemoteException {
        Parcel parcelZzda = zzda(33, zza());
        zzbrz zzbrzVar = (zzbrz) zzaym.zza(parcelZzda, zzbrz.CREATOR);
        parcelZzda.recycle();
        return zzbrzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final zzbrz zzm() throws RemoteException {
        Parcel parcelZzda = zzda(34, zza());
        zzbrz zzbrzVar = (zzbrz) zzaym.zza(parcelZzda, zzbrz.CREATOR);
        parcelZzda.recycle();
        return zzbrzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final com.google.android.gms.dynamic.a zzn() throws RemoteException {
        return androidx.compose.ui.unit.a.d(zzda(2, zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzo() throws RemoteException {
        zzdb(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzp(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbwi zzbwiVar, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(null);
        zzaym.zzf(parcelZza, zzbwiVar);
        parcelZza.writeString(str2);
        zzdb(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzq(com.google.android.gms.dynamic.a aVar, zzbly zzblyVar, List list) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzblyVar);
        parcelZza.writeTypedList(list);
        zzdb(31, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzr(com.google.android.gms.dynamic.a aVar, zzbwi zzbwiVar, List list) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzf(parcelZza, zzbwiVar);
        parcelZza.writeStringList(list);
        zzdb(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzs(zzm zzmVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        zzdb(11, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzt(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(38, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzu(com.google.android.gms.dynamic.a aVar, zzr zzrVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzv(com.google.android.gms.dynamic.a aVar, zzr zzrVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzrVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzw(com.google.android.gms.dynamic.a aVar, zzr zzrVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzrVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(35, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzx(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, zzbpr zzbprVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzy(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzf(parcelZza, zzbprVar);
        zzdb(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpo
    public final void zzz(com.google.android.gms.dynamic.a aVar, zzm zzmVar, String str, String str2, zzbpr zzbprVar, zzbfv zzbfvVar, List list) throws RemoteException {
        Parcel parcelZza = zza();
        zzaym.zzf(parcelZza, aVar);
        zzaym.zzd(parcelZza, zzmVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzaym.zzf(parcelZza, zzbprVar);
        zzaym.zzd(parcelZza, zzbfvVar);
        parcelZza.writeStringList(list);
        zzdb(14, parcelZza);
    }
}
