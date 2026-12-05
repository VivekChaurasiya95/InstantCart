package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzdr extends zzea {
    private final ParcelFileDescriptor zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final int zzf;
    private final int zzg;
    private final zzoc zzh;

    public /* synthetic */ zzdr(zzki zzkiVar, ParcelFileDescriptor parcelFileDescriptor, zzki zzkiVar2, float f2, int i2, int i3, int i4, zzeh zzehVar, int i5, int i6, int i7, int i8, String str, String str2, int i9, zzoc zzocVar, zzdq zzdqVar) {
        this.zza = parcelFileDescriptor;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zzg = i8;
        this.zze = str;
        this.zzf = i9;
        this.zzh = zzocVar;
    }

    public final boolean equals(Object obj) {
        String str;
        zzoc zzocVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzea) {
            zzea zzeaVar = (zzea) obj;
            zzeaVar.zzl();
            if (this.zza.equals(zzeaVar.zzi())) {
                zzeaVar.zzk();
                int iFloatToIntBits = Float.floatToIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                zzeaVar.zza();
                if (iFloatToIntBits == Float.floatToIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && this.zzb == zzeaVar.zzh() && this.zzc == zzeaVar.zzf() && this.zzd == zzeaVar.zzb()) {
                    zzeaVar.zzj();
                    zzeaVar.zze();
                    zzeaVar.zzd();
                    zzeaVar.zzc();
                    if (this.zzg == zzeaVar.zzo() && ((str = this.zze) != null ? str.equals(zzeaVar.zzm()) : zzeaVar.zzm() == null)) {
                        zzeaVar.zzn();
                        if (this.zzf == zzeaVar.zzg() && ((zzocVar = this.zzh) != null ? zzocVar == zzeaVar.zzp() : zzeaVar.zzp() == null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ (-721379959)) * (-721379959)) ^ Float.floatToIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        String str = this.zze;
        int iHashCode2 = ((((((((((iHashCode * 1000003) ^ this.zzb) * 1000003) ^ this.zzc) * 1000003) ^ this.zzd) * (-429739981)) ^ this.zzg) * 1000003) ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        int i2 = this.zzf;
        zzoc zzocVar = this.zzh;
        return ((iHashCode2 ^ i2) * 1000003) ^ (zzocVar != null ? zzocVar.hashCode() : 0);
    }

    public final String toString() {
        zzoc zzocVar = this.zzh;
        String string = this.zza.toString();
        String strValueOf = String.valueOf(zzocVar);
        StringBuilder sbV = w.v("CortanaRequest{messages=null, cortanaStateFileDescriptorToWrite=", string, ", cortanaStateFileDescriptorsToRead=null, temperature=0.0, topK=");
        sbV.append(this.zzb);
        sbV.append(", targetReplyLengthMax=");
        sbV.append(this.zzc);
        sbV.append(", numSamples=");
        sbV.append(this.zzd);
        sbV.append(", streamingCallback=null, preferredImageWidth=0, preferredImageHeight=0, numSoftTokens=0, cortanaType=");
        sbV.append(zzdz.zza(this.zzg));
        sbV.append(", systemPrompt=");
        sbV.append(this.zze);
        sbV.append(", textToMemory=null, tokenOffset=");
        return com.google.android.gms.internal.ads.a.h(sbV, this.zzf, ", inferenceStateCachingCallback=", strValueOf, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final float zza() {
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zzf() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zzg() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zzh() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final ParcelFileDescriptor zzi() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final zzeh zzj() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final zzki zzk() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final zzki zzl() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final String zzm() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final String zzn() {
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final int zzo() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzea
    public final zzoc zzp() {
        return this.zzh;
    }
}
