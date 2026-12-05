package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.concurrent.futures.j;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzfc extends zzbn {
    final /* synthetic */ j zza;

    public zzfc(zzfh zzfhVar, j jVar) {
        this.zza = jVar;
        Objects.requireNonNull(zzfhVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbo
    public final void zzb(int i2) {
        this.zza.d(zzcx.zzg(i2, "Tokenization failed.", null));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbo
    public final void zzc(zzr zzrVar) {
        zzb(zzrVar == null ? 0 : zzrVar.zza());
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbo
    public final void zzd(zzcl zzclVar) {
        this.zza.b(zzdk.zzb(zzclVar));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbo
    public final void zze(int i2) {
        this.zza.d(zzcx.zzg(14, "GetTokenInfo should not invoke onTokenizationSuccess method.", null));
    }
}
