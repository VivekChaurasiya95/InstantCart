package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzdd extends zzcq {
    private final zzak zza;
    private final zzgm zzb;

    public zzdd(zzak zzakVar, zzgm zzgmVar) {
        if (zzakVar == null) {
            c.s("Null service");
            throw null;
        }
        this.zza = zzakVar;
        if (zzgmVar != null) {
            this.zzb = zzgmVar;
        } else {
            c.s("Null disconnectSignal");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcq) {
            zzcq zzcqVar = (zzcq) obj;
            if (this.zza.equals(zzcqVar.zza()) && this.zzb.equals(zzcqVar.zzc())) {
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
        return l.q("ServiceContext{service=", this.zza.toString(), ", disconnectSignal=", this.zzb.toString(), "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcq
    public final zzak zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcq
    public final zzgm zzc() {
        return this.zzb;
    }
}
