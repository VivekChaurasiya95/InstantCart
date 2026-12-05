package com.google.android.gms.internal.gtm;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzul extends zzuq {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    public zzul(int i2) {
        super(null);
        if (i2 < 0) {
            c.t("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i2, 20)];
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final int zzb() {
        throw null;
    }

    public final void zzc(byte b) {
        int i2 = this.zzc;
        this.zzc = i2 + 1;
        this.zza[i2] = b;
        this.zzd++;
    }

    public final void zzd(int i2) {
        int i3 = this.zzc;
        int i4 = i3 + 1;
        this.zzc = i4;
        byte[] bArr = this.zza;
        bArr[i3] = (byte) (i2 & 255);
        int i5 = i3 + 2;
        this.zzc = i5;
        bArr[i4] = (byte) ((i2 >> 8) & 255);
        int i6 = i3 + 3;
        this.zzc = i6;
        bArr[i5] = (byte) ((i2 >> 16) & 255);
        this.zzc = i3 + 4;
        bArr[i6] = (byte) ((i2 >> 24) & 255);
        this.zzd += 4;
    }

    public final void zze(long j2) {
        int i2 = this.zzc;
        int i3 = i2 + 1;
        this.zzc = i3;
        byte[] bArr = this.zza;
        bArr[i2] = (byte) (j2 & 255);
        int i4 = i2 + 2;
        this.zzc = i4;
        bArr[i3] = (byte) ((j2 >> 8) & 255);
        int i5 = i2 + 3;
        this.zzc = i5;
        bArr[i4] = (byte) ((j2 >> 16) & 255);
        int i6 = i2 + 4;
        this.zzc = i6;
        bArr[i5] = (byte) (255 & (j2 >> 24));
        int i7 = i2 + 5;
        this.zzc = i7;
        bArr[i6] = (byte) (((int) (j2 >> 32)) & 255);
        int i8 = i2 + 6;
        this.zzc = i8;
        bArr[i7] = (byte) (((int) (j2 >> 40)) & 255);
        int i9 = i2 + 7;
        this.zzc = i9;
        bArr[i8] = (byte) (((int) (j2 >> 48)) & 255);
        this.zzc = i2 + 8;
        bArr[i9] = (byte) (((int) (j2 >> 56)) & 255);
        this.zzd += 8;
    }

    public final void zzf(int i2) {
        if (zzuq.zzb) {
            long j2 = this.zzc;
            while (true) {
                int i3 = i2 & (-128);
                byte[] bArr = this.zza;
                if (i3 == 0) {
                    int i4 = this.zzc;
                    this.zzc = i4 + 1;
                    zzaau.zzn(bArr, i4, (byte) i2);
                    this.zzd += (int) (((long) this.zzc) - j2);
                    return;
                }
                int i5 = this.zzc;
                this.zzc = i5 + 1;
                zzaau.zzn(bArr, i5, (byte) ((i2 & 127) | 128));
                i2 >>>= 7;
            }
        } else {
            while (true) {
                int i6 = i2 & (-128);
                byte[] bArr2 = this.zza;
                if (i6 == 0) {
                    int i7 = this.zzc;
                    this.zzc = i7 + 1;
                    bArr2[i7] = (byte) i2;
                    this.zzd++;
                    return;
                }
                int i8 = this.zzc;
                this.zzc = i8 + 1;
                bArr2[i8] = (byte) ((i2 & 127) | 128);
                this.zzd++;
                i2 >>>= 7;
            }
        }
    }

    public final void zzg(long j2) {
        if (zzuq.zzb) {
            long j3 = this.zzc;
            while (true) {
                long j4 = j2 & (-128);
                int i2 = (int) j2;
                byte[] bArr = this.zza;
                if (j4 == 0) {
                    int i3 = this.zzc;
                    this.zzc = i3 + 1;
                    zzaau.zzn(bArr, i3, (byte) i2);
                    this.zzd += (int) (((long) this.zzc) - j3);
                    return;
                }
                int i4 = this.zzc;
                this.zzc = i4 + 1;
                zzaau.zzn(bArr, i4, (byte) ((i2 & 127) | 128));
                j2 >>>= 7;
            }
        } else {
            while (true) {
                long j5 = j2 & (-128);
                int i5 = (int) j2;
                byte[] bArr2 = this.zza;
                if (j5 == 0) {
                    int i6 = this.zzc;
                    this.zzc = i6 + 1;
                    bArr2[i6] = (byte) i5;
                    this.zzd++;
                    return;
                }
                int i7 = this.zzc;
                this.zzc = i7 + 1;
                bArr2[i7] = (byte) ((i5 & 127) | 128);
                this.zzd++;
                j2 >>>= 7;
            }
        }
    }
}
