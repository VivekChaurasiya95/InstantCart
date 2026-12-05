package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.GenAiException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzga extends zzao {
    final /* synthetic */ zzgb zza;

    public zzga(zzgb zzgbVar) {
        Objects.requireNonNull(zzgbVar);
        this.zza = zzgbVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzap
    public final void zzb(int i2, String str) {
        int i3;
        if (i2 == 1) {
            i3 = 601;
        } else if (i2 != 2) {
            i3 = i2 != 3 ? 0 : 607;
        } else {
            i3 = GenAiException.ErrorCode.NEEDS_SYSTEM_UPDATE;
        }
        this.zza.zzd(zzcx.zzb(i3, "AiCore service is not connected. Service provider failure: ".concat(String.valueOf(str)), null));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzap
    public final void zzc(zzak zzakVar) {
        this.zza.zzc(zzakVar);
    }
}
