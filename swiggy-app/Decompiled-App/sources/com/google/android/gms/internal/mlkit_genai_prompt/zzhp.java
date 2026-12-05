package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzhp extends zzbj {
    final /* synthetic */ zzqb zza;

    public zzhp(zzhr zzhrVar, zzqb zzqbVar) {
        this.zza = zzqbVar;
        Objects.requireNonNull(zzhrVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbk
    public final void zzd(int i2, String str) {
        this.zza.zza.onNewText(str);
    }
}
