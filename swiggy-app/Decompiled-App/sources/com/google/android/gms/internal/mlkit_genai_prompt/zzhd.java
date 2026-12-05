package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.w;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class zzhd extends zzhr {
    private final zzki zza;
    private final float zzb;
    private final int zzc;
    private final zzki zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final zzdm zzl;
    private final zzhn zzm;
    private final zzqb zzn;

    public /* synthetic */ zzhd(zzki zzkiVar, float f2, int i2, zzki zzkiVar2, int i3, int i4, int i5, zzqb zzqbVar, boolean z, int i6, int i7, int i8, File file, File file2, File file3, int i9, zzdm zzdmVar, int i10, zzhn zzhnVar, zzhc zzhcVar) {
        this.zza = zzkiVar;
        this.zzb = f2;
        this.zzc = i2;
        this.zzd = zzkiVar2;
        this.zze = i3;
        this.zzf = i4;
        this.zzg = i5;
        this.zzn = zzqbVar;
        this.zzh = z;
        this.zzi = i6;
        this.zzj = i7;
        this.zzk = i9;
        this.zzl = zzdmVar;
        this.zzm = zzhnVar;
    }

    public final boolean equals(Object obj) {
        zzqb zzqbVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhr) {
            zzhr zzhrVar = (zzhr) obj;
            if (this.zza.equals(zzhrVar.zzm()) && Float.floatToIntBits(this.zzb) == Float.floatToIntBits(zzhrVar.zza()) && this.zzc == zzhrVar.zzj() && this.zzd.equals(zzhrVar.zzn()) && this.zze == zzhrVar.zzi() && this.zzf == zzhrVar.zzh() && this.zzg == zzhrVar.zzb() && ((zzqbVar = this.zzn) != null ? zzqbVar == zzhrVar.zzs() : zzhrVar.zzs() == null) && this.zzh == zzhrVar.zzr() && this.zzi == zzhrVar.zzf() && this.zzj == zzhrVar.zze()) {
                zzhrVar.zzc();
                zzhrVar.zzp();
                zzhrVar.zzo();
                zzhrVar.zzq();
                if (this.zzk == zzhrVar.zzg() && this.zzl.equals(zzhrVar.zzk())) {
                    zzhrVar.zzd();
                    zzhn zzhnVar = this.zzm;
                    if (zzhnVar != null ? zzhnVar.equals(zzhrVar.zzl()) : zzhrVar.zzl() == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.zzb)) * 1000003) ^ this.zzc) * 1000003) ^ this.zzd.hashCode();
        zzqb zzqbVar = this.zzn;
        int iHashCode2 = ((((((((((((((((iHashCode * 1000003) ^ this.zze) * 1000003) ^ this.zzf) * 1000003) ^ this.zzg) * 1000003) ^ (zzqbVar == null ? 0 : zzqbVar.hashCode())) * 1000003) ^ (true != this.zzh ? 1237 : 1231)) * 1000003) ^ this.zzi) * 1000003) ^ this.zzj) * (-429739981)) ^ this.zzk) * 1000003;
        zzhn zzhnVar = this.zzm;
        return ((1001110 ^ iHashCode2) * (-721379959)) ^ (zzhnVar != null ? zzhnVar.hashCode() : 0);
    }

    public final String toString() {
        String string = this.zza.toString();
        String string2 = this.zzd.toString();
        String strValueOf = String.valueOf(this.zzn);
        String strValueOf2 = String.valueOf(this.zzm);
        StringBuilder sbV = w.v("LlmRequest{messages=", string, ", temperature=");
        sbV.append(this.zzb);
        sbV.append(", topK=");
        androidx.compose.ui.unit.a.x(sbV, this.zzc, ", stopTokensList=", string2, ", targetReplyLengthMin=");
        sbV.append(this.zze);
        sbV.append(", targetReplyLengthMax=");
        sbV.append(this.zzf);
        sbV.append(", numSamples=");
        androidx.compose.ui.unit.a.x(sbV, this.zzg, ", streamingCallback=", strValueOf, ", shouldApplySafetyFilter=");
        sbV.append(this.zzh);
        sbV.append(", preferredImageWidth=");
        sbV.append(this.zzi);
        sbV.append(", preferredImageHeight=");
        sbV.append(this.zzj);
        sbV.append(", numSoftTokens=0, loraFile=null, drafterLoraFile=null, sessionStateFile=null, rngSeed=");
        return com.google.android.gms.internal.ads.a.h(sbV, this.zzk, ", userProperties=UserProperties{isMinorUser=false}, overrideRequestKind=0, llmPrefixParam=", strValueOf2, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final float zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zze() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzf() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzg() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzh() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzi() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final int zzj() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final zzdm zzk() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final zzhn zzl() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final zzki zzm() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final zzki zzn() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final File zzo() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final File zzp() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final File zzq() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final boolean zzr() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzhr
    public final zzqb zzs() {
        return this.zzn;
    }
}
