package com.google.android.gms.internal.time;

import java.util.Iterator;
import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzgo implements Iterator {
    final /* synthetic */ zzgp zza;
    private int zzb = 0;

    public zzgo(zzgp zzgpVar) {
        this.zza = zzgpVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.zzb;
        zzgp zzgpVar = this.zza;
        return i2 < zzgpVar.zza() - zzgpVar.zzb();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.zzb;
        zzgp zzgpVar = this.zza;
        if (i2 >= zzgpVar.zza() - zzgpVar.zzb()) {
            b.a();
            return null;
        }
        zzgp zzgpVar2 = this.zza;
        Object obj = zzgpVar2.zzb.zzb[zzgpVar2.zzb() + i2];
        this.zzb = i2 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
