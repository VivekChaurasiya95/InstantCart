package com.google.android.gms.internal.mlkit_genai_prompt;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzapr implements zzapx {
    private final zzapn zza;
    private final zzaqi zzb;
    private final boolean zzc;
    private final zzaoc zzd;

    private zzapr(zzaqi zzaqiVar, zzaoc zzaocVar, zzapn zzapnVar) {
        this.zzb = zzaqiVar;
        this.zzc = zzapnVar instanceof zzaol;
        this.zzd = zzaocVar;
        this.zza = zzapnVar;
    }

    public static zzapr zzb(zzaqi zzaqiVar, zzaoc zzaocVar, zzapn zzapnVar) {
        return new zzapr(zzaqiVar, zzaocVar, zzapnVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final int zza(Object obj) {
        int iHashCode = ((zzaoo) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzaol) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final Object zzd() {
        zzapn zzapnVar = this.zza;
        return zzapnVar instanceof zzaoo ? ((zzaoo) zzapnVar).zzl() : zzapnVar.zzo().zzd();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final void zze(Object obj) {
        this.zzb.zza(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final void zzf(Object obj, Object obj2) {
        zzapy.zzd(this.zzb, obj, obj2);
        if (this.zzc) {
            zzapy.zzc(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final void zzg(Object obj, byte[] bArr, int i2, int i3, zzane zzaneVar) throws IOException {
        zzaoo zzaooVar = (zzaoo) obj;
        if (zzaooVar.zzc == zzaqj.zza()) {
            zzaooVar.zzc = zzaqj.zzd();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final boolean zzh(Object obj, Object obj2) {
        if (!((zzaoo) obj).zzc.equals(((zzaoo) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzaol) obj).zzb.equals(((zzaol) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzapx
    public final boolean zzi(Object obj) {
        return ((zzaol) obj).zzb.zzd();
    }
}
