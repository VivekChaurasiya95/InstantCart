package com.google.android.gms.internal.mlkit_genai_prompt;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzaqn extends zzaqo {
    public zzaqn(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaqo
    public final double zza(Object obj, long j2) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j2));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaqo
    public final float zzb(Object obj, long j2) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j2));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaqo
    public final void zzc(Object obj, long j2, boolean z) {
        if (zzaqp.zza) {
            zzaqp.zzi(obj, j2, z);
        } else {
            zzaqp.zzj(obj, j2, z);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaqo
    public final void zzd(Object obj, long j2, double d2) {
        this.zza.putLong(obj, j2, Double.doubleToLongBits(d2));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaqo
    public final void zze(Object obj, long j2, float f2) {
        this.zza.putInt(obj, j2, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzaqo
    public final boolean zzf(Object obj, long j2) {
        return zzaqp.zza ? zzaqp.zzq(obj, j2) : zzaqp.zzr(obj, j2);
    }
}
