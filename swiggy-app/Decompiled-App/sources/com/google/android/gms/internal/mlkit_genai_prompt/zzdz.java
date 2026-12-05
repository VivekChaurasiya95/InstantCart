package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzdz {
    public static /* synthetic */ String zza(int i2) {
        if (i2 == 1) {
            return "BLOCK_ATTENTION";
        }
        if (i2 == 2) {
            return "PREFIX_CACHING";
        }
        if (i2 != 3) {
            return i2 != 4 ? "UNSPECIFIED" : "INFERENCE_WITH_PREFIX_CACHING";
        }
        return "INFERENCE_WITH_SESSION_STATE_CACHING";
    }
}
