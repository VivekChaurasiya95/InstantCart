package com.google.android.gms.internal.time;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzdk {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();

    public abstract Object zza();

    public final Object zzb(zzdi zzdiVar, zzet zzetVar) {
        Object obj = this.zza.get(zzdiVar);
        if (obj != null) {
            return obj;
        }
        Object objZza = zza();
        Object objPutIfAbsent = this.zza.putIfAbsent(zzdiVar, objZza);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iZza = zzetVar.zza();
        zzdj zzdjVar = null;
        for (int i2 = 0; i2 < iZza; i2++) {
            if (zzdd.zzf.equals(zzetVar.zzb(i2))) {
                Object objZzd = zzetVar.zzd(i2);
                if (objZzd instanceof zzdo) {
                    if (zzdjVar == null) {
                        zzdjVar = new zzdj(this, zzdiVar);
                    }
                    ((zzdo) objZzd).zza();
                }
            }
        }
        return objZza;
    }
}
