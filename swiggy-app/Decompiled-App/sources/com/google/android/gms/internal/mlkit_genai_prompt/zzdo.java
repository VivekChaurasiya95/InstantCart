package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzdo extends zzdw {
    private final String zza;
    private final float zzb;
    private final int zzc;

    public zzdo(String str, float f2, int i2) {
        if (str == null) {
            c.s("Null text");
            throw null;
        }
        this.zza = str;
        this.zzb = f2;
        this.zzc = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzdw) {
            zzdw zzdwVar = (zzdw) obj;
            if (this.zza.equals(zzdwVar.zzc()) && Float.floatToIntBits(this.zzb) == Float.floatToIntBits(zzdwVar.zza()) && this.zzc == zzdwVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzc ^ ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.zzb)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CortanaReply{text=");
        sb.append(this.zza);
        sb.append(", score=");
        sb.append(this.zzb);
        sb.append(", stopReason=");
        return l.r(sb, this.zzc, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdw
    public final float zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdw
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdw
    public final String zzc() {
        return this.zza;
    }
}
