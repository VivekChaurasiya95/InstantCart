package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes.dex */
public final class zzamx {
    private static zzamv zza;

    public static synchronized zzamo zza(zzamj zzamjVar) {
        try {
            if (zza == null) {
                zza = new zzamv(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zzamo) zza.get(zzamjVar);
    }

    public static synchronized zzamo zzb(String str) {
        return zza(zzamj.zzd("genai-prompt").zzd());
    }
}
