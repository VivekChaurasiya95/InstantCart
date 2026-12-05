package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzjx {
    private final zzkl zza;
    private final byte[] zzb;

    private zzjx(int i2) {
        byte[] bArr = new byte[i2];
        this.zzb = bArr;
        this.zza = zzkl.zzb(bArr);
    }

    public final zzjs zza() {
        this.zza.zzb();
        return new zzkb(this.zzb);
    }

    public final zzkl zzb() {
        return this.zza;
    }
}
