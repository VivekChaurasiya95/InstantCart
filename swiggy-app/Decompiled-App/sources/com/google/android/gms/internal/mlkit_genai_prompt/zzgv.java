package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzgv extends zzhj {
    private final int zza;
    private final int zzb;
    private final String zzc;
    private final String zzd;

    public zzgv(int i2, int i3, String str, String str2) {
        this.zza = i2;
        this.zzb = i3;
        if (str == null) {
            c.s("Null uri");
            throw null;
        }
        this.zzc = str;
        this.zzd = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhj) {
            zzhj zzhjVar = (zzhj) obj;
            if (this.zza == zzhjVar.zzb() && this.zzb == zzhjVar.zza() && this.zzc.equals(zzhjVar.zzd()) && ((str = this.zzd) != null ? str.equals(zzhjVar.zzc()) : zzhjVar.zzc() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.zza ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc.hashCode();
        String str = this.zzd;
        return (str == null ? 0 : str.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CitationSource{startIndex=");
        sb.append(this.zza);
        sb.append(", endIndex=");
        sb.append(this.zzb);
        sb.append(", uri=");
        sb.append(this.zzc);
        sb.append(", license=");
        return l.v(sb, this.zzd, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhj
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhj
    public final int zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhj
    public final String zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhj
    public final String zzd() {
        return this.zzc;
    }
}
