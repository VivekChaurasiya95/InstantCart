package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public enum zzaie implements zznq {
    MODALITY_TYPE_UNKNOWN(0),
    MODALITY_TYPE_TEXT(1),
    MODALITY_TYPE_IMAGE(2);

    private final int zze;

    zzaie(int i2) {
        this.zze = i2;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zznq
    public final int zza() {
        return this.zze;
    }
}
