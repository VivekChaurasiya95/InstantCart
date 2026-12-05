package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzec extends zzat {
    final /* synthetic */ zzea zza;
    final /* synthetic */ zzgo zzb;

    public zzec(zzed zzedVar, zzea zzeaVar, zzgo zzgoVar) {
        this.zza = zzeaVar;
        this.zzb = zzgoVar;
        Objects.requireNonNull(zzedVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzau
    public final void zzb(int i2) {
        this.zzb.zza(i2);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzau
    public final void zzc(zzag zzagVar) {
        zzea zzeaVar = this.zza;
        if (zzeaVar.zzo() == 1 || zzeaVar.zzo() == 2) {
            this.zzb.zzb(new zzds(zzki.zzl(), zzagVar.zzb(), zzagVar.zza()));
            return;
        }
        int i2 = zzki.zzd;
        zzke zzkeVar = new zzke();
        zzki zzkiVarZzc = zzagVar.zzc();
        int size = zzkiVarZzc.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzab zzabVar = (zzab) zzkiVarZzc.get(i3);
            zzkeVar.zzd(new zzdo(zzabVar.zzb(), zzabVar.zza(), zzabVar.zza));
        }
        zzki zzkiVarZze = zzkeVar.zze();
        this.zzb.zzb(new zzds(zzki.zzk(zzkiVarZze), zzagVar.zzb(), -1));
    }
}
