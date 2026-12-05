package com.google.android.gms.internal.gtm;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zzxt extends zzxd {
    final zzzg zza;
    final Object zzb;
    final zzzg zzc;
    final zzxs zzd;

    public zzxt(zzzg zzzgVar, Object obj, zzzg zzzgVar2, zzxs zzxsVar, Class cls) {
        if (zzzgVar == null) {
            c.t("Null containingTypeDefaultInstance");
            throw null;
        }
        if (zzxsVar.zzc == zzaba.zzk && zzzgVar2 == null) {
            c.t("Null messageDefaultInstance");
            throw null;
        }
        this.zza = zzzgVar;
        this.zzb = obj;
        this.zzc = zzzgVar2;
        this.zzd = zzxsVar;
    }

    public final Object zza(Object obj) {
        if (this.zzd.zzc.zza() != zzabb.ENUM) {
            return obj;
        }
        zzxs zzxsVar = this.zzd;
        return zzxsVar.zza.zza(((Integer) obj).intValue());
    }
}
