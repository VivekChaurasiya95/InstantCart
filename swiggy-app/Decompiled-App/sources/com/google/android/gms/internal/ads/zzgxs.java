package com.google.android.gms.internal.ads;

import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzgxs extends zzgxx {
    final byte[] zza;
    final int zzb;
    int zzc;
    int zzd;

    public zzgxs(int i2) {
        super(null);
        if (i2 < 0) {
            c.t("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i2, 20)];
        this.zza = bArr;
        this.zzb = bArr.length;
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final int zzb() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    public final void zzc(byte b) {
        byte[] bArr = this.zza;
        int i2 = this.zzc;
        bArr[i2] = b;
        this.zzc = i2 + 1;
        this.zzd++;
    }

    public final void zzd(int i2) {
        int i3 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >> 8);
        bArr[i3 + 2] = (byte) (i2 >> 16);
        bArr[i3 + 3] = (byte) (i2 >> 24);
        this.zzc = i3 + 4;
        this.zzd += 4;
    }

    public final void zze(long j2) {
        int i2 = this.zzc;
        byte[] bArr = this.zza;
        bArr[i2] = (byte) j2;
        bArr[i2 + 1] = (byte) (j2 >> 8);
        bArr[i2 + 2] = (byte) (j2 >> 16);
        bArr[i2 + 3] = (byte) (j2 >> 24);
        bArr[i2 + 4] = (byte) (j2 >> 32);
        bArr[i2 + 5] = (byte) (j2 >> 40);
        bArr[i2 + 6] = (byte) (j2 >> 48);
        bArr[i2 + 7] = (byte) (j2 >> 56);
        this.zzc = i2 + 8;
        this.zzd += 8;
    }

    public final void zzf(int i2) {
        if (zzgxx.zzb) {
            long j2 = this.zzc;
            while (true) {
                int i3 = i2 & (-128);
                byte[] bArr = this.zza;
                if (i3 == 0) {
                    int i4 = this.zzc;
                    this.zzc = i4 + 1;
                    zzhbp.zzq(bArr, i4, (byte) i2);
                    this.zzd += (int) (((long) this.zzc) - j2);
                    return;
                }
                int i5 = this.zzc;
                this.zzc = i5 + 1;
                zzhbp.zzq(bArr, i5, (byte) (i2 | 128));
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
                bArr2[i8] = (byte) (i2 | 128);
                this.zzd++;
                i2 >>>= 7;
            }
        }
    }

    public final void zzg(long j2) {
        if (zzgxx.zzb) {
            long j3 = this.zzc;
            while (true) {
                long j4 = j2 & (-128);
                int i2 = (int) j2;
                byte[] bArr = this.zza;
                if (j4 == 0) {
                    int i3 = this.zzc;
                    this.zzc = i3 + 1;
                    zzhbp.zzq(bArr, i3, (byte) i2);
                    this.zzd += (int) (((long) this.zzc) - j3);
                    return;
                }
                int i4 = this.zzc;
                this.zzc = i4 + 1;
                zzhbp.zzq(bArr, i4, (byte) (i2 | 128));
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
                bArr2[i7] = (byte) (i5 | 128);
                this.zzd++;
                j2 >>>= 7;
            }
        }
    }
}
