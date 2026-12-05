package com.google.android.gms.internal.gtm;

import java.io.IOException;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzum extends zzuq {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    public zzum(byte[] bArr, int i2, int i3) {
        super(null);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            a.m("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(length), 0, Integer.valueOf(i3)});
            throw null;
        }
        this.zza = bArr;
        this.zzc = 0;
        this.zzb = i3;
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzJ() {
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzK(byte b) throws IOException {
        try {
            byte[] bArr = this.zza;
            int i2 = this.zzc;
            this.zzc = i2 + 1;
            bArr[i2] = b;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzL(int i2, boolean z) throws IOException {
        zzu(i2 << 3);
        zzK(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzM(int i2, zzud zzudVar) throws IOException {
        zzu((i2 << 3) | 2);
        zzu(zzudVar.zzd());
        zzudVar.zzh(this);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq, com.google.android.gms.internal.gtm.zztt
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zze(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    public final void zze(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.zza, this.zzc, i3);
            this.zzc += i3;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), Integer.valueOf(i3)), e2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzh(int i2, int i3) throws IOException {
        zzu((i2 << 3) | 5);
        zzi(i3);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzi(int i2) throws IOException {
        try {
            byte[] bArr = this.zza;
            int i3 = this.zzc;
            int i4 = i3 + 1;
            this.zzc = i4;
            bArr[i3] = (byte) (i2 & 255);
            int i5 = i3 + 2;
            this.zzc = i5;
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            int i6 = i3 + 3;
            this.zzc = i6;
            bArr[i5] = (byte) ((i2 >> 16) & 255);
            this.zzc = i3 + 4;
            bArr[i6] = (byte) ((i2 >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzj(int i2, long j2) throws IOException {
        zzu((i2 << 3) | 1);
        zzk(j2);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzk(long j2) throws IOException {
        try {
            byte[] bArr = this.zza;
            int i2 = this.zzc;
            int i3 = i2 + 1;
            this.zzc = i3;
            bArr[i2] = (byte) (((int) j2) & 255);
            int i4 = i2 + 2;
            this.zzc = i4;
            bArr[i3] = (byte) (((int) (j2 >> 8)) & 255);
            int i5 = i2 + 3;
            this.zzc = i5;
            bArr[i4] = (byte) (((int) (j2 >> 16)) & 255);
            int i6 = i2 + 4;
            this.zzc = i6;
            bArr[i5] = (byte) (((int) (j2 >> 24)) & 255);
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
        } catch (IndexOutOfBoundsException e2) {
            throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzl(int i2, int i3) throws IOException {
        zzu(i2 << 3);
        zzm(i3);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzm(int i2) throws IOException {
        if (i2 >= 0) {
            zzu(i2);
        } else {
            zzw(i2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzn(int i2, zzzg zzzgVar, zzzt zzztVar) throws IOException {
        zzu((i2 << 3) | 2);
        zzu(((zztl) zzzgVar).zzQ(zzztVar));
        zzztVar.zzm(zzzgVar, this.zze);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzo(int i2, zzzg zzzgVar) throws IOException {
        zzu(11);
        zzt(2, i2);
        zzu(26);
        zzu(zzzgVar.zzX());
        zzzgVar.zzaw(this);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzp(int i2, zzud zzudVar) throws IOException {
        zzu(11);
        zzt(2, i2);
        zzM(3, zzudVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzq(int i2, String str) throws IOException {
        zzu((i2 << 3) | 2);
        zzr(str);
    }

    public final void zzr(String str) throws IOException {
        int i2 = this.zzc;
        try {
            int iZzD = zzuq.zzD(str.length() * 3);
            int iZzD2 = zzuq.zzD(str.length());
            if (iZzD2 != iZzD) {
                zzu(zzaaz.zzc(str));
                byte[] bArr = this.zza;
                int i3 = this.zzc;
                this.zzc = zzaaz.zzb(str, bArr, i3, this.zzb - i3);
                return;
            }
            int i4 = i2 + iZzD2;
            this.zzc = i4;
            int iZzb = zzaaz.zzb(str, this.zza, i4, this.zzb - i4);
            this.zzc = i2;
            zzu((iZzb - i2) - iZzD2);
            this.zzc = iZzb;
        } catch (zzaay e2) {
            this.zzc = i2;
            zzF(str, e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzun(e3);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzs(int i2, int i3) throws IOException {
        zzu((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzt(int i2, int i3) throws IOException {
        zzu(i2 << 3);
        zzu(i3);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzu(int i2) throws IOException {
        while (true) {
            int i3 = i2 & (-128);
            byte[] bArr = this.zza;
            if (i3 == 0) {
                int i4 = this.zzc;
                this.zzc = i4 + 1;
                bArr[i4] = (byte) i2;
                return;
            } else {
                try {
                    int i5 = this.zzc;
                    this.zzc = i5 + 1;
                    bArr[i5] = (byte) ((i2 & 127) | 128);
                    i2 >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
                }
            }
            throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzv(int i2, long j2) throws IOException {
        zzu(i2 << 3);
        zzw(j2);
    }

    @Override // com.google.android.gms.internal.gtm.zzuq
    public final void zzw(long j2) throws IOException {
        if (!zzuq.zzb || this.zzb - this.zzc < 10) {
            while (true) {
                long j3 = j2 & (-128);
                byte[] bArr = this.zza;
                if (j3 == 0) {
                    int i2 = this.zzc;
                    this.zzc = i2 + 1;
                    bArr[i2] = (byte) j2;
                    return;
                } else {
                    try {
                        int i3 = this.zzc;
                        this.zzc = i3 + 1;
                        bArr[i3] = (byte) ((((int) j2) & 127) | 128);
                        j2 >>>= 7;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
                    }
                }
                throw new zzun(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzc), Integer.valueOf(this.zzb), 1), e2);
            }
        }
        while (true) {
            long j4 = j2 & (-128);
            int i4 = (int) j2;
            byte[] bArr2 = this.zza;
            if (j4 == 0) {
                int i5 = this.zzc;
                this.zzc = i5 + 1;
                zzaau.zzn(bArr2, i5, (byte) i4);
                return;
            } else {
                int i6 = this.zzc;
                this.zzc = i6 + 1;
                zzaau.zzn(bArr2, i6, (byte) ((i4 & 127) | 128));
                j2 >>>= 7;
            }
        }
    }
}
