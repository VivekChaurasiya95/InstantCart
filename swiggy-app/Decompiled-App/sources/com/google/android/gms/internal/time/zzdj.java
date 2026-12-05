package com.google.android.gms.internal.time;

/* JADX INFO: loaded from: classes4.dex */
final class zzdj implements Runnable {
    final /* synthetic */ zzdi zza;
    final /* synthetic */ zzdk zzb;

    public zzdj(zzdk zzdkVar, zzdi zzdiVar) {
        this.zza = zzdiVar;
        this.zzb = zzdkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.remove(this.zza);
    }
}
