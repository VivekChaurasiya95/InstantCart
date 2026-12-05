package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzge extends zzfg {
    private final Object zza;
    private final zzgm zzb;

    public zzge(Object obj, zzgm zzgmVar) {
        if (obj == null) {
            c.s("Null getService");
            throw null;
        }
        this.zza = obj;
        this.zzb = zzgmVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfg) {
            zzfg zzfgVar = (zzfg) obj;
            if (this.zza.equals(zzfgVar.zzb()) && this.zzb.equals(zzfgVar.zza())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        return l.q("InferenceServiceContext{getService=", this.zza.toString(), ", disconnectSignal=", this.zzb.toString(), "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfg
    public final zzgm zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzfg
    public final Object zzb() {
        return this.zza;
    }
}
