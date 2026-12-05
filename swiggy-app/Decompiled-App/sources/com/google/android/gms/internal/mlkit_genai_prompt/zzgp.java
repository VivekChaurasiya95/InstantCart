package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzgp extends zzgs {
    private String zza;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzgs
    public final zzgs zza(String str) {
        if (str != null) {
            this.zza = str;
            return this;
        }
        c.s("Null modelVersion");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzgs
    public final zzgt zzb() {
        String str = this.zza;
        zzgq zzgqVar = null;
        if (str != null) {
            return new zzgr(str, zzgqVar);
        }
        e.f("Missing required properties: modelVersion");
        return null;
    }
}
