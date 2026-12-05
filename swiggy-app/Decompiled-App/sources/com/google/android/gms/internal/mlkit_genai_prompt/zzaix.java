package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes.dex */
public enum zzaix implements zznq {
    GENERATION_MODE_UNKNOWN(0),
    GENERATION_MODE_GENERATIVE(1),
    GENERATION_MODE_REGENERATIVE(2);

    private final int zze;

    zzaix(int i2) {
        this.zze = i2;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zznq
    public final int zza() {
        return this.zze;
    }
}
