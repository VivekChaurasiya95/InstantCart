package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zztq {
    public static int zza(byte[] bArr, int i2, zztp zztpVar) throws zzyg {
        int iZzi = zzi(bArr, i2, zztpVar);
        int i3 = zztpVar.zza;
        if (i3 < 0) {
            throw zzyg.zzf();
        }
        if (i3 > bArr.length - iZzi) {
            throw zzyg.zzj();
        }
        if (i3 == 0) {
            zztpVar.zzc = zzud.zzb;
            return iZzi;
        }
        zztpVar.zzc = zzud.zzl(bArr, iZzi, i3);
        return iZzi + i3;
    }

    public static int zzb(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static int zzc(zzzt zzztVar, byte[] bArr, int i2, int i3, int i4, zztp zztpVar) throws IOException {
        Object objZze = zzztVar.zze();
        int iZzm = zzm(objZze, zzztVar, bArr, i2, i3, i4, zztpVar);
        zzztVar.zzf(objZze);
        zztpVar.zzc = objZze;
        return iZzm;
    }

    public static int zzd(zzzt zzztVar, byte[] bArr, int i2, int i3, zztp zztpVar) throws IOException {
        Object objZze = zzztVar.zze();
        int iZzn = zzn(objZze, zzztVar, bArr, i2, i3, zztpVar);
        zzztVar.zzf(objZze);
        zztpVar.zzc = objZze;
        return iZzn;
    }

    public static int zze(zzzt zzztVar, int i2, byte[] bArr, int i3, int i4, zzyd zzydVar, zztp zztpVar) throws IOException {
        int iZzd = zzd(zzztVar, bArr, i3, i4, zztpVar);
        zzydVar.add(zztpVar.zzc);
        while (iZzd < i4) {
            int iZzi = zzi(bArr, iZzd, zztpVar);
            if (i2 != zztpVar.zza) {
                break;
            }
            iZzd = zzd(zzztVar, bArr, iZzi, i4, zztpVar);
            zzydVar.add(zztpVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i2, zzyd zzydVar, zztp zztpVar) throws IOException {
        zzxw zzxwVar = (zzxw) zzydVar;
        int iZzi = zzi(bArr, i2, zztpVar);
        int i3 = zztpVar.zza + iZzi;
        while (iZzi < i3) {
            iZzi = zzi(bArr, iZzi, zztpVar);
            zzxwVar.zzh(zztpVar.zza);
        }
        if (iZzi == i3) {
            return iZzi;
        }
        throw zzyg.zzj();
    }

    public static int zzg(byte[] bArr, int i2, zztp zztpVar) throws zzyg {
        int iZzi = zzi(bArr, i2, zztpVar);
        int i3 = zztpVar.zza;
        if (i3 < 0) {
            throw zzyg.zzf();
        }
        if (i3 == 0) {
            zztpVar.zzc = "";
            return iZzi;
        }
        zztpVar.zzc = new String(bArr, iZzi, i3, zzye.zzb);
        return iZzi + i3;
    }

    public static int zzh(int i2, byte[] bArr, int i3, int i4, zzaal zzaalVar, zztp zztpVar) throws zzyg {
        if ((i2 >>> 3) == 0) {
            throw zzyg.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzl = zzl(bArr, i3, zztpVar);
            zzaalVar.zzj(i2, Long.valueOf(zztpVar.zzb));
            return iZzl;
        }
        if (i5 == 1) {
            zzaalVar.zzj(i2, Long.valueOf(zzp(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzi = zzi(bArr, i3, zztpVar);
            int i6 = zztpVar.zza;
            if (i6 < 0) {
                throw zzyg.zzf();
            }
            if (i6 > bArr.length - iZzi) {
                throw zzyg.zzj();
            }
            if (i6 == 0) {
                zzaalVar.zzj(i2, zzud.zzb);
            } else {
                zzaalVar.zzj(i2, zzud.zzl(bArr, iZzi, i6));
            }
            return iZzi + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw zzyg.zzc();
            }
            zzaalVar.zzj(i2, Integer.valueOf(zzb(bArr, i3)));
            return i3 + 4;
        }
        int i7 = (i2 & (-8)) | 4;
        zzaal zzaalVarZzf = zzaal.zzf();
        int i8 = 0;
        while (i3 < i4) {
            int iZzi2 = zzi(bArr, i3, zztpVar);
            i8 = zztpVar.zza;
            if (i8 == i7) {
                i3 = iZzi2;
                break;
            }
            i3 = zzh(i8, bArr, iZzi2, i4, zzaalVarZzf, zztpVar);
        }
        if (i3 > i4 || i8 != i7) {
            throw zzyg.zzg();
        }
        zzaalVar.zzj(i2, zzaalVarZzf);
        return i3;
    }

    public static int zzi(byte[] bArr, int i2, zztp zztpVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzj(b, bArr, i3, zztpVar);
        }
        zztpVar.zza = b;
        return i3;
    }

    public static int zzj(int i2, byte[] bArr, int i3, zztp zztpVar) {
        byte b = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b >= 0) {
            zztpVar.zza = i5 | (b << 7);
            return i4;
        }
        int i6 = i5 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zztpVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zztpVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zztpVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zztpVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzk(int i2, byte[] bArr, int i3, int i4, zzyd zzydVar, zztp zztpVar) {
        zzxw zzxwVar = (zzxw) zzydVar;
        int iZzi = zzi(bArr, i3, zztpVar);
        zzxwVar.zzh(zztpVar.zza);
        while (iZzi < i4) {
            int iZzi2 = zzi(bArr, iZzi, zztpVar);
            if (i2 != zztpVar.zza) {
                break;
            }
            iZzi = zzi(bArr, iZzi2, zztpVar);
            zzxwVar.zzh(zztpVar.zza);
        }
        return iZzi;
    }

    public static int zzl(byte[] bArr, int i2, zztp zztpVar) {
        long j2 = bArr[i2];
        int i3 = i2 + 1;
        if (j2 >= 0) {
            zztpVar.zzb = j2;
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
        zztpVar.zzb = j3;
        return i4;
    }

    public static int zzm(Object obj, zzzt zzztVar, byte[] bArr, int i2, int i3, int i4, zztp zztpVar) throws IOException {
        int iZzc = ((zzzj) zzztVar).zzc(obj, bArr, i2, i3, i4, zztpVar);
        zztpVar.zzc = obj;
        return iZzc;
    }

    public static int zzn(Object obj, zzzt zzztVar, byte[] bArr, int i2, int i3, zztp zztpVar) throws IOException {
        int iZzj = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZzj = zzj(i4, bArr, iZzj, zztpVar);
            i4 = zztpVar.zza;
        }
        int i5 = iZzj;
        if (i4 < 0 || i4 > i3 - i5) {
            throw zzyg.zzj();
        }
        int i6 = i5 + i4;
        zzztVar.zzi(obj, bArr, i5, i6, zztpVar);
        zztpVar.zzc = obj;
        return i6;
    }

    public static int zzo(int i2, byte[] bArr, int i3, int i4, zztp zztpVar) throws zzyg {
        if ((i2 >>> 3) == 0) {
            throw zzyg.zzc();
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            return zzl(bArr, i3, zztpVar);
        }
        if (i5 == 1) {
            return i3 + 8;
        }
        if (i5 == 2) {
            return zzi(bArr, i3, zztpVar) + zztpVar.zza;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                return i3 + 4;
            }
            throw zzyg.zzc();
        }
        int i6 = (i2 & (-8)) | 4;
        int i7 = 0;
        while (i3 < i4) {
            i3 = zzi(bArr, i3, zztpVar);
            i7 = zztpVar.zza;
            if (i7 == i6) {
                break;
            }
            i3 = zzo(i7, bArr, i3, i4, zztpVar);
        }
        if (i3 > i4 || i7 != i6) {
            throw zzyg.zzg();
        }
        return i3;
    }

    public static long zzp(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }
}
