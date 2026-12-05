package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxm extends zzgxq {
    private final Iterable zza;
    private final Iterator zzf;
    private ByteBuffer zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;

    public /* synthetic */ zzgxm(Iterable iterable, int i2, boolean z, zzgxp zzgxpVar) {
        super(null);
        this.zzj = Integer.MAX_VALUE;
        this.zzh = i2;
        this.zza = iterable;
        this.zzf = iterable.iterator();
        this.zzl = 0;
        if (i2 != 0) {
            zzM();
            return;
        }
        this.zzg = zzgzf.zzc;
        this.zzm = 0L;
        this.zzn = 0L;
        this.zzo = 0L;
    }

    private final int zzI() {
        return (int) ((((long) (this.zzh - this.zzl)) - this.zzm) + this.zzn);
    }

    private final void zzJ() throws zzgzh {
        if (this.zzf.hasNext()) {
            zzM();
        } else {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final void zzK(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 > zzI()) {
            if (i3 <= 0) {
                return;
            }
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        int i4 = i3;
        while (i4 > 0) {
            if (this.zzo - this.zzm == 0) {
                zzJ();
            }
            int iMin = Math.min(i4, (int) (this.zzo - this.zzm));
            long j2 = iMin;
            zzhbp.zzo(this.zzm, bArr, i3 - i4, j2);
            i4 -= iMin;
            this.zzm += j2;
        }
    }

    private final void zzL() {
        int i2 = this.zzh + this.zzi;
        this.zzh = i2;
        int i3 = this.zzj;
        if (i2 <= i3) {
            this.zzi = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zzi = i4;
        this.zzh = i2 - i4;
    }

    private final void zzM() {
        ByteBuffer byteBuffer = (ByteBuffer) this.zzf.next();
        this.zzg = byteBuffer;
        this.zzl += (int) (this.zzm - this.zzn);
        long jPosition = byteBuffer.position();
        this.zzm = jPosition;
        this.zzn = jPosition;
        this.zzo = this.zzg.limit();
        long jZze = zzhbp.zze(this.zzg);
        this.zzm += jZze;
        this.zzn += jZze;
        this.zzo += jZze;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final boolean zzA() throws IOException {
        return (((long) this.zzl) + this.zzm) - this.zzn == ((long) this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final boolean zzB() throws IOException {
        return zzr() != 0;
    }

    public final long zzC() throws IOException {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            byte bZzh = zzh();
            j2 |= ((long) (bZzh & 127)) << i2;
            if ((bZzh & 128) == 0) {
                return j2;
            }
        }
        d.g("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzc() {
        return (int) ((((long) this.zzl) + this.zzm) - this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzd(int i2) throws zzgzh {
        if (i2 < 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int iZzc = i2 + zzc();
        int i3 = this.zzj;
        if (iZzc > i3) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.zzj = iZzc;
        zzL();
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zze() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzf() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzg() throws IOException {
        return zzp();
    }

    public final byte zzh() throws IOException {
        if (this.zzo - this.zzm == 0) {
            zzJ();
        }
        long j2 = this.zzm;
        this.zzm = 1 + j2;
        return zzhbp.zza(j2);
    }

    public final int zzi() throws IOException {
        long j2 = this.zzo;
        long j3 = this.zzm;
        if (j2 - j3 < 4) {
            int iZzh = zzh() & 255;
            int iZzh2 = (zzh() & 255) << 8;
            return ((zzh() & 255) << 24) | iZzh | iZzh2 | ((zzh() & 255) << 16);
        }
        this.zzm = 4 + j3;
        int iZza = zzhbp.zza(j3) & 255;
        int iZza2 = (zzhbp.zza(1 + j3) & 255) << 8;
        return iZza | iZza2 | ((zzhbp.zza(2 + j3) & 255) << 16) | ((zzhbp.zza(j3 + 3) & 255) << 24);
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzj() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzk() throws IOException {
        return zzgxq.zzD(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzk = 0;
            return 0;
        }
        int iZzp = zzp();
        this.zzk = iZzp;
        if ((iZzp >>> 3) != 0) {
            return iZzp;
        }
        d.g("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzm() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzn() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzo() throws IOException {
        return zzr();
    }

    public final int zzp() throws IOException {
        int i2;
        long j2 = this.zzm;
        if (this.zzo != j2) {
            long j3 = j2 + 1;
            byte bZza = zzhbp.zza(j2);
            if (bZza >= 0) {
                this.zzm++;
                return bZza;
            }
            if (this.zzo - this.zzm >= 10) {
                long j4 = 2 + j2;
                int iZza = (zzhbp.zza(j3) << 7) ^ bZza;
                if (iZza < 0) {
                    i2 = iZza ^ (-128);
                } else {
                    long j5 = 3 + j2;
                    int iZza2 = (zzhbp.zza(j4) << 14) ^ iZza;
                    if (iZza2 >= 0) {
                        i2 = iZza2 ^ 16256;
                    } else {
                        long j6 = 4 + j2;
                        int iZza3 = iZza2 ^ (zzhbp.zza(j5) << 21);
                        if (iZza3 < 0) {
                            i2 = (-2080896) ^ iZza3;
                        } else {
                            j5 = 5 + j2;
                            byte bZza2 = zzhbp.zza(j6);
                            int i3 = (iZza3 ^ (bZza2 << 28)) ^ 266354560;
                            if (bZza2 < 0) {
                                j6 = 6 + j2;
                                if (zzhbp.zza(j5) < 0) {
                                    j5 = 7 + j2;
                                    if (zzhbp.zza(j6) < 0) {
                                        j6 = 8 + j2;
                                        if (zzhbp.zza(j5) < 0) {
                                            j5 = 9 + j2;
                                            if (zzhbp.zza(j6) < 0) {
                                                long j7 = j2 + 10;
                                                if (zzhbp.zza(j5) >= 0) {
                                                    i2 = i3;
                                                    j4 = j7;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i3;
                            }
                            i2 = i3;
                        }
                        j4 = j6;
                    }
                    j4 = j5;
                }
                this.zzm = j4;
                return i2;
            }
        }
        return (int) zzC();
    }

    public final long zzq() throws IOException {
        long j2 = this.zzo;
        long j3 = this.zzm;
        if (j2 - j3 < 8) {
            long jZzh = ((long) zzh()) & 255;
            long jZzh2 = (((long) zzh()) & 255) << 8;
            long jZzh3 = (((long) zzh()) & 255) << 16;
            long jZzh4 = (((long) zzh()) & 255) << 24;
            long jZzh5 = (((long) zzh()) & 255) << 32;
            long jZzh6 = (((long) zzh()) & 255) << 40;
            return ((((long) zzh()) & 255) << 56) | jZzh | jZzh2 | jZzh3 | jZzh4 | jZzh5 | jZzh6 | ((((long) zzh()) & 255) << 48);
        }
        this.zzm = 8 + j3;
        long jZza = ((long) zzhbp.zza(j3)) & 255;
        long jZza2 = (((long) zzhbp.zza(1 + j3)) & 255) << 8;
        long jZza3 = (((long) zzhbp.zza(2 + j3)) & 255) << 16;
        long jZza4 = (((long) zzhbp.zza(3 + j3)) & 255) << 24;
        long jZza5 = (((long) zzhbp.zza(j3 + 4)) & 255) << 32;
        long jZza6 = (((long) zzhbp.zza(j3 + 5)) & 255) << 40;
        return jZza | jZza2 | jZza3 | jZza4 | jZza5 | jZza6 | ((((long) zzhbp.zza(6 + j3)) & 255) << 48) | ((((long) zzhbp.zza(j3 + 7)) & 255) << 56);
    }

    public final long zzr() throws IOException {
        long j2;
        long j3;
        long j4 = this.zzm;
        if (this.zzo != j4) {
            long j5 = j4 + 1;
            byte bZza = zzhbp.zza(j4);
            if (bZza >= 0) {
                this.zzm++;
                return bZza;
            }
            if (this.zzo - this.zzm >= 10) {
                long j6 = 2 + j4;
                int iZza = (zzhbp.zza(j5) << 7) ^ bZza;
                if (iZza < 0) {
                    j2 = iZza ^ (-128);
                } else {
                    long j7 = 3 + j4;
                    int iZza2 = (zzhbp.zza(j6) << 14) ^ iZza;
                    if (iZza2 >= 0) {
                        j2 = iZza2 ^ 16256;
                    } else {
                        long j8 = 4 + j4;
                        int iZza3 = iZza2 ^ (zzhbp.zza(j7) << 21);
                        if (iZza3 < 0) {
                            j2 = (-2080896) ^ iZza3;
                            j6 = j8;
                        } else {
                            j7 = 5 + j4;
                            long jZza = (((long) zzhbp.zza(j8)) << 28) ^ ((long) iZza3);
                            if (jZza >= 0) {
                                j2 = 266354560 ^ jZza;
                            } else {
                                long j9 = 6 + j4;
                                long jZza2 = jZza ^ (((long) zzhbp.zza(j7)) << 35);
                                if (jZza2 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    long j10 = 7 + j4;
                                    long jZza3 = jZza2 ^ (((long) zzhbp.zza(j9)) << 42);
                                    if (jZza3 >= 0) {
                                        j2 = 4363953127296L ^ jZza3;
                                    } else {
                                        j9 = 8 + j4;
                                        jZza2 = jZza3 ^ (((long) zzhbp.zza(j10)) << 49);
                                        if (jZza2 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            j10 = 9 + j4;
                                            long jZza4 = (jZza2 ^ (((long) zzhbp.zza(j9)) << 56)) ^ 71499008037633920L;
                                            if (jZza4 < 0) {
                                                long j11 = j4 + 10;
                                                if (zzhbp.zza(j10) >= 0) {
                                                    j6 = j11;
                                                    j2 = jZza4;
                                                }
                                            } else {
                                                j2 = jZza4;
                                            }
                                        }
                                    }
                                    j6 = j10;
                                }
                                j2 = j3 ^ jZza2;
                                j6 = j9;
                            }
                        }
                    }
                    j6 = j7;
                }
                this.zzm = j6;
                return j2;
            }
        }
        return zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzs() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzt() throws IOException {
        return zzgxq.zzF(zzr());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzu() throws IOException {
        return zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final zzgxk zzv() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j2 = this.zzo;
            long j3 = this.zzm;
            long j4 = iZzp;
            if (j4 <= j2 - j3) {
                byte[] bArr = new byte[iZzp];
                zzhbp.zzo(j3, bArr, 0L, j4);
                this.zzm += j4;
                zzgxk zzgxkVar = zzgxk.zzb;
                return new zzgxh(bArr);
            }
        }
        if (iZzp > 0 && iZzp <= zzI()) {
            byte[] bArr2 = new byte[iZzp];
            zzK(bArr2, 0, iZzp);
            zzgxk zzgxkVar2 = zzgxk.zzb;
            return new zzgxh(bArr2);
        }
        if (iZzp == 0) {
            return zzgxk.zzb;
        }
        if (iZzp < 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final String zzw() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j2 = this.zzo;
            long j3 = this.zzm;
            long j4 = iZzp;
            if (j4 <= j2 - j3) {
                byte[] bArr = new byte[iZzp];
                zzhbp.zzo(j3, bArr, 0L, j4);
                String str = new String(bArr, zzgzf.zza);
                this.zzm += j4;
                return str;
            }
        }
        if (iZzp > 0 && iZzp <= zzI()) {
            byte[] bArr2 = new byte[iZzp];
            zzK(bArr2, 0, iZzp);
            return new String(bArr2, zzgzf.zza);
        }
        if (iZzp == 0) {
            return "";
        }
        if (iZzp < 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final String zzx() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j2 = this.zzo;
            long j3 = this.zzm;
            long j4 = iZzp;
            if (j4 <= j2 - j3) {
                String strZzg = zzhbu.zzg(this.zzg, (int) (j3 - this.zzn), iZzp);
                this.zzm += j4;
                return strZzg;
            }
        }
        if (iZzp >= 0 && iZzp <= zzI()) {
            byte[] bArr = new byte[iZzp];
            zzK(bArr, 0, iZzp);
            return zzhbu.zzh(bArr, 0, iZzp);
        }
        if (iZzp == 0) {
            return "";
        }
        if (iZzp <= 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final void zzy(int i2) throws zzgzh {
        if (this.zzk == i2) {
            return;
        }
        d.g("Protocol message end-group tag did not match expected tag.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final void zzz(int i2) {
        this.zzj = i2;
        zzL();
    }
}
