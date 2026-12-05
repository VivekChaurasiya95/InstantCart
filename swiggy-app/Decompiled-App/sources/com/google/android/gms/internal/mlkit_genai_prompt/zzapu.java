package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
final class zzapu {
    private static final zzapu zza = new zzapu();
    private final ConcurrentHashMap zzc = new ConcurrentHashMap();
    private final zzapf zzb = new zzapf();

    private zzapu() {
    }

    public static zzapu zza() {
        return zza;
    }

    private <T> zzapx<T> zzc(Class<T> cls) {
        ConcurrentHashMap concurrentHashMap = this.zzc;
        zzapx<T> zzapxVarZza = this.zzb.zza(cls);
        zzapx<T> zzapxVar = (zzapx) concurrentHashMap.putIfAbsent(cls, zzapxVarZza);
        return zzapxVar != null ? zzapxVar : zzapxVarZza;
    }

    public final zzapx zzb(Class cls) {
        Object obj = this.zzc.get(cls);
        return obj == null ? zzc(cls) : (zzapx) obj;
    }
}
