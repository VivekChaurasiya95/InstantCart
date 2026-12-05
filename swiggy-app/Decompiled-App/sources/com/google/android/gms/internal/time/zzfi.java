package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzfi implements Iterator {
    final /* synthetic */ zzfj zza;
    private final zzdq zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzfi(zzfj zzfjVar, zzdq zzdqVar, int i2, zzfl zzflVar) {
        this.zza = zzfjVar;
        this.zzb = zzdqVar;
        int i3 = i2 & 31;
        this.zzc = i3;
        this.zzd = i2 >>> (i3 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objZze = this.zzb.zze(this.zza.zzj(this.zzc));
        int i2 = this.zzd;
        if (i2 == 0) {
            this.zzc = -1;
            return objZze;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i2) + 1;
        this.zzd >>>= iNumberOfTrailingZeros;
        this.zzc += iNumberOfTrailingZeros;
        return objZze;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
