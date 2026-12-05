package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class zzni extends zzmx {
    final /* synthetic */ zznj zza;
    private final Callable zzb;

    public zzni(zznj zznjVar, Callable callable) {
        Objects.requireNonNull(zznjVar);
        this.zza = zznjVar;
        callable.getClass();
        this.zzb = callable;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmx
    public final Object zza() throws Exception {
        return this.zzb.call();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmx
    public final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmx
    public final void zzc(Throwable th) {
        this.zza.zzl(th);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmx
    public final void zzd(Object obj) {
        this.zza.zzk(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmx
    public final boolean zzf() {
        return this.zza.isDone();
    }
}
