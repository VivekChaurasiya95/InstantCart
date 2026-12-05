package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzdv extends zzeg {
    private final zzcr zza;
    private final zzdj zzb;
    private final zzcz zzc;

    public /* synthetic */ zzdv(zzcr zzcrVar, zzdj zzdjVar, zzcz zzczVar, zzdu zzduVar) {
        this.zza = zzcrVar;
        this.zzb = zzdjVar;
        this.zzc = zzczVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzeg) {
            zzeg zzegVar = (zzeg) obj;
            if (this.zza.equals(zzegVar.zza()) && this.zzb.equals(zzegVar.zzc()) && this.zzc.equals(zzegVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        return this.zzc.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        zzcz zzczVar = this.zzc;
        zzdj zzdjVar = this.zzb;
        String string = this.zza.toString();
        String string2 = zzdjVar.toString();
        return l.v(w.w("CortanaServiceOptions{aiCoreClient=", string, ", downloadCallback=", string2, ", feature="), zzczVar.toString(), "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzeg
    public final zzcr zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzeg
    public final zzcz zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzeg
    public final zzdj zzc() {
        return this.zzb;
    }
}
