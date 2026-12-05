package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
final class zzape implements zzapl {
    private final zzapl[] zza;

    public zzape(zzapl... zzaplVarArr) {
        this.zza = zzaplVarArr;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapl
    public final zzapk zzb(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzapl zzaplVar = this.zza[i2];
            if (zzaplVar.zzc(cls)) {
                return zzaplVar.zzb(cls);
            }
        }
        kotlinx.io.a.y("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapl
    public final boolean zzc(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.zza[i2].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
