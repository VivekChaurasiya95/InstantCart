package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
final class zzcu extends zzdw {
    private static final zzdk zza = new zzct();
    private final AtomicLong zzb = new AtomicLong(2147483647L);

    public static zzdw zza(zzet zzetVar, zzdi zzdiVar) {
        Integer num = (Integer) zzetVar.zzc(zzdd.zzb);
        if (num == null) {
            return null;
        }
        zzcu zzcuVar = (zzcu) zza.zzb(zzdiVar, zzetVar);
        return zzcuVar.zzb.incrementAndGet() >= ((long) num.intValue()) ? zzcuVar : zzdw.zzc;
    }

    @Override // com.google.android.gms.internal.time.zzdw
    public final void zzb() {
        this.zzb.set(0L);
    }
}
