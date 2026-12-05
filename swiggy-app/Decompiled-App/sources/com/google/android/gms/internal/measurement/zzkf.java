package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class zzkf extends zzkg {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    private zzkf(byte[] bArr, int i2, int i3, boolean z) {
        super();
        this.zzj = Integer.MAX_VALUE;
        this.zzd = bArr;
        this.zze = i3 + i2;
        this.zzg = i2;
        this.zzh = i2;
    }

    private final void zzaa() {
        int i2 = this.zze + this.zzf;
        this.zze = i2;
        int i3 = i2 - this.zzh;
        int i4 = this.zzj;
        if (i3 <= i4) {
            this.zzf = 0;
            return;
        }
        int i5 = i3 - i4;
        this.zzf = i5;
        this.zze = i2 - i5;
    }

    private final void zzf(int i2) throws IOException {
        if (i2 >= 0) {
            int i3 = this.zze;
            int i4 = this.zzg;
            if (i2 <= i3 - i4) {
                this.zzg = i4 + i2;
                return;
            }
        }
        if (i2 >= 0) {
            throw zzlk.zzi();
        }
        throw zzlk.zzf();
    }

    private final byte zzv() throws IOException {
        int i2 = this.zzg;
        if (i2 == this.zze) {
            throw zzlk.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i2 + 1;
        return bArr[i2];
    }

    private final int zzw() throws IOException {
        int i2 = this.zzg;
        if (this.zze - i2 < 4) {
            throw zzlk.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i2 + 4;
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24);
    }

    private final int zzx() throws IOException {
        int i2;
        int i3 = this.zzg;
        int i4 = this.zze;
        if (i4 != i3) {
            byte[] bArr = this.zzd;
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b >= 0) {
                this.zzg = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 < 0) {
                    i2 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i2 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i2 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b2 = bArr[i10];
                            int i12 = (i11 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i2 = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i12;
                            }
                            i2 = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.zzg = i6;
                return i2;
            }
        }
        return (int) zzm();
    }

    private final long zzy() throws IOException {
        int i2 = this.zzg;
        if (this.zze - i2 < 8) {
            throw zzlk.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i2 + 8;
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    private final long zzz() throws IOException {
        long j2;
        long j3;
        long j4;
        int i2 = this.zzg;
        int i3 = this.zze;
        if (i3 != i2) {
            byte[] bArr = this.zzd;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzg = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    j2 = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j2 = i8 ^ 16256;
                        i5 = i7;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            long j5 = (-2080896) ^ i10;
                            i5 = i9;
                            j2 = j5;
                        } else {
                            long j6 = i10;
                            i5 = i2 + 5;
                            long j7 = j6 ^ (((long) bArr[i9]) << 28);
                            if (j7 >= 0) {
                                j4 = 266354560;
                            } else {
                                int i11 = i2 + 6;
                                long j8 = j7 ^ (((long) bArr[i5]) << 35);
                                if (j8 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i5 = i2 + 7;
                                    j7 = j8 ^ (((long) bArr[i11]) << 42);
                                    if (j7 >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        i11 = i2 + 8;
                                        j8 = j7 ^ (((long) bArr[i5]) << 49);
                                        if (j8 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i5 = i2 + 9;
                                            long j9 = (j8 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j9 < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i5] >= 0) {
                                                    i5 = i12;
                                                }
                                            }
                                            j2 = j9;
                                        }
                                    }
                                }
                                j2 = j8 ^ j3;
                                i5 = i11;
                            }
                            j2 = j7 ^ j4;
                        }
                    }
                }
                this.zzg = i5;
                return j2;
            }
        }
        return zzm();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zza(int i2) throws zzlk {
        if (i2 < 0) {
            throw zzlk.zzf();
        }
        int iZzc = i2 + zzc();
        if (iZzc < 0) {
            throw zzlk.zzg();
        }
        int i3 = this.zzj;
        if (iZzc > i3) {
            throw zzlk.zzi();
        }
        this.zzj = iZzc;
        zzaa();
        return i3;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final void zzb(int i2) throws zzlk {
        if (this.zzi != i2) {
            throw zzlk.zzb();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final boolean zzd(int i2) throws IOException {
        int iZzi;
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 == 0) {
            if (this.zze - this.zzg < 10) {
                while (i4 < 10) {
                    if (zzv() < 0) {
                        i4++;
                    }
                }
                throw zzlk.zze();
            }
            while (i4 < 10) {
                byte[] bArr = this.zzd;
                int i5 = this.zzg;
                this.zzg = i5 + 1;
                if (bArr[i5] < 0) {
                    i4++;
                }
            }
            throw zzlk.zze();
            return true;
        }
        if (i3 == 1) {
            zzf(8);
            return true;
        }
        if (i3 == 2) {
            zzf(zzx());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw zzlk.zza();
            }
            zzf(4);
            return true;
        }
        do {
            iZzi = zzi();
            if (iZzi == 0) {
                break;
            }
        } while (zzd(iZzi));
        zzb(((i2 >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zze() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zzg() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zzh() throws IOException {
        return zzkg.zze(zzx());
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zzi() throws IOException {
        if (zzt()) {
            this.zzi = 0;
            return 0;
        }
        int iZzx = zzx();
        this.zzi = iZzx;
        if ((iZzx >>> 3) != 0) {
            return iZzx;
        }
        throw zzlk.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zzj() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final long zzk() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final long zzl() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final long zzm() throws IOException {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte bZzv = zzv();
            j2 |= ((long) (bZzv & 127)) << i2;
            if ((bZzv & 128) == 0) {
                return j2;
            }
        }
        throw zzlk.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final long zzn() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final long zzo() throws IOException {
        return zzkg.zza(zzz());
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final long zzp() throws IOException {
        return zzz();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    @Override // com.google.android.gms.internal.measurement.zzkg
    public final zzjs zzq() throws IOException {
        byte[] bArrCopyOfRange;
        int iZzx = zzx();
        if (iZzx > 0) {
            int i2 = this.zze;
            int i3 = this.zzg;
            if (iZzx <= i2 - i3) {
                zzjs zzjsVarZza = zzjs.zza(this.zzd, i3, iZzx);
                this.zzg += iZzx;
                return zzjsVarZza;
            }
        }
        if (iZzx == 0) {
            return zzjs.zza;
        }
        if (iZzx > 0) {
            int i4 = this.zze;
            int i5 = this.zzg;
            if (iZzx <= i4 - i5) {
                int i6 = iZzx + i5;
                this.zzg = i6;
                bArrCopyOfRange = Arrays.copyOfRange(this.zzd, i5, i6);
            } else {
                if (iZzx <= 0) {
                    throw zzlk.zzi();
                }
                if (iZzx == 0) {
                    throw zzlk.zzf();
                }
                bArrCopyOfRange = zzle.zzb;
            }
        } else {
            if (iZzx <= 0) {
                throw zzlk.zzi();
            }
            if (iZzx == 0) {
                throw zzlk.zzf();
            }
            bArrCopyOfRange = zzle.zzb;
        }
        return zzjs.zzb(bArrCopyOfRange);
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final String zzr() throws IOException {
        int iZzx = zzx();
        if (iZzx > 0) {
            int i2 = this.zze;
            int i3 = this.zzg;
            if (iZzx <= i2 - i3) {
                String str = new String(this.zzd, i3, iZzx, zzle.zza);
                this.zzg += iZzx;
                return str;
            }
        }
        if (iZzx == 0) {
            return "";
        }
        if (iZzx < 0) {
            throw zzlk.zzf();
        }
        throw zzlk.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final String zzs() throws IOException {
        int iZzx = zzx();
        if (iZzx > 0) {
            int i2 = this.zze;
            int i3 = this.zzg;
            if (iZzx <= i2 - i3) {
                String strZzb = zzoc.zzb(this.zzd, i3, iZzx);
                this.zzg += iZzx;
                return strZzb;
            }
        }
        if (iZzx == 0) {
            return "";
        }
        if (iZzx <= 0) {
            throw zzlk.zzf();
        }
        throw zzlk.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final boolean zzt() throws IOException {
        return this.zzg == this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final boolean zzu() throws IOException {
        return zzz() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final void zzc(int i2) {
        this.zzj = i2;
        zzaa();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzw());
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zzf() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    public final int zzd() throws IOException {
        return zzx();
    }
}
