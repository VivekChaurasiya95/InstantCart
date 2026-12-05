package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.concurrent.futures.j;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzfd extends zzbl {
    final /* synthetic */ j zza;

    public zzfd(zzfh zzfhVar, j jVar) {
        this.zza = jVar;
        Objects.requireNonNull(zzfhVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbm
    public final void zzb(int i2) {
        this.zza.d(zzcx.zzf(i2, "Preparation failed.", null));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbm
    public final void zzc(zzr zzrVar) {
        zzb(zzrVar == null ? 0 : zzrVar.zza());
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbm
    public final void zzd() {
        this.zza.b(null);
    }
}
