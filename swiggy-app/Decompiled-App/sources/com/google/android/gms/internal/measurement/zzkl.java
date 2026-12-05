package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import defpackage.e;
import defpackage.w;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzkl extends zzjp {
    private static final Logger zzb = Logger.getLogger(zzkl.class.getName());
    private static final boolean zzc = zzny.zzc();
    zzko zza;

    public static int zzb(int i2, zzml zzmlVar) {
        return zzc(zzmlVar) + zzj(24) + zzj(2, i2) + (zzj(8) << 1);
    }

    public static int zzc(int i2, zzjs zzjsVar) {
        int iZzj = zzj(i2 << 3);
        int iZzb = zzjsVar.zzb();
        return zzj(iZzb) + iZzb + iZzj;
    }

    public static int zzd(int i2, zzjs zzjsVar) {
        return zzc(3, zzjsVar) + zzj(2, i2) + (zzj(8) << 1);
    }

    public static int zze(int i2, int i3) {
        return zzg(i3) + zzj(i2 << 3);
    }

    public static int zzf(int i2, long j2) {
        return zzg(zzi(j2)) + zzj(i2 << 3);
    }

    public static int zzg(int i2, int i3) {
        return zzg(i3) + zzj(i2 << 3);
    }

    public static int zzh(int i2, int i3) {
        return zzj(i2 << 3) + 4;
    }

    public static int zzi(int i2, int i3) {
        return zzj(zzl(i3)) + zzj(i2 << 3);
    }

    public static int zzj(int i2, int i3) {
        return zzj(i3) + zzj(i2 << 3);
    }

    private static int zzl(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b) throws IOException;

    public abstract void zza(int i2) throws IOException;

    public abstract void zza(int i2, int i3) throws IOException;

    public abstract void zza(int i2, long j2) throws IOException;

    public abstract void zza(int i2, zzjs zzjsVar) throws IOException;

    public abstract void zza(int i2, zzml zzmlVar) throws IOException;

    public abstract void zza(int i2, zzml zzmlVar, zznd zzndVar) throws IOException;

    public abstract void zza(int i2, String str) throws IOException;

    public abstract void zza(int i2, boolean z) throws IOException;

    public abstract void zza(long j2) throws IOException;

    public abstract void zza(zzjs zzjsVar) throws IOException;

    public abstract void zza(zzml zzmlVar) throws IOException;

    public abstract void zza(String str) throws IOException;

    public final void zza(String str, zzog zzogVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzogVar);
        byte[] bytes = str.getBytes(zzle.zza);
        try {
            zzc(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzb(e2);
        }
    }

    public abstract void zzb(int i2) throws IOException;

    public abstract void zzb(int i2, int i3) throws IOException;

    public abstract void zzb(int i2, long j2) throws IOException;

    public abstract void zzb(int i2, zzjs zzjsVar) throws IOException;

    public abstract void zzb(long j2) throws IOException;

    public abstract void zzb(byte[] bArr, int i2, int i3) throws IOException;

    public abstract void zzc(int i2) throws IOException;

    public abstract void zzc(int i2, int i3) throws IOException;

    public abstract void zzd(int i2, int i3) throws IOException;

    public final void zzk(int i2, int i3) throws IOException {
        zzd(i2, zzl(i3));
    }

    private zzkl() {
    }

    public final void zzk(int i2) throws IOException {
        zzc(zzl(i2));
    }

    public static class zzb extends IOException {
        public zzb(String str, Throwable th) {
            super(w.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public static int zzh(int i2) {
        return zzj(zzl(i2));
    }

    public final void zzh(int i2, long j2) throws IOException {
        zzb(i2, zzi(j2));
    }

    public final void zzh(long j2) throws IOException {
        zzb(zzi(j2));
    }

    public static int zzj(int i2) {
        return (352 - (Integer.numberOfLeadingZeros(i2) * 9)) >>> 6;
    }

    public static int zze(long j2) {
        return 8;
    }

    public static int zzg(int i2) {
        return 4;
    }

    public static int zze(int i2) {
        return 4;
    }

    public static int zzg(int i2, long j2) {
        return zzg(j2) + zzj(i2 << 3);
    }

    public static int zze(int i2, long j2) {
        return zzj(i2 << 3) + 8;
    }

    public static int zzf(int i2) {
        return zzg(i2);
    }

    public static int zzg(long j2) {
        return (640 - (Long.numberOfLeadingZeros(j2) * 9)) >>> 6;
    }

    private static long zzi(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    public static int zzf(int i2, int i3) {
        return zzj(i2 << 3) + 4;
    }

    public static int zzi(int i2) {
        return zzj(i2 << 3);
    }

    public static int zzc(long j2) {
        return 8;
    }

    public static int zzf(long j2) {
        return zzg(zzi(j2));
    }

    public static int zzc(int i2, long j2) {
        return zzj(i2 << 3) + 8;
    }

    public static int zzc(int i2, zzml zzmlVar, zznd zzndVar) {
        return zza(zzmlVar, zzndVar) + zzj(i2 << 3);
    }

    public static int zzd(int i2) {
        return zzg(i2);
    }

    public static int zzc(zzml zzmlVar) {
        int iZzcb = zzmlVar.zzcb();
        return zzj(iZzcb) + iZzcb;
    }

    public static int zzd(int i2, long j2) {
        return zzg(j2) + zzj(i2 << 3);
    }

    public static int zzd(long j2) {
        return zzg(j2);
    }

    public static int zzb(int i2, boolean z) {
        return zzj(i2 << 3) + 1;
    }

    public static int zzb(zzjs zzjsVar) {
        int iZzb = zzjsVar.zzb();
        return zzj(iZzb) + iZzb;
    }

    @Deprecated
    public static int zzb(int i2, zzml zzmlVar, zznd zzndVar) {
        return ((zzji) zzmlVar).zza(zzndVar) + (zzj(i2 << 3) << 1);
    }

    @Deprecated
    public static int zzb(zzml zzmlVar) {
        return zzmlVar.zzcb();
    }

    public static int zzb(int i2, zzlt zzltVar) {
        int iZzj = zzj(i2 << 3);
        int iZza = zzltVar.zza();
        return zzj(iZza) + iZza + iZzj;
    }

    public static int zzb(int i2, String str) {
        return zzb(str) + zzj(i2 << 3);
    }

    public static int zza(double d2) {
        return 8;
    }

    public static int zzb(String str) {
        int length;
        try {
            length = zzoc.zza(str);
        } catch (zzog unused) {
            length = str.getBytes(zzle.zza).length;
        }
        return zzj(length) + length;
    }

    public static int zza(float f2) {
        return 4;
    }

    public static int zza(boolean z) {
        return 1;
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzj(length) + length;
    }

    public static zzkl zzb(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zza(int i2, double d2) {
        return zzj(i2 << 3) + 8;
    }

    public static int zza(int i2, float f2) {
        return zzj(i2 << 3) + 4;
    }

    public final void zzb() {
        if (zza() == 0) {
            return;
        }
        e.f("Did not write as much data as expected.");
    }

    public static int zza(int i2, zzlt zzltVar) {
        return zzb(3, zzltVar) + zzj(2, i2) + (zzj(8) << 1);
    }

    public final void zzb(boolean z) throws IOException {
        zza(z ? (byte) 1 : (byte) 0);
    }

    public final void zzb(int i2, double d2) throws IOException {
        zza(i2, Double.doubleToRawLongBits(d2));
    }

    public static int zza(zzlt zzltVar) {
        int iZza = zzltVar.zza();
        return zzj(iZza) + iZza;
    }

    public final void zzb(double d2) throws IOException {
        zza(Double.doubleToRawLongBits(d2));
    }

    public final void zzb(int i2, float f2) throws IOException {
        zza(i2, Float.floatToRawIntBits(f2));
    }

    public static int zza(zzml zzmlVar, zznd zzndVar) {
        int iZza = ((zzji) zzmlVar).zza(zzndVar);
        return zzj(iZza) + iZza;
    }

    public final void zzb(float f2) throws IOException {
        zza(Float.floatToRawIntBits(f2));
    }

    public static class zza extends zzkl {
        private final byte[] zzb;
        private final int zzc;
        private int zzd;

        public zza(byte[] bArr, int i2, int i3) {
            super();
            if (bArr == null) {
                c.s("buffer");
                throw null;
            }
            if (((bArr.length - i3) | i3) < 0) {
                a.m("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i3)});
                throw null;
            }
            this.zzb = bArr;
            this.zzd = 0;
            this.zzc = i3;
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(long j2) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i2 = this.zzd;
                int i3 = i2 + 1;
                this.zzd = i3;
                bArr[i2] = (byte) j2;
                int i4 = i2 + 2;
                this.zzd = i4;
                bArr[i3] = (byte) (j2 >> 8);
                int i5 = i2 + 3;
                this.zzd = i5;
                bArr[i4] = (byte) (j2 >> 16);
                int i6 = i2 + 4;
                this.zzd = i6;
                bArr[i5] = (byte) (j2 >> 24);
                int i7 = i2 + 5;
                this.zzd = i7;
                bArr[i6] = (byte) (j2 >> 32);
                int i8 = i2 + 6;
                this.zzd = i8;
                bArr[i7] = (byte) (j2 >> 40);
                int i9 = i2 + 7;
                this.zzd = i9;
                bArr[i8] = (byte) (j2 >> 48);
                this.zzd = i2 + 8;
                bArr[i9] = (byte) (j2 >> 56);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzb(long j2) throws IOException {
            if (!zzkl.zzc || zza() < 10) {
                while (true) {
                    long j3 = j2 & (-128);
                    byte[] bArr = this.zzb;
                    if (j3 == 0) {
                        int i2 = this.zzd;
                        this.zzd = i2 + 1;
                        bArr[i2] = (byte) j2;
                        return;
                    } else {
                        try {
                            int i3 = this.zzd;
                            this.zzd = i3 + 1;
                            bArr[i3] = (byte) (((int) j2) | 128);
                            j2 >>>= 7;
                        } catch (IndexOutOfBoundsException e2) {
                            throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
                        }
                    }
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
                }
            }
            while (true) {
                long j4 = j2 & (-128);
                byte[] bArr2 = this.zzb;
                if (j4 == 0) {
                    int i4 = this.zzd;
                    this.zzd = i4 + 1;
                    zzny.zza(bArr2, i4, (byte) j2);
                    return;
                } else {
                    int i5 = this.zzd;
                    this.zzd = i5 + 1;
                    zzny.zza(bArr2, i5, (byte) (((int) j2) | 128));
                    j2 >>>= 7;
                }
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzc(int i2) throws IOException {
            while (true) {
                int i3 = i2 & (-128);
                byte[] bArr = this.zzb;
                if (i3 == 0) {
                    int i4 = this.zzd;
                    this.zzd = i4 + 1;
                    bArr[i4] = (byte) i2;
                    return;
                } else {
                    try {
                        int i5 = this.zzd;
                        this.zzd = i5 + 1;
                        bArr[i5] = (byte) (i2 | 128);
                        i2 >>>= 7;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
                    }
                }
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzd(int i2, int i3) throws IOException {
            zzc(i2, 0);
            zzc(i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzc(int i2, int i3) throws IOException {
            zzc((i2 << 3) | i3);
        }

        private final void zzc(byte[] bArr, int i2, int i3) throws IOException {
            try {
                System.arraycopy(bArr, i2, this.zzb, this.zzd, i3);
                this.zzd += i3;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), Integer.valueOf(i3)), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzb(int i2, int i3) throws IOException {
            zzc(i2, 0);
            zzb(i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzb(int i2) throws IOException {
            if (i2 >= 0) {
                zzc(i2);
            } else {
                zzb(i2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzb(int i2, zzjs zzjsVar) throws IOException {
            zzc(1, 3);
            zzd(2, i2);
            zza(3, zzjsVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(byte b) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i2 = this.zzd;
                this.zzd = i2 + 1;
                bArr[i2] = b;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2, boolean z) throws IOException {
            zzc(i2, 0);
            zza(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzb(int i2, long j2) throws IOException {
            zzc(i2, 0);
            zzb(j2);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2, zzjs zzjsVar) throws IOException {
            zzc(i2, 2);
            zza(zzjsVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zzb(byte[] bArr, int i2, int i3) throws IOException {
            zzc(i3);
            zzc(bArr, 0, i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(zzjs zzjsVar) throws IOException {
            zzc(zzjsVar.zzb());
            zzjsVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2, int i3) throws IOException {
            zzc(i2, 5);
            zza(i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i3 = this.zzd;
                int i4 = i3 + 1;
                this.zzd = i4;
                bArr[i3] = (byte) i2;
                int i5 = i3 + 2;
                this.zzd = i5;
                bArr[i4] = (byte) (i2 >> 8);
                int i6 = i3 + 3;
                this.zzd = i6;
                bArr[i5] = (byte) (i2 >> 16);
                this.zzd = i3 + 4;
                bArr[i6] = (byte) (i2 >>> 24);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2, long j2) throws IOException {
            zzc(i2, 1);
            zza(j2);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final int zza() {
            return this.zzc - this.zzd;
        }

        @Override // com.google.android.gms.internal.measurement.zzjp
        public final void zza(byte[] bArr, int i2, int i3) throws IOException {
            zzc(bArr, i2, i3);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2, zzml zzmlVar, zznd zzndVar) throws IOException {
            zzc(i2, 2);
            zzc(((zzji) zzmlVar).zza(zzndVar));
            zzndVar.zza(zzmlVar, this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(zzml zzmlVar) throws IOException {
            zzc(zzmlVar.zzcb());
            zzmlVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2, zzml zzmlVar) throws IOException {
            zzc(1, 3);
            zzd(2, i2);
            zzc(3, 2);
            zza(zzmlVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(int i2, String str) throws IOException {
            zzc(i2, 2);
            zza(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzkl
        public final void zza(String str) throws IOException {
            int i2 = this.zzd;
            try {
                int iZzj = zzkl.zzj(str.length() * 3);
                int iZzj2 = zzkl.zzj(str.length());
                if (iZzj2 == iZzj) {
                    int i3 = i2 + iZzj2;
                    this.zzd = i3;
                    int iZza = zzoc.zza(str, this.zzb, i3, zza());
                    this.zzd = i2;
                    zzc((iZza - i2) - iZzj2);
                    this.zzd = iZza;
                    return;
                }
                zzc(zzoc.zza(str));
                this.zzd = zzoc.zza(str, this.zzb, this.zzd, zza());
            } catch (zzog e2) {
                this.zzd = i2;
                zza(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(e3);
            }
        }
    }
}
