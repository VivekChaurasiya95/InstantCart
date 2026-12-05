package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzha extends zzho {
    private final String zza;
    private final float zzb;
    private final int zzc;
    private final zzhi zzd;

    public zzha(String str, float f2, int i2, zzhi zzhiVar) {
        if (str == null) {
            c.s("Null text");
            throw null;
        }
        this.zza = str;
        this.zzb = f2;
        this.zzc = i2;
        this.zzd = zzhiVar;
    }

    public final boolean equals(Object obj) {
        zzhi zzhiVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzho) {
            zzho zzhoVar = (zzho) obj;
            if (this.zza.equals(zzhoVar.zzd()) && Float.floatToIntBits(this.zzb) == Float.floatToIntBits(zzhoVar.zza()) && this.zzc == zzhoVar.zzb() && ((zzhiVar = this.zzd) != null ? zzhiVar.equals(zzhoVar.zzc()) : zzhoVar.zzc() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.zzb);
        zzhi zzhiVar = this.zzd;
        return ((this.zzc ^ (iHashCode * 1000003)) * 1000003) ^ (zzhiVar == null ? 0 : zzhiVar.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        StringBuilder sb = new StringBuilder("LlmReply{text=");
        sb.append(this.zza);
        sb.append(", score=");
        sb.append(this.zzb);
        sb.append(", stopReason=");
        return com.google.android.gms.internal.ads.a.h(sb, this.zzc, ", citationMetadata=", strValueOf, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzho
    public final float zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzho
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzho
    public final zzhi zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzho
    public final String zzd() {
        return this.zza;
    }
}
