package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;

/* JADX INFO: loaded from: classes4.dex */
final class zzmc extends zzme {
    public zzmc(j jVar, zzmf zzmfVar) {
        super(jVar, zzmfVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzme
    public final /* bridge */ /* synthetic */ Object zza(Object obj, Object obj2) throws Exception {
        zzmf zzmfVar = (zzmf) obj;
        j jVarZza = zzmfVar.zza(obj2);
        zziw.zzd(jVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzmfVar);
        return jVarZza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzme
    public final /* synthetic */ void zzb(Object obj) {
        zzm((j) obj);
    }
}
