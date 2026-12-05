package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzdg extends zzdl {
    private byte zza;

    public final zzdl zza(boolean z) {
        this.zza = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdl
    public final zzdm zzb() {
        if (this.zza == 1) {
            return new zzdi(false, null);
        }
        e.f("Missing required properties: isMinorUser");
        return null;
    }
}
