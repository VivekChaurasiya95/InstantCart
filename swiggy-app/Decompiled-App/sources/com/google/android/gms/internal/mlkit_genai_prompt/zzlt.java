package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;

/* JADX INFO: loaded from: classes4.dex */
final class zzlt extends zzlu {
    public zzlt(j jVar, Class cls, zzmf zzmfVar) {
        super(jVar, cls, zzmfVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlu
    public final /* bridge */ /* synthetic */ Object zza(Object obj, Throwable th) throws Exception {
        zzmf zzmfVar = (zzmf) obj;
        j jVarZza = zzmfVar.zza(th);
        zziw.zzd(jVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzmfVar);
        return jVarZza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlu
    public final /* synthetic */ void zzb(Object obj) {
        zzm((j) obj);
    }
}
