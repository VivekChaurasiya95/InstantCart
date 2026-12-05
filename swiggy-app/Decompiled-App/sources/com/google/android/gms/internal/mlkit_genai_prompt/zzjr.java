package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
final class zzjr extends zzju {
    public zzjr() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzju
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzju
    public final zzju zzb(Comparable comparable, Comparable comparable2) {
        int iCompareTo = comparable.compareTo(comparable2);
        if (iCompareTo < 0) {
            return zzju.zzb;
        }
        return iCompareTo > 0 ? zzju.zzc : zzju.zza;
    }
}
