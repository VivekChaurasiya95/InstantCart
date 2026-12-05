package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzfg implements Iterator {
    final /* synthetic */ zzfh zza;
    private int zzb = 0;

    public zzfg(zzfh zzfhVar) {
        this.zza = zzfhVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zza.zza.zzd;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzfj zzfjVar = this.zza.zza;
        int[] iArr = zzfjVar.zzc;
        int i2 = this.zzb;
        this.zzb = i2 + 1;
        return zzfjVar.zzi(iArr[i2] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
