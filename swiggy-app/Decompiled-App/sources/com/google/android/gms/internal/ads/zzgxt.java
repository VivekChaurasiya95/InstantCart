package com.google.android.gms.internal.ads;

import com.google.gson.internal.c;
import defpackage.w;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxt extends zzgxx {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    public zzgxt(byte[] bArr, int i2, int i3) {
        super(null);
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            Locale locale = Locale.US;
            c.t(w.g(length, i3, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.zza = bArr;
        this.zzc = 0;
        this.zzb = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzK() {
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzL(byte b) throws IOException {
        int i2 = this.zzc;
        try {
            int i3 = i2 + 1;
            try {
                this.zza[i2] = b;
                this.zzc = i3;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
                i2 = i3;
                throw new zzgxu(i2, this.zzb, 1, e);
            }
        } catch (IndexOutOfBoundsException e3) {
            e = e3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzM(int i2, boolean z) throws IOException {
        zzu(i2 << 3);
        zzL(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzN(int i2, zzgxk zzgxkVar) throws IOException {
        zzu((i2 << 3) | 2);
        zzu(zzgxkVar.zzd());
        zzgxkVar.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx, com.google.android.gms.internal.ads.zzgxb
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zze(bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    public final void zze(byte[] bArr, int i2, int i3) throws IOException {
        try {
            System.arraycopy(bArr, i2, this.zza, this.zzc, i3);
            this.zzc += i3;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgxu(this.zzc, this.zzb, i3, e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzh(int i2, int i3) throws IOException {
        zzu((i2 << 3) | 5);
        zzi(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzi(int i2) throws IOException {
        int i3 = this.zzc;
        try {
            byte[] bArr = this.zza;
            bArr[i3] = (byte) i2;
            bArr[i3 + 1] = (byte) (i2 >> 8);
            bArr[i3 + 2] = (byte) (i2 >> 16);
            bArr[i3 + 3] = (byte) (i2 >> 24);
            this.zzc = i3 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgxu(i3, this.zzb, 4, e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzj(int i2, long j2) throws IOException {
        zzu((i2 << 3) | 1);
        zzk(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzk(long j2) throws IOException {
        int i2 = this.zzc;
        try {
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
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgxu(i2, this.zzb, 8, e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzl(int i2, int i3) throws IOException {
        zzu(i2 << 3);
        zzm(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzm(int i2) throws IOException {
        if (i2 >= 0) {
            zzu(i2);
        } else {
            zzw(i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzn(int i2, zzhad zzhadVar, zzhaw zzhawVar) throws IOException {
        zzu((i2 << 3) | 2);
        zzu(((zzgwt) zzhadVar).zzaM(zzhawVar));
        zzhawVar.zzj(zzhadVar, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzo(int i2, zzhad zzhadVar) throws IOException {
        zzu(11);
        zzt(2, i2);
        zzu(26);
        zzu(zzhadVar.zzaY());
        zzhadVar.zzcZ(this);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzp(int i2, zzgxk zzgxkVar) throws IOException {
        zzu(11);
        zzt(2, i2);
        zzN(3, zzgxkVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzq(int i2, String str) throws IOException {
        zzu((i2 << 3) | 2);
        zzr(str);
    }

    public final void zzr(String str) throws IOException {
        int i2 = this.zzc;
        try {
            int iZzD = zzgxx.zzD(str.length() * 3);
            int iZzD2 = zzgxx.zzD(str.length());
            if (iZzD2 != iZzD) {
                zzu(zzhbu.zze(str));
                byte[] bArr = this.zza;
                int i3 = this.zzc;
                this.zzc = zzhbu.zzd(str, bArr, i3, this.zzb - i3);
                return;
            }
            int i4 = i2 + iZzD2;
            this.zzc = i4;
            int iZzd = zzhbu.zzd(str, this.zza, i4, this.zzb - i4);
            this.zzc = i2;
            zzu((iZzd - i2) - iZzD2);
            this.zzc = iZzd;
        } catch (zzhbt e2) {
            this.zzc = i2;
            zzG(str, e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgxu(e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzs(int i2, int i3) throws IOException {
        zzu((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzt(int i2, int i3) throws IOException {
        zzu(i2 << 3);
        zzu(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzu(int i2) throws IOException {
        int i3;
        int i4 = this.zzc;
        while (true) {
            int i5 = i2 & (-128);
            byte[] bArr = this.zza;
            if (i5 == 0) {
                i3 = i4 + 1;
                bArr[i4] = (byte) i2;
                this.zzc = i3;
                return;
            } else {
                i3 = i4 + 1;
                try {
                    bArr[i4] = (byte) (i2 | 128);
                    i2 >>>= 7;
                    i4 = i3;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzgxu(i3, this.zzb, 1, e2);
                }
            }
            throw new zzgxu(i3, this.zzb, 1, e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzv(int i2, long j2) throws IOException {
        zzu(i2 << 3);
        zzw(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzw(long j2) throws IOException {
        byte[] bArr;
        int i2;
        byte[] bArr2;
        int i3 = this.zzc;
        if (!zzgxx.zzb || this.zzb - i3 < 10) {
            while (true) {
                long j3 = j2 & (-128);
                bArr = this.zza;
                if (j3 == 0) {
                    break;
                }
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (((int) j2) | 128);
                    j2 >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzgxu(i2, this.zzb, 1, e2);
                }
                throw new zzgxu(i2, this.zzb, 1, e2);
            }
            i2 = i3 + 1;
            bArr[i3] = (byte) j2;
        } else {
            while (true) {
                long j4 = j2 & (-128);
                bArr2 = this.zza;
                if (j4 == 0) {
                    break;
                }
                zzhbp.zzq(bArr2, i3, (byte) (((int) j2) | 128));
                j2 >>>= 7;
                i3++;
            }
            i2 = i3 + 1;
            zzhbp.zzq(bArr2, i3, (byte) j2);
        }
        this.zzc = i2;
    }
}
