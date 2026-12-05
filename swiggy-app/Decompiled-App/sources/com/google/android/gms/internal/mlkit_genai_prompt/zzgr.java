package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzgr extends zzgt {
    private final String zza;

    public /* synthetic */ zzgr(String str, zzgq zzgqVar) {
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgt) {
            return this.zza.equals(((zzgt) obj).zza());
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return l.v(new StringBuilder("LegionResultMetadata{modelVersion="), this.zza, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzgt
    public final String zza() {
        return this.zza;
    }
}
