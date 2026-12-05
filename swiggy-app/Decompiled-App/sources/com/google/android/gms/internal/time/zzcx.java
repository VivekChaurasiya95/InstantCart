package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
final class zzcx extends zzdw {
    private static final zzdk zza = new zzcv();
    private final AtomicLong zzb = new AtomicLong(-1);

    public static zzdw zza(zzet zzetVar, zzdi zzdiVar, long j2) {
        if (((zzcw) zzetVar.zzc(zzdd.zzd)) == null) {
            return null;
        }
        zzcx zzcxVar = (zzcx) zza.zzb(zzdiVar, zzetVar);
        zzhf.zzc(j2 >= 0, "timestamp cannot be negative");
        long j3 = zzcxVar.zzb.get();
        if (j3 >= 0) {
            throw null;
        }
        zzcxVar.zzb.compareAndSet(j3, -j2);
        return zzcxVar;
    }

    @Override // com.google.android.gms.internal.time.zzdw
    public final void zzb() {
        this.zzb.set(Math.max(-this.zzb.get(), 0L));
    }
}
