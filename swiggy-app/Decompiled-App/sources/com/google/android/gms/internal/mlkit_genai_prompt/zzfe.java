package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzfe implements zzmn {
    final /* synthetic */ zzfh zza;

    public zzfe(zzfh zzfhVar) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmn
    public final void zza(Throwable th) {
        zzfh zzfhVar = this.zza;
        synchronized (zzfhVar.zzh) {
            zzfhVar.zzk = null;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmn
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
    }
}
