package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
final class zzgzv implements zzhax {
    private static final zzhab zza = new zzgzt();
    private final zzhab zzb;

    public zzgzv() {
        zzgyl zzgylVarZza = zzgyl.zza();
        int i2 = zzhan.zza;
        zzgzu zzgzuVar = new zzgzu(zzgylVarZza, zza);
        byte[] bArr = zzgzf.zzb;
        this.zzb = zzgzuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhax
    public final zzhaw zza(Class cls) {
        int i2 = zzhay.zza;
        if (!zzgys.class.isAssignableFrom(cls)) {
            int i3 = zzhan.zza;
        }
        zzhaa zzhaaVarZzb = this.zzb.zzb(cls);
        if (zzhaaVarZzb.zzb()) {
            int i4 = zzhan.zza;
            return zzhah.zzc(zzhay.zzm(), zzgyf.zza(), zzhaaVarZzb.zza());
        }
        int i5 = zzhan.zza;
        return zzhag.zzm(cls, zzhaaVarZzb, zzhak.zza(), zzgzr.zza(), zzhay.zzm(), zzhaaVarZzb.zzc() + (-1) != 1 ? zzgyf.zza() : null, zzgzz.zza());
    }
}
