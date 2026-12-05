package com.google.android.gms.internal.ads;

import retrofit2.b;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxc extends zzgxd {
    final /* synthetic */ zzgxk zza;
    private int zzb = 0;
    private final int zzc;

    public zzgxc(zzgxk zzgxkVar) {
        this.zza = zzgxkVar;
        this.zzc = zzgxkVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxf
    public final byte zza() {
        int i2 = this.zzb;
        if (i2 < this.zzc) {
            this.zzb = i2 + 1;
            return this.zza.zzb(i2);
        }
        b.a();
        return (byte) 0;
    }
}
