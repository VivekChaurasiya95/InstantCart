package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes.dex */
public final class zzamy {
    private static zzamy zza;

    private zzamy() {
    }

    public static synchronized zzamy zza() {
        try {
            if (zza == null) {
                zza = new zzamy();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}
