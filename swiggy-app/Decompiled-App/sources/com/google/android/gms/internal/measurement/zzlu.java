package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzlu implements zzlv {
    private static <E> zzll<E> zzc(Object obj, long j2) {
        return (zzll) zzny.zze(obj, j2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlv
    public final <E> void zza(Object obj, Object obj2, long j2) {
        zzll zzllVarZzc = zzc(obj, j2);
        zzll zzllVarZzc2 = zzc(obj2, j2);
        int size = zzllVarZzc.size();
        int size2 = zzllVarZzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzllVarZzc.zzc()) {
                zzllVarZzc = zzllVarZzc.zza(size2 + size);
            }
            zzllVarZzc.addAll(zzllVarZzc2);
        }
        if (size > 0) {
            zzllVarZzc2 = zzllVarZzc;
        }
        zzny.zza(obj, j2, zzllVarZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlv
    public final void zzb(Object obj, long j2) {
        zzc(obj, j2).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzlv
    public final <L> List<L> zza(Object obj, long j2) {
        zzll zzllVarZzc = zzc(obj, j2);
        if (zzllVarZzc.zzc()) {
            return zzllVarZzc;
        }
        int size = zzllVarZzc.size();
        zzll zzllVarZza = zzllVarZzc.zza(size == 0 ? 10 : size << 1);
        zzny.zza(obj, j2, zzllVarZza);
        return zzllVarZza;
    }
}
