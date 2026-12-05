package com.google.android.gms.internal.ads;

import com.google.gson.internal.c;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxv extends zzgxs {
    private final OutputStream zzg;

    public zzgxv(OutputStream outputStream, int i2) {
        super(i2);
        if (outputStream != null) {
            this.zzg = outputStream;
        } else {
            c.s("out");
            throw null;
        }
    }

    private final void zzI() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    private final void zzJ(int i2) throws IOException {
        if (this.zzb - this.zzc < i2) {
            zzI();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzK() throws IOException {
        if (this.zzc > 0) {
            zzI();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzL(byte b) throws IOException {
        if (this.zzc == this.zzb) {
            zzI();
        }
        zzc(b);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzM(int i2, boolean z) throws IOException {
        zzJ(11);
        zzf(i2 << 3);
        zzc(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzN(int i2, zzgxk zzgxkVar) throws IOException {
        zzu((i2 << 3) | 2);
        zzu(zzgxkVar.zzd());
        zzgxkVar.zzo(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx, com.google.android.gms.internal.ads.zzgxb
    public final void zza(byte[] bArr, int i2, int i3) throws IOException {
        zzr(bArr, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzh(int i2, int i3) throws IOException {
        zzJ(14);
        zzf((i2 << 3) | 5);
        zzd(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzi(int i2) throws IOException {
        zzJ(4);
        zzd(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzj(int i2, long j2) throws IOException {
        zzJ(18);
        zzf((i2 << 3) | 1);
        zze(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzk(long j2) throws IOException {
        zzJ(8);
        zze(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzl(int i2, int i3) throws IOException {
        zzJ(20);
        zzf(i2 << 3);
        if (i3 >= 0) {
            zzf(i3);
        } else {
            zzg(i3);
        }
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
        zzx(str);
    }

    public final void zzr(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.zzb;
        int i5 = this.zzc;
        int i6 = i4 - i5;
        byte[] bArr2 = this.zza;
        if (i6 >= i3) {
            System.arraycopy(bArr, i2, bArr2, i5, i3);
            this.zzc += i3;
            this.zzd += i3;
            return;
        }
        System.arraycopy(bArr, i2, bArr2, i5, i6);
        int i7 = i2 + i6;
        this.zzc = i4;
        this.zzd += i6;
        zzI();
        int i8 = i3 - i6;
        if (i8 <= i4) {
            System.arraycopy(bArr, i7, bArr2, 0, i8);
            this.zzc = i8;
        } else {
            this.zzg.write(bArr, i7, i8);
        }
        this.zzd += i8;
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzs(int i2, int i3) throws IOException {
        zzu((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzt(int i2, int i3) throws IOException {
        zzJ(20);
        zzf(i2 << 3);
        zzf(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzu(int i2) throws IOException {
        zzJ(5);
        zzf(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzv(int i2, long j2) throws IOException {
        zzJ(20);
        zzf(i2 << 3);
        zzg(j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxx
    public final void zzw(long j2) throws IOException {
        zzJ(10);
        zzg(j2);
    }

    public final void zzx(String str) throws IOException {
        int iZze;
        try {
            int length = str.length() * 3;
            int iZzD = zzgxx.zzD(length);
            int i2 = iZzD + length;
            int i3 = this.zzb;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iZzd = zzhbu.zzd(str, bArr, 0, length);
                zzu(iZzd);
                zzr(bArr, 0, iZzd);
                return;
            }
            if (i2 > i3 - this.zzc) {
                zzI();
            }
            int iZzD2 = zzgxx.zzD(str.length());
            int i4 = this.zzc;
            try {
                try {
                    if (iZzD2 == iZzD) {
                        int i5 = i4 + iZzD2;
                        this.zzc = i5;
                        int iZzd2 = zzhbu.zzd(str, this.zza, i5, i3 - i5);
                        this.zzc = i4;
                        iZze = (iZzd2 - i4) - iZzD2;
                        zzf(iZze);
                        this.zzc = iZzd2;
                    } else {
                        iZze = zzhbu.zze(str);
                        zzf(iZze);
                        this.zzc = zzhbu.zzd(str, this.zza, this.zzc, iZze);
                    }
                    this.zzd += iZze;
                } catch (zzhbt e2) {
                    this.zzd -= this.zzc - i4;
                    this.zzc = i4;
                    throw e2;
                }
            } catch (ArrayIndexOutOfBoundsException e3) {
                throw new zzgxu(e3);
            }
        } catch (zzhbt e4) {
            zzG(str, e4);
        }
    }
}
