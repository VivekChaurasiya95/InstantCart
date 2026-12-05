package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzds extends zzeb {
    private final zzki zza;
    private final zzbs zzb;
    private final int zzc;

    public zzds(zzki zzkiVar, zzbs zzbsVar, int i2) {
        if (zzkiVar == null) {
            c.s("Null results");
            throw null;
        }
        this.zza = zzkiVar;
        this.zzb = zzbsVar;
        this.zzc = i2;
    }

    public final boolean equals(Object obj) {
        zzbs zzbsVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzeb) {
            zzeb zzebVar = (zzeb) obj;
            if (this.zza.equals(zzebVar.zzc()) && ((zzbsVar = this.zzb) != null ? zzbsVar == zzebVar.zzb() : zzebVar.zzb() == null) && this.zzc == zzebVar.zza()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        zzbs zzbsVar = this.zzb;
        return this.zzc ^ (((iHashCode * 1000003) ^ (zzbsVar == null ? 0 : zzbsVar.hashCode())) * 1000003);
    }

    public final String toString() {
        return l.r(w.w("CortanaResult{results=", this.zza.toString(), ", inferenceEventTraceResult=", String.valueOf(this.zzb), ", tokenOffset="), this.zzc, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzeb
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzeb
    public final zzbs zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzeb
    public final zzki zzc() {
        return this.zza;
    }
}
