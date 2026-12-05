package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.b;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbpa extends zzcgw {
    private final com.google.android.gms.measurement.api.a zza;

    public zzbpa(com.google.android.gms.measurement.api.a aVar) {
        this.zza = aVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final int zzb(String str) throws RemoteException {
        return this.zza.f21313a.zza(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final long zzc() throws RemoteException {
        return this.zza.f21313a.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final Bundle zzd(Bundle bundle) throws RemoteException {
        return this.zza.f21313a.zza(bundle, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final String zze() throws RemoteException {
        return this.zza.f21313a.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final String zzf() throws RemoteException {
        return this.zza.f21313a.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final String zzg() throws RemoteException {
        return this.zza.f21313a.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final String zzh() throws RemoteException {
        return this.zza.f21313a.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final String zzi() throws RemoteException {
        return this.zza.f21313a.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final List zzj(String str, String str2) throws RemoteException {
        return this.zza.f21313a.zza(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final Map zzk(String str, String str2, boolean z) throws RemoteException {
        return this.zza.f21313a.zza(str, str2, z);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzl(String str) throws RemoteException {
        this.zza.f21313a.zzb(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzm(String str, String str2, Bundle bundle) throws RemoteException {
        this.zza.f21313a.zza(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzn(String str) throws RemoteException {
        this.zza.f21313a.zzc(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzo(String str, String str2, Bundle bundle) throws RemoteException {
        this.zza.f21313a.zzb(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzp(Bundle bundle) throws RemoteException {
        this.zza.f21313a.zza(bundle, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzq(Bundle bundle) throws RemoteException {
        this.zza.f21313a.zza(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzr(Bundle bundle) throws RemoteException {
        this.zza.f21313a.zzb(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzs(com.google.android.gms.dynamic.a aVar, String str, String str2) throws RemoteException {
        this.zza.f21313a.zza(aVar != null ? (Activity) b.k(aVar) : null, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcgx
    public final void zzt(String str, String str2, com.google.android.gms.dynamic.a aVar) throws RemoteException {
        this.zza.f21313a.zza(str, str2, aVar != null ? b.k(aVar) : null, true);
    }
}
