package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.concurrent.futures.j;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzff implements zzgo {
    private final j zza;

    public zzff(zzfh zzfhVar, j jVar) {
        Objects.requireNonNull(zzfhVar);
        this.zza = jVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzgo
    public final void zza(int i2) {
        this.zza.d(zzcx.zze(i2, "Inference failed.", null));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzgo
    public final void zzb(Object obj) {
        this.zza.b(obj);
    }
}
