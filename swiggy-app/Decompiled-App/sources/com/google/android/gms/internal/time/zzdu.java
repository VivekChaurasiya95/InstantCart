package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class zzdu {
    private static final zzdk zza = new zzdt();
    private final AtomicBoolean zzb = new AtomicBoolean();
    private final AtomicInteger zzc = new AtomicInteger();

    private zzdu() {
    }

    public static int zza(zzdw zzdwVar, zzdi zzdiVar, zzet zzetVar) {
        zzdu zzduVar = (zzdu) zza.zzb(zzdiVar, zzetVar);
        int iIncrementAndGet = zzduVar.zzc.incrementAndGet();
        if (zzdwVar == zzdw.zzc || !zzduVar.zzb.compareAndSet(false, true)) {
            return -1;
        }
        try {
            zzdwVar.zzb();
            zzduVar.zzb.set(false);
            zzduVar.zzc.addAndGet(-iIncrementAndGet);
            return iIncrementAndGet - 1;
        } catch (Throwable th) {
            zzduVar.zzb.set(false);
            throw th;
        }
    }

    public /* synthetic */ zzdu(zzdv zzdvVar) {
    }
}
