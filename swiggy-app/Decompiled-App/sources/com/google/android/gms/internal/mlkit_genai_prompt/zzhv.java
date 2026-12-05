package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
final class zzhv extends zzbf {
    final /* synthetic */ zzgo zza;
    final /* synthetic */ zzcd zzb;

    public zzhv(zzhw zzhwVar, zzgo zzgoVar, zzcd zzcdVar) {
        this.zza = zzgoVar;
        this.zzb = zzcdVar;
        Objects.requireNonNull(zzhwVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbg
    public final void zzb(int i2) {
        this.zza.zza(i2);
        zzhw.zzv(this.zzb);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbg
    public final void zzc(zzcf zzcfVar) {
        zzgt zzgtVarZzb;
        int i2 = zzki.zzd;
        zzke zzkeVar = new zzke();
        zzki zzkiVarZzc = zzcfVar.zzc();
        int size = zzkiVarZzc.size();
        int i3 = 0;
        while (true) {
            zzgtVarZzb = null;
            zzgu zzguVar = null;
            if (i3 >= size) {
                break;
            }
            zzca zzcaVar = (zzca) zzkiVarZzc.get(i3);
            String strZzc = zzcaVar.zzc();
            float fZza = zzcaVar.zza();
            int i4 = zzcaVar.zza;
            zzv zzvVarZzb = zzcaVar.zzb();
            if (zzvVarZzb != null) {
                zzguVar = new zzgu(zzki.zzk((List) zzvVarZzb.zza().stream().map(new Function() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzht
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        zzx zzxVar = (zzx) obj;
                        return new zzgv(zzxVar.zzb(), zzxVar.zza(), zzxVar.zzd(), zzxVar.zzc());
                    }
                }).collect(zzki.zzp())));
            }
            zzkeVar.zzd(new zzha(strZzc, fZza, i4, zzguVar));
            i3++;
        }
        zzki zzkiVarZze = zzkeVar.zze();
        zzbs zzbsVarZza = zzcfVar.zza();
        zzch zzchVarZzb = zzcfVar.zzb();
        if (zzchVarZzb != null) {
            zzgs zzgsVarZzb = zzgt.zzb();
            zzgsVarZzb.zza(zzchVarZzb.zza());
            zzgtVarZzb = zzgsVarZzb.zzb();
        }
        this.zza.zzb(new zzhe(zzki.zzk(zzkiVarZze), zzbsVarZza, zzgtVarZzb));
        zzhw.zzv(this.zzb);
    }
}
