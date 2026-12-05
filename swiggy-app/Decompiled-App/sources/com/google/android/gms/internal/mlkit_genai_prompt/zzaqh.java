package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaqh extends RuntimeException {
    public zzaqh(zzapn zzapnVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzaou zza() {
        return new zzaou(getMessage());
    }
}
