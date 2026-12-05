package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzde extends zzcz {
    private final String zza;
    private final String zzb;
    private final int zzc;
    private final int zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final String zzh;

    public zzde(String str, String str2, int i2, int i3, int i4, int i5, int i6, String str3) {
        if (str == null) {
            c.s("Null name");
            throw null;
        }
        this.zza = str;
        if (str2 == null) {
            c.s("Null modelName");
            throw null;
        }
        this.zzb = str2;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i6;
        this.zzh = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcz) {
            zzcz zzczVar = (zzcz) obj;
            if (this.zza.equals(zzczVar.zzj()) && this.zzb.equals(zzczVar.zzi()) && this.zzc == zzczVar.zzc() && this.zzd == zzczVar.zzd() && this.zze == zzczVar.zzb() && this.zzf == zzczVar.zze() && this.zzg == zzczVar.zza() && this.zzh.equals(zzczVar.zzh())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        String str = this.zzh;
        return ((this.zzg ^ (((((((((iHashCode * 1000003) ^ this.zzc) * 1000003) ^ this.zzd) * 1000003) ^ this.zze) * 1000003) ^ this.zzf) * 1000003)) * 1000003) ^ str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiFeature{name=");
        sb.append(this.zza);
        sb.append(", modelName=");
        sb.append(this.zzb);
        sb.append(", type=");
        sb.append(this.zzc);
        sb.append(", variant=");
        sb.append(this.zzd);
        sb.append(", id=");
        sb.append(this.zze);
        sb.append(", version=");
        sb.append(this.zzf);
        sb.append(", customerId=");
        sb.append(this.zzg);
        sb.append(", description=");
        return l.v(sb, this.zzh, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    public final int zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    public final int zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    @NonNull
    public final String zzh() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    public final String zzi() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcz
    public final String zzj() {
        return this.zza;
    }
}
