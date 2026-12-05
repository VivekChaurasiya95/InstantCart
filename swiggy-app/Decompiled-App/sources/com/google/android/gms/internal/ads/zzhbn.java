package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzhbn extends zzhbo {
    public zzhbn(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final byte zza(long j2) {
        return Memory.peekByte(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final double zzb(Object obj, long j2) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final float zzc(Object obj, long j2) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final void zzd(long j2, byte[] bArr, long j3, long j4) {
        Memory.peekByteArray(j2, bArr, (int) j3, (int) j4);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzhbp.zzk(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzhbp.zzl(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 boolean)' in method call: com.google.android.gms.internal.ads.zzhbp.zzk(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 boolean)' in method call: com.google.android.gms.internal.ads.zzhbp.zzl(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.ads.zzhbo
    public final void zze(Object obj, long j2, boolean z) {
        if (zzhbp.zzb) {
            zzhbp.zzk(obj, j2, z);
        } else {
            zzhbp.zzl(obj, j2, z);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final void zzf(Object obj, long j2, byte b) {
        if (zzhbp.zzb) {
            zzhbp.zzG(obj, j2, b);
        } else {
            zzhbp.zzH(obj, j2, b);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final void zzg(Object obj, long j2, double d2) {
        this.zza.putLong(obj, j2, Double.doubleToLongBits(d2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final void zzh(Object obj, long j2, float f2) {
        this.zza.putInt(obj, j2, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    public final boolean zzi(Object obj, long j2) {
        return zzhbp.zzb ? zzhbp.zzw(obj, j2) : zzhbp.zzx(obj, j2);
    }
}
