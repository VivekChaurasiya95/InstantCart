package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class zzgxo extends zzgxq {
    public static final /* synthetic */ int zza = 0;
    private final ByteBuffer zzf;
    private final long zzg;
    private long zzh;
    private long zzi;
    private final long zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    public /* synthetic */ zzgxo(ByteBuffer byteBuffer, boolean z, zzgxp zzgxpVar) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        this.zzf = byteBuffer.duplicate();
        long jZze = zzhbp.zze(byteBuffer);
        this.zzg = jZze;
        this.zzh = ((long) byteBuffer.limit()) + jZze;
        long jPosition = jZze + ((long) byteBuffer.position());
        this.zzi = jPosition;
        this.zzj = jPosition;
    }

    private final int zzC() {
        return (int) (this.zzh - this.zzi);
    }

    private final void zzI() {
        long j2 = this.zzh + ((long) this.zzk);
        this.zzh = j2;
        int i2 = (int) (j2 - this.zzj);
        int i3 = this.zzm;
        if (i2 <= i3) {
            this.zzk = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zzk = i4;
        this.zzh = j2 - ((long) i4);
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final boolean zzA() throws IOException {
        return this.zzi == this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final boolean zzB() throws IOException {
        return zzq() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzc() {
        return (int) (this.zzi - this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzd(int i2) throws zzgzh {
        if (i2 < 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int iZzc = i2 + zzc();
        int i3 = this.zzm;
        if (iZzc > i3) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.zzm = iZzc;
        zzI();
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zze() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzf() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzg() throws IOException {
        return zzi();
    }

    public final int zzh() throws IOException {
        long j2 = this.zzi;
        if (this.zzh - j2 < 4) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.zzi = 4 + j2;
        return (zzhbp.zza(j2) & 255) | ((zzhbp.zza(1 + j2) & 255) << 8) | ((zzhbp.zza(2 + j2) & 255) << 16) | ((zzhbp.zza(j2 + 3) & 255) << 24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (com.google.android.gms.internal.ads.zzhbp.zza(r3) >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzi() throws IOException {
        int i2;
        long j2 = this.zzi;
        if (this.zzh != j2) {
            long j3 = 1 + j2;
            byte bZza = zzhbp.zza(j2);
            if (bZza >= 0) {
                this.zzi = j3;
                return bZza;
            }
            if (this.zzh - j3 >= 9) {
                long j4 = 2 + j2;
                int iZza = (zzhbp.zza(j3) << 7) ^ bZza;
                if (iZza < 0) {
                    i2 = iZza ^ (-128);
                } else {
                    long j5 = 3 + j2;
                    int iZza2 = iZza ^ (zzhbp.zza(j4) << 14);
                    if (iZza2 >= 0) {
                        i2 = iZza2 ^ 16256;
                    } else {
                        j4 = 4 + j2;
                        int iZza3 = iZza2 ^ (zzhbp.zza(j5) << 21);
                        if (iZza3 < 0) {
                            i2 = (-2080896) ^ iZza3;
                        } else {
                            j5 = 5 + j2;
                            byte bZza2 = zzhbp.zza(j4);
                            int i3 = (iZza3 ^ (bZza2 << 28)) ^ 266354560;
                            if (bZza2 < 0) {
                                j4 = 6 + j2;
                                if (zzhbp.zza(j5) < 0) {
                                    j5 = 7 + j2;
                                    if (zzhbp.zza(j4) < 0) {
                                        j4 = 8 + j2;
                                        if (zzhbp.zza(j5) < 0) {
                                            j5 = j2 + 9;
                                            if (zzhbp.zza(j4) < 0) {
                                                j4 = 10 + j2;
                                            }
                                        }
                                    }
                                }
                                i2 = i3;
                            }
                            i2 = i3;
                        }
                    }
                    j4 = j5;
                }
                this.zzi = j4;
                return i2;
            }
        }
        return (int) zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzj() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzk() throws IOException {
        return zzgxq.zzD(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzl = 0;
            return 0;
        }
        int iZzi = zzi();
        this.zzl = iZzi;
        if ((iZzi >>> 3) != 0) {
            return iZzi;
        }
        d.g("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final int zzm() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzn() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzo() throws IOException {
        return zzq();
    }

    public final long zzp() throws IOException {
        long j2 = this.zzi;
        if (this.zzh - j2 < 8) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        this.zzi = 8 + j2;
        long jZza = zzhbp.zza(j2);
        long jZza2 = zzhbp.zza(1 + j2);
        long jZza3 = zzhbp.zza(2 + j2);
        long jZza4 = zzhbp.zza(3 + j2);
        long jZza5 = zzhbp.zza(4 + j2);
        return ((((long) zzhbp.zza(j2 + 7)) & 255) << 56) | (jZza & 255) | ((jZza2 & 255) << 8) | ((jZza3 & 255) << 16) | ((jZza4 & 255) << 24) | ((jZza5 & 255) << 32) | ((zzhbp.zza(5 + j2) & 255) << 40) | ((zzhbp.zza(6 + j2) & 255) << 48);
    }

    public final long zzq() throws IOException {
        long j2;
        long j3;
        int i2;
        long j4 = this.zzi;
        if (this.zzh != j4) {
            long j5 = 1 + j4;
            byte bZza = zzhbp.zza(j4);
            if (bZza >= 0) {
                this.zzi = j5;
                return bZza;
            }
            if (this.zzh - j5 >= 9) {
                long j6 = 2 + j4;
                int iZza = (zzhbp.zza(j5) << 7) ^ bZza;
                if (iZza >= 0) {
                    long j7 = 3 + j4;
                    int iZza2 = iZza ^ (zzhbp.zza(j6) << 14);
                    if (iZza2 < 0) {
                        j6 = 4 + j4;
                        int iZza3 = iZza2 ^ (zzhbp.zza(j7) << 21);
                        if (iZza3 < 0) {
                            i2 = (-2080896) ^ iZza3;
                        } else {
                            j7 = 5 + j4;
                            long jZza = (((long) zzhbp.zza(j6)) << 28) ^ ((long) iZza3);
                            if (jZza >= 0) {
                                j2 = 266354560 ^ jZza;
                            } else {
                                long j8 = 6 + j4;
                                long jZza2 = (((long) zzhbp.zza(j7)) << 35) ^ jZza;
                                if (jZza2 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    j6 = j4 + 7;
                                    long jZza3 = jZza2 ^ (((long) zzhbp.zza(j8)) << 42);
                                    if (jZza3 >= 0) {
                                        j2 = 4363953127296L ^ jZza3;
                                    } else {
                                        j8 = 8 + j4;
                                        jZza2 = jZza3 ^ (((long) zzhbp.zza(j6)) << 49);
                                        if (jZza2 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            j6 = j4 + 9;
                                            long jZza4 = (jZza2 ^ (((long) zzhbp.zza(j8)) << 56)) ^ 71499008037633920L;
                                            if (jZza4 < 0) {
                                                long j9 = j4 + 10;
                                                if (zzhbp.zza(j6) >= 0) {
                                                    j6 = j9;
                                                }
                                            }
                                            j2 = jZza4;
                                        }
                                    }
                                }
                                j2 = j3 ^ jZza2;
                                j6 = j8;
                            }
                        }
                        this.zzi = j6;
                        return j2;
                    }
                    j2 = iZza2 ^ 16256;
                    j6 = j7;
                    this.zzi = j6;
                    return j2;
                }
                i2 = iZza ^ (-128);
                j2 = i2;
                this.zzi = j6;
                return j2;
            }
        }
        return zzr();
    }

    public final long zzr() throws IOException {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            long j3 = this.zzi;
            if (j3 == this.zzh) {
                d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            this.zzi = 1 + j3;
            byte bZza = zzhbp.zza(j3);
            j2 |= ((long) (bZza & 127)) << i2;
            if ((bZza & 128) == 0) {
                return j2;
            }
        }
        d.g("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzs() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzt() throws IOException {
        return zzgxq.zzF(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final long zzu() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final zzgxk zzv() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0 && iZzi <= zzC()) {
            byte[] bArr = new byte[iZzi];
            long j2 = iZzi;
            zzhbp.zzo(this.zzi, bArr, 0L, j2);
            this.zzi += j2;
            zzgxk zzgxkVar = zzgxk.zzb;
            return new zzgxh(bArr);
        }
        if (iZzi == 0) {
            return zzgxk.zzb;
        }
        if (iZzi < 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final String zzw() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0 && iZzi <= zzC()) {
            byte[] bArr = new byte[iZzi];
            long j2 = iZzi;
            zzhbp.zzo(this.zzi, bArr, 0L, j2);
            String str = new String(bArr, zzgzf.zza);
            this.zzi += j2;
            return str;
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi < 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final String zzx() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0 && iZzi <= zzC()) {
            String strZzg = zzhbu.zzg(this.zzf, (int) (this.zzi - this.zzg), iZzi);
            this.zzi += (long) iZzi;
            return strZzg;
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi <= 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final void zzy(int i2) throws zzgzh {
        if (this.zzl == i2) {
            return;
        }
        d.g("Protocol message end-group tag did not match expected tag.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxq
    public final void zzz(int i2) {
        this.zzm = i2;
        zzI();
    }
}
