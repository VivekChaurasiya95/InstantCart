package com.google.android.gms.internal.measurement;

import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzjr extends zzjt {
    private int zza = 0;
    private final int zzb;
    private final /* synthetic */ zzjs zzc;

    public zzjr(zzjs zzjsVar) {
        this.zzc = zzjsVar;
        this.zzb = zzjsVar.zzb();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza < this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzjy
    public final byte zza() {
        int i2 = this.zza;
        if (i2 < this.zzb) {
            this.zza = i2 + 1;
            return this.zzc.zzb(i2);
        }
        b.a();
        return (byte) 0;
    }
}
