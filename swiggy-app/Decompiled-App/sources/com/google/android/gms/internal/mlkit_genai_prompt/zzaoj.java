package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzaoj implements zzapl {
    private static final zzaoj zza = new zzaoj();

    private zzaoj() {
    }

    public static zzaoj zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapl
    public final zzapk zzb(Class cls) {
        if (!zzaoo.class.isAssignableFrom(cls)) {
            c.t("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (zzapk) zzaoo.zzk(cls.asSubclass(zzaoo.class)).zzb(3, null, null);
        } catch (Exception e2) {
            retrofit2.b.c("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapl
    public final boolean zzc(Class cls) {
        return zzaoo.class.isAssignableFrom(cls);
    }
}
