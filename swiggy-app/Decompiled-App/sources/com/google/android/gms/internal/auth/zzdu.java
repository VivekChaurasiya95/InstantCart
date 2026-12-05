package com.google.android.gms.internal.auth;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzdu {
    public static int zza(byte[] bArr, int i2, zzdt zzdtVar) throws zzfb {
        int iZzh = zzh(bArr, i2, zzdtVar);
        int i3 = zzdtVar.zza;
        if (i3 < 0) {
            throw zzfb.zzc();
        }
        if (i3 > bArr.length - iZzh) {
            throw zzfb.zzf();
        }
        if (i3 == 0) {
            zzdtVar.zzc = zzef.zzb;
            return iZzh;
        }
        zzdtVar.zzc = zzef.zzk(bArr, iZzh, i3);
        return iZzh + i3;
    }

    public static int zzb(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static int zzc(zzgi zzgiVar, byte[] bArr, int i2, int i3, int i4, zzdt zzdtVar) throws IOException {
        Object objZzd = zzgiVar.zzd();
        int iZzl = zzl(objZzd, zzgiVar, bArr, i2, i3, i4, zzdtVar);
        zzgiVar.zze(objZzd);
        zzdtVar.zzc = objZzd;
        return iZzl;
    }

    public static int zzd(zzgi zzgiVar, byte[] bArr, int i2, int i3, zzdt zzdtVar) throws IOException {
        Object objZzd = zzgiVar.zzd();
        int iZzm = zzm(objZzd, zzgiVar, bArr, i2, i3, zzdtVar);
        zzgiVar.zze(objZzd);
        zzdtVar.zzc = objZzd;
        return iZzm;
    }

    public static int zze(zzgi zzgiVar, int i2, byte[] bArr, int i3, int i4, zzez zzezVar, zzdt zzdtVar) throws IOException {
        int iZzd = zzd(zzgiVar, bArr, i3, i4, zzdtVar);
        zzezVar.add(zzdtVar.zzc);
        while (iZzd < i4) {
            int iZzh = zzh(bArr, iZzd, zzdtVar);
            if (i2 != zzdtVar.zza) {
                break;
            }
            iZzd = zzd(zzgiVar, bArr, iZzh, i4, zzdtVar);
            zzezVar.add(zzdtVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i2, zzez zzezVar, zzdt zzdtVar) throws IOException {
        zzew zzewVar = (zzew) zzezVar;
        int iZzh = zzh(bArr, i2, zzdtVar);
        int i3 = zzdtVar.zza + iZzh;
        while (iZzh < i3) {
            iZzh = zzh(bArr, iZzh, zzdtVar);
            zzewVar.zze(zzdtVar.zza);
        }
        if (iZzh == i3) {
            return iZzh;
        }
        throw zzfb.zzf();
    }

    public static int zzg(int i2, byte[] bArr, int i3, int i4, zzha zzhaVar, zzdt zzdtVar) throws zzfb {
        if ((i2 >>> 3) == 0) {
            throw zzfb.zza();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzk = zzk(bArr, i3, zzdtVar);
            zzhaVar.zzh(i2, Long.valueOf(zzdtVar.zzb));
            return iZzk;
        }
        if (i5 == 1) {
            zzhaVar.zzh(i2, Long.valueOf(zzn(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzh = zzh(bArr, i3, zzdtVar);
            int i6 = zzdtVar.zza;
            if (i6 < 0) {
                throw zzfb.zzc();
            }
            if (i6 > bArr.length - iZzh) {
                throw zzfb.zzf();
            }
            if (i6 == 0) {
                zzhaVar.zzh(i2, zzef.zzb);
            } else {
                zzhaVar.zzh(i2, zzef.zzk(bArr, iZzh, i6));
            }
            return iZzh + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw zzfb.zza();
            }
            zzhaVar.zzh(i2, Integer.valueOf(zzb(bArr, i3)));
            return i3 + 4;
        }
        int i7 = (i2 & (-8)) | 4;
        zzha zzhaVarZzd = zzha.zzd();
        int i8 = 0;
        while (i3 < i4) {
            int iZzh2 = zzh(bArr, i3, zzdtVar);
            i8 = zzdtVar.zza;
            if (i8 == i7) {
                i3 = iZzh2;
                break;
            }
            i3 = zzg(i8, bArr, iZzh2, i4, zzhaVarZzd, zzdtVar);
        }
        if (i3 > i4 || i8 != i7) {
            throw zzfb.zzd();
        }
        zzhaVar.zzh(i2, zzhaVarZzd);
        return i3;
    }

    public static int zzh(byte[] bArr, int i2, zzdt zzdtVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzi(b, bArr, i3, zzdtVar);
        }
        zzdtVar.zza = b;
        return i3;
    }

    public static int zzi(int i2, byte[] bArr, int i3, zzdt zzdtVar) {
        byte b = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b >= 0) {
            zzdtVar.zza = i5 | (b << 7);
            return i4;
        }
        int i6 = i5 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzdtVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzdtVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzdtVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzdtVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzj(int i2, byte[] bArr, int i3, int i4, zzez zzezVar, zzdt zzdtVar) {
        zzew zzewVar = (zzew) zzezVar;
        int iZzh = zzh(bArr, i3, zzdtVar);
        zzewVar.zze(zzdtVar.zza);
        while (iZzh < i4) {
            int iZzh2 = zzh(bArr, iZzh, zzdtVar);
            if (i2 != zzdtVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzdtVar);
            zzewVar.zze(zzdtVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i2, zzdt zzdtVar) {
        long j2 = bArr[i2];
        int i3 = i2 + 1;
        if (j2 >= 0) {
            zzdtVar.zzb = j2;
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
        zzdtVar.zzb = j3;
        return i4;
    }

    public static int zzl(Object obj, zzgi zzgiVar, byte[] bArr, int i2, int i3, int i4, zzdt zzdtVar) throws IOException {
        int iZzb = ((zzga) zzgiVar).zzb(obj, bArr, i2, i3, i4, zzdtVar);
        zzdtVar.zzc = obj;
        return iZzb;
    }

    public static int zzm(Object obj, zzgi zzgiVar, byte[] bArr, int i2, int i3, zzdt zzdtVar) throws IOException {
        int iZzi = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZzi = zzi(i4, bArr, iZzi, zzdtVar);
            i4 = zzdtVar.zza;
        }
        int i5 = iZzi;
        if (i4 < 0 || i4 > i3 - i5) {
            throw zzfb.zzf();
        }
        int i6 = i5 + i4;
        zzgiVar.zzg(obj, bArr, i5, i6, zzdtVar);
        zzdtVar.zzc = obj;
        return i6;
    }

    public static long zzn(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }
}
