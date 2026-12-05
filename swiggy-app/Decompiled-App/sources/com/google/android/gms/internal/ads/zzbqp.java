package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.dynamic.b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbqp extends zzbpq {
    private final com.google.android.gms.ads.mediation.a zza;
    private final zzbwi zzb;

    public zzbqp(com.google.android.gms.ads.mediation.a aVar, zzbwi zzbwiVar) {
        this.zza = aVar;
        this.zzb = zzbwiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zze() throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zze(new b(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzf() throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzf(new b(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzg(int i2) throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzg(new b(this.zza), i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzh(zze zzeVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzi(int i2, String str) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzj(int i2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzk(zze zzeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzl(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzm() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzn() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzo() throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzi(new b(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzp() throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzj(new b(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzq(String str, String str2) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzr(zzbha zzbhaVar, String str) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzs(zzbwj zzbwjVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzt(zzbwn zzbwnVar) throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzm(new b(this.zza), new zzbwj(zzbwnVar.zzf(), zzbwnVar.zze()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzu() throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzn(new b(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzv() throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzo(new b(this.zza));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzw() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzx() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzy() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzbpr
    public final void zzz() throws RemoteException {
        zzbwi zzbwiVar = this.zzb;
        if (zzbwiVar != null) {
            zzbwiVar.zzp(new b(this.zza));
        }
    }
}
