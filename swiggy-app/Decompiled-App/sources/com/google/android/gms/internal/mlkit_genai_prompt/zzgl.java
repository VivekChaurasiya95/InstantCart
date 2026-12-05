package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.concurrent.futures.j;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgl implements zzmn {
    final /* synthetic */ j zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzgm zzc;

    public zzgl(zzgm zzgmVar, j jVar, Runnable runnable) {
        this.zza = jVar;
        this.zzb = runnable;
        Objects.requireNonNull(zzgmVar);
        this.zzc = zzgmVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmn
    public final void zza(Throwable th) {
        if (th instanceof zzcx) {
            this.zza.d(th);
        } else {
            boolean z = th instanceof CancellationException;
            j jVar = this.zza;
            if (z) {
                jVar.d(zzcx.zzb(7, "Operation was cancelled.", th));
            } else {
                jVar.d(zzcx.zzb(0, "AiCore request could not be completed.", th));
            }
        }
        zzgm.zzc(this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmn
    public final void zzb(Object obj) {
        this.zza.b(obj);
        zzgm.zzc(this.zzc, this.zzb);
    }
}
