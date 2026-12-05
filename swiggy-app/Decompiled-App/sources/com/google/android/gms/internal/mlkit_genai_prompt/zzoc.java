package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.prompt.CreateCachedContextRequest;

/* JADX INFO: loaded from: classes4.dex */
public final class zzoc {
    final /* synthetic */ zzog zza;
    final /* synthetic */ CreateCachedContextRequest zzb;

    public zzoc(zzog zzogVar, CreateCachedContextRequest createCachedContextRequest) {
        this.zza = zzogVar;
        this.zzb = createCachedContextRequest;
    }

    public final void zza(boolean z) {
        zznh zznhVar = (zznh) this.zza.zza.get(this.zzb);
        if (zznhVar != null) {
            zznhVar.zzk(Boolean.TRUE);
        }
    }
}
