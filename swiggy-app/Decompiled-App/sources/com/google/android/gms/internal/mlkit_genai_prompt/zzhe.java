package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzhe extends zzhs {
    private final zzki zza;
    private final zzbs zzb;
    private final zzgt zzc;

    public zzhe(zzki zzkiVar, zzbs zzbsVar, zzgt zzgtVar) {
        if (zzkiVar == null) {
            c.s("Null results");
            throw null;
        }
        this.zza = zzkiVar;
        this.zzb = zzbsVar;
        this.zzc = zzgtVar;
    }

    public final boolean equals(Object obj) {
        zzbs zzbsVar;
        zzgt zzgtVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhs) {
            zzhs zzhsVar = (zzhs) obj;
            if (this.zza.equals(zzhsVar.zzc()) && ((zzbsVar = this.zzb) != null ? zzbsVar == zzhsVar.zza() : zzhsVar.zza() == null) && ((zzgtVar = this.zzc) != null ? zzgtVar.equals(zzhsVar.zzb()) : zzhsVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        zzbs zzbsVar = this.zzb;
        int iHashCode2 = ((iHashCode * 1000003) ^ (zzbsVar == null ? 0 : zzbsVar.hashCode())) * 1000003;
        zzgt zzgtVar = this.zzc;
        return iHashCode2 ^ (zzgtVar != null ? zzgtVar.hashCode() : 0);
    }

    public final String toString() {
        zzgt zzgtVar = this.zzc;
        zzbs zzbsVar = this.zzb;
        String string = this.zza.toString();
        String strValueOf = String.valueOf(zzbsVar);
        return l.v(w.w("LlmResult{results=", string, ", inferenceEventTraceResult=", strValueOf, ", legionResultMetadata="), String.valueOf(zzgtVar), "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhs
    public final zzbs zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhs
    public final zzgt zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhs
    public final zzki zzc() {
        return this.zza;
    }
}
