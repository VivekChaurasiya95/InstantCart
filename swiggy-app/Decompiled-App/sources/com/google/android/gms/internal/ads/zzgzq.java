package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzgzq {
    public static final List zza(Object obj, long j2) {
        zzgze zzgzeVar = (zzgze) zzhbp.zzh(obj, j2);
        if (zzgzeVar.zzc()) {
            return zzgzeVar;
        }
        int size = zzgzeVar.size();
        zzgze zzgzeVarZzf = zzgzeVar.zzf(size == 0 ? 10 : size + size);
        zzhbp.zzv(obj, j2, zzgzeVarZzf);
        return zzgzeVarZzf;
    }
}
