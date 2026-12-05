package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zznb implements zzmj {
    private final zzml zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    public zznb(zzml zzmlVar, String str, Object[] objArr) {
        this.zza = zzmlVar;
        this.zzb = str;
        this.zzc = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.zzd = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        int i4 = 1;
        while (true) {
            int i5 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.zzd = i2 | (cCharAt2 << i3);
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i4 = i5;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final zzml zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final zzmw zzb() {
        int i2 = this.zzd;
        if ((i2 & 1) != 0) {
            return zzmw.PROTO2;
        }
        return (i2 & 4) == 4 ? zzmw.EDITIONS : zzmw.PROTO3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final boolean zzc() {
        return (this.zzd & 2) == 2;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final Object[] zze() {
        return this.zzc;
    }
}
