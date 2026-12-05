package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes.dex */
public final class zznm implements zznz {
    private static final Object zza = new Object();
    private volatile Object zzb = zza;
    private volatile zznz zzc;

    public zznm(zznz zznzVar) {
        this.zzc = zznzVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zznz
    public final Object zza() {
        Object objZza;
        Object obj = this.zzb;
        Object obj2 = zza;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.zzb;
                if (objZza == obj2) {
                    objZza = this.zzc.zza();
                    this.zzb = objZza;
                    this.zzc = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}
