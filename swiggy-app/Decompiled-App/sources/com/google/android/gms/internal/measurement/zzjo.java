package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzjo {
    private static volatile int zza = 100;

    public static int zza(int i2, byte[] bArr, int i3, int i4, zznw zznwVar, zzjn zzjnVar) throws zzlk {
        if ((i2 >>> 3) == 0) {
            throw zzlk.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzd = zzd(bArr, i3, zzjnVar);
            zznwVar.zza(i2, Long.valueOf(zzjnVar.zzb));
            return iZzd;
        }
        if (i5 == 1) {
            zznwVar.zza(i2, Long.valueOf(zzd(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzc = zzc(bArr, i3, zzjnVar);
            int i6 = zzjnVar.zza;
            if (i6 < 0) {
                throw zzlk.zzf();
            }
            if (i6 > bArr.length - iZzc) {
                throw zzlk.zzi();
            }
            if (i6 == 0) {
                zznwVar.zza(i2, zzjs.zza);
            } else {
                zznwVar.zza(i2, zzjs.zza(bArr, iZzc, i6));
            }
            return iZzc + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw zzlk.zzc();
            }
            zznwVar.zza(i2, Integer.valueOf(zzc(bArr, i3)));
            return i3 + 4;
        }
        zznw zznwVarZzd = zznw.zzd();
        int i7 = (i2 & (-8)) | 4;
        int i8 = zzjnVar.zze + 1;
        zzjnVar.zze = i8;
        zza(i8);
        int i9 = 0;
        while (i3 < i4) {
            int iZzc2 = zzc(bArr, i3, zzjnVar);
            i9 = zzjnVar.zza;
            if (i9 == i7) {
                i3 = iZzc2;
                break;
            }
            i3 = zza(i9, bArr, iZzc2, i4, zznwVarZzd, zzjnVar);
        }
        zzjnVar.zze--;
        if (i3 > i4 || i9 != i7) {
            throw zzlk.zzg();
        }
        zznwVar.zza(i2, zznwVarZzd);
        return i3;
    }

    public static int zzb(zznd<?> zzndVar, int i2, byte[] bArr, int i3, int i4, zzll<?> zzllVar, zzjn zzjnVar) throws IOException {
        int iZza = zza(zzndVar, bArr, i3, i4, zzjnVar);
        zzllVar.add(zzjnVar.zzc);
        while (iZza < i4) {
            int iZzc = zzc(bArr, iZza, zzjnVar);
            if (i2 != zzjnVar.zza) {
                break;
            }
            iZza = zza(zzndVar, bArr, iZzc, i4, zzjnVar);
            zzllVar.add(zzjnVar.zzc);
        }
        return iZza;
    }

    public static int zzc(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static long zzd(byte[] bArr, int i2) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static float zzb(byte[] bArr, int i2) {
        return Float.intBitsToFloat(zzc(bArr, i2));
    }

    public static int zzb(byte[] bArr, int i2, zzjn zzjnVar) throws zzlk {
        int iZzc = zzc(bArr, i2, zzjnVar);
        int i3 = zzjnVar.zza;
        if (i3 < 0) {
            throw zzlk.zzf();
        }
        if (i3 == 0) {
            zzjnVar.zzc = "";
            return iZzc;
        }
        zzjnVar.zzc = zzoc.zzb(bArr, iZzc, i3);
        return iZzc + i3;
    }

    public static int zzc(byte[] bArr, int i2, zzjn zzjnVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzjnVar.zza = b;
            return i3;
        }
        return zza(b, bArr, i3, zzjnVar);
    }

    public static int zzd(byte[] bArr, int i2, zzjn zzjnVar) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            zzjnVar.zzb = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b & 127)) << 7);
        int i5 = 7;
        while (b < 0) {
            int i6 = i4 + 1;
            byte b2 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b2 & 127)) << i5;
            b = b2;
            i4 = i6;
        }
        zzjnVar.zzb = j3;
        return i4;
    }

    public static int zza(byte[] bArr, int i2, zzjn zzjnVar) throws zzlk {
        int iZzc = zzc(bArr, i2, zzjnVar);
        int i3 = zzjnVar.zza;
        if (i3 >= 0) {
            if (i3 > bArr.length - iZzc) {
                throw zzlk.zzi();
            }
            if (i3 == 0) {
                zzjnVar.zzc = zzjs.zza;
                return iZzc;
            }
            zzjnVar.zzc = zzjs.zza(bArr, iZzc, i3);
            return iZzc + i3;
        }
        throw zzlk.zzf();
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, Object obj, zzml zzmlVar, zznx<zznw, zznw> zznxVar, zzjn zzjnVar) throws IOException {
        if (zzjnVar.zzd.zza(zzmlVar, i2 >>> 3) == null) {
            return zza(i2, bArr, i3, i4, zzmp.zzc(obj), zzjnVar);
        }
        zzlc.zzd zzdVar = (zzlc.zzd) obj;
        zzdVar.zza();
        zzkv<zzlc.zzc> zzkvVar = zzdVar.zzc;
        throw new NoSuchMethodError();
    }

    private static int zza(zznd zzndVar, byte[] bArr, int i2, int i3, int i4, zzjn zzjnVar) throws IOException {
        Object objZza = zzndVar.zza();
        int iZza = zza(objZza, zzndVar, bArr, i2, i3, i4, zzjnVar);
        zzndVar.zzd(objZza);
        zzjnVar.zzc = objZza;
        return iZza;
    }

    public static int zza(zznd zzndVar, int i2, byte[] bArr, int i3, int i4, zzll<?> zzllVar, zzjn zzjnVar) throws IOException {
        int i5 = (i2 & (-8)) | 4;
        int iZza = zza(zzndVar, bArr, i3, i4, i5, zzjnVar);
        zzllVar.add(zzjnVar.zzc);
        while (iZza < i4) {
            int iZzc = zzc(bArr, iZza, zzjnVar);
            if (i2 != zzjnVar.zza) {
                break;
            }
            iZza = zza(zzndVar, bArr, iZzc, i4, i5, zzjnVar);
            zzllVar.add(zzjnVar.zzc);
        }
        return iZza;
    }

    public static int zza(zznd zzndVar, byte[] bArr, int i2, int i3, zzjn zzjnVar) throws IOException {
        Object objZza = zzndVar.zza();
        int iZza = zza(objZza, zzndVar, bArr, i2, i3, zzjnVar);
        zzndVar.zzd(objZza);
        zzjnVar.zzc = objZza;
        return iZza;
    }

    public static int zza(byte[] bArr, int i2, zzll<?> zzllVar, zzjn zzjnVar) throws IOException {
        zzlf zzlfVar = (zzlf) zzllVar;
        int iZzc = zzc(bArr, i2, zzjnVar);
        int i3 = zzjnVar.zza + iZzc;
        while (iZzc < i3) {
            iZzc = zzc(bArr, iZzc, zzjnVar);
            zzlfVar.zzd(zzjnVar.zza);
        }
        if (iZzc == i3) {
            return iZzc;
        }
        throw zzlk.zzi();
    }

    public static double zza(byte[] bArr, int i2) {
        return Double.longBitsToDouble(zzd(bArr, i2));
    }

    public static int zza(int i2, byte[] bArr, int i3, zzjn zzjnVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b = bArr[i3];
        if (b >= 0) {
            zzjnVar.zza = i4 | (b << 7);
            return i5;
        }
        int i6 = i4 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i5];
        if (b2 >= 0) {
            zzjnVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzjnVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzjnVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzjnVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, zzll<?> zzllVar, zzjn zzjnVar) {
        zzlf zzlfVar = (zzlf) zzllVar;
        int iZzc = zzc(bArr, i3, zzjnVar);
        zzlfVar.zzd(zzjnVar.zza);
        while (iZzc < i4) {
            int iZzc2 = zzc(bArr, iZzc, zzjnVar);
            if (i2 != zzjnVar.zza) {
                break;
            }
            iZzc = zzc(bArr, iZzc2, zzjnVar);
            zzlfVar.zzd(zzjnVar.zza);
        }
        return iZzc;
    }

    public static int zza(Object obj, zznd zzndVar, byte[] bArr, int i2, int i3, int i4, zzjn zzjnVar) throws IOException {
        int i5 = zzjnVar.zze + 1;
        zzjnVar.zze = i5;
        zza(i5);
        int iZza = ((zzmp) zzndVar).zza(obj, bArr, i2, i3, i4, zzjnVar);
        zzjnVar.zze--;
        zzjnVar.zzc = obj;
        return iZza;
    }

    public static int zza(Object obj, zznd zzndVar, byte[] bArr, int i2, int i3, zzjn zzjnVar) throws IOException {
        int iZza = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZza = zza(i4, bArr, iZza, zzjnVar);
            i4 = zzjnVar.zza;
        }
        int i5 = iZza;
        if (i4 >= 0 && i4 <= i3 - i5) {
            int i6 = zzjnVar.zze + 1;
            zzjnVar.zze = i6;
            zza(i6);
            int i7 = i5 + i4;
            zzndVar.zza(obj, bArr, i5, i7, zzjnVar);
            zzjnVar.zze--;
            zzjnVar.zzc = obj;
            return i7;
        }
        throw zzlk.zzi();
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, zzjn zzjnVar) throws zzlk {
        if ((i2 >>> 3) == 0) {
            throw zzlk.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return zzd(bArr, i3, zzjnVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return zzc(bArr, i3, zzjnVar) + zzjnVar.zza;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            throw zzlk.zzc();
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = zzc(bArr, i3, zzjnVar);
            i7 = zzjnVar.zza;
            if (i7 == i6) {
                break;
            }
            i3 = zza(i7, bArr, i3, i4, zzjnVar);
        }
        if (i3 > i4 || i7 != i6) {
            throw zzlk.zzg();
        }
        return i3;
    }

    private static void zza(int i2) throws zzlk {
        if (i2 >= zza) {
            throw zzlk.zzh();
        }
    }
}
