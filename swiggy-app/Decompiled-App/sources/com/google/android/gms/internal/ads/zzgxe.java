package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxe extends zzgxh {
    private final int zzc;
    private final int zzd;

    public zzgxe(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzgxk.zzq(i2, i2 + i3, bArr.length);
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxh, com.google.android.gms.internal.ads.zzgxk
    public final byte zza(int i2) {
        zzgxk.zzy(i2, this.zzd);
        return ((zzgxh) this).zza[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.ads.zzgxh, com.google.android.gms.internal.ads.zzgxk
    public final byte zzb(int i2) {
        return ((zzgxh) this).zza[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.ads.zzgxh
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxh, com.google.android.gms.internal.ads.zzgxk
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgxh, com.google.android.gms.internal.ads.zzgxk
    public final void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(((zzgxh) this).zza, this.zzc + i2, bArr, i3, i4);
    }
}
