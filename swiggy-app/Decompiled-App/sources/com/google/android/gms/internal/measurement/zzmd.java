package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzmd<K, V> {
    public static <K, V> int zza(zzmc<K, V> zzmcVar, K k2, V v) {
        return zzkv.zza(zzmcVar.zza, 1, k2) + zzkv.zza(zzmcVar.zzc, 2, v);
    }

    public static <K, V> void zza(zzkl zzklVar, zzmc<K, V> zzmcVar, K k2, V v) throws IOException {
        zzkv.zza(zzklVar, zzmcVar.zza, 1, k2);
        zzkv.zza(zzklVar, zzmcVar.zzc, 2, v);
    }
}
