package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzdt extends zzef {
    private zzcr zza;
    private zzdj zzb;
    private zzcz zzc;

    public final zzef zza(zzcr zzcrVar) {
        this.zza = zzcrVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzef
    public final zzef zzb(zzdj zzdjVar) {
        this.zzb = zzdjVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzef
    public final zzef zzc(zzcz zzczVar) {
        if (zzczVar != null) {
            this.zzc = zzczVar;
            return this;
        }
        c.s("Null feature");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzef
    public final zzeg zzd() {
        zzdj zzdjVar;
        zzcz zzczVar;
        zzcr zzcrVar = this.zza;
        zzdu zzduVar = null;
        if (zzcrVar != null && (zzdjVar = this.zzb) != null && (zzczVar = this.zzc) != null) {
            return new zzdv(zzcrVar, zzdjVar, zzczVar, zzduVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" aiCoreClient");
        }
        if (this.zzb == null) {
            sb.append(" downloadCallback");
        }
        if (this.zzc == null) {
            sb.append(" feature");
        }
        e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
