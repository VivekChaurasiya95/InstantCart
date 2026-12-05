package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgwz {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i2, zzgwy zzgwyVar) throws zzgzh {
        int iZzh = zzh(bArr, i2, zzgwyVar);
        int i3 = zzgwyVar.zza;
        if (i3 < 0) {
            d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - iZzh) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            zzgwyVar.zzc = zzgxk.zzb;
            return iZzh;
        }
        zzgwyVar.zzc = zzgxk.zzv(bArr, iZzh, i3);
        return iZzh + i3;
    }

    public static int zzb(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static int zzc(zzhaw zzhawVar, byte[] bArr, int i2, int i3, int i4, zzgwy zzgwyVar) throws IOException {
        Object objZze = zzhawVar.zze();
        int iZzl = zzl(objZze, zzhawVar, bArr, i2, i3, i4, zzgwyVar);
        zzhawVar.zzf(objZze);
        zzgwyVar.zzc = objZze;
        return iZzl;
    }

    public static int zzd(zzhaw zzhawVar, byte[] bArr, int i2, int i3, zzgwy zzgwyVar) throws IOException {
        Object objZze = zzhawVar.zze();
        int iZzm = zzm(objZze, zzhawVar, bArr, i2, i3, zzgwyVar);
        zzhawVar.zzf(objZze);
        zzgwyVar.zzc = objZze;
        return iZzm;
    }

    public static int zze(zzhaw zzhawVar, int i2, byte[] bArr, int i3, int i4, zzgze zzgzeVar, zzgwy zzgwyVar) throws IOException {
        int iZzd = zzd(zzhawVar, bArr, i3, i4, zzgwyVar);
        zzgzeVar.add(zzgwyVar.zzc);
        while (iZzd < i4) {
            int iZzh = zzh(bArr, iZzd, zzgwyVar);
            if (i2 != zzgwyVar.zza) {
                break;
            }
            iZzd = zzd(zzhawVar, bArr, iZzh, i4, zzgwyVar);
            zzgzeVar.add(zzgwyVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i2, zzgze zzgzeVar, zzgwy zzgwyVar) throws IOException {
        zzgyt zzgytVar = (zzgyt) zzgzeVar;
        int iZzh = zzh(bArr, i2, zzgwyVar);
        int i3 = zzgwyVar.zza + iZzh;
        while (iZzh < i3) {
            iZzh = zzh(bArr, iZzh, zzgwyVar);
            zzgytVar.zzi(zzgwyVar.zza);
        }
        if (iZzh == i3) {
            return iZzh;
        }
        d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int zzg(int i2, byte[] bArr, int i3, int i4, zzhbj zzhbjVar, zzgwy zzgwyVar) throws zzgzh {
        if ((i2 >>> 3) == 0) {
            d.g("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzk = zzk(bArr, i3, zzgwyVar);
            zzhbjVar.zzj(i2, Long.valueOf(zzgwyVar.zzb));
            return iZzk;
        }
        if (i5 == 1) {
            zzhbjVar.zzj(i2, Long.valueOf(zzn(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzh = zzh(bArr, i3, zzgwyVar);
            int i6 = zzgwyVar.zza;
            if (i6 < 0) {
                d.g("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - iZzh) {
                d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                zzhbjVar.zzj(i2, zzgxk.zzb);
            } else {
                zzhbjVar.zzj(i2, zzgxk.zzv(bArr, iZzh, i6));
            }
            return iZzh + i6;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                zzhbjVar.zzj(i2, Integer.valueOf(zzb(bArr, i3)));
                return i3 + 4;
            }
            d.g("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i2 & (-8)) | 4;
        zzhbj zzhbjVarZzf = zzhbj.zzf();
        int i8 = zzgwyVar.zze + 1;
        zzgwyVar.zze = i8;
        zzo(i8);
        int i9 = 0;
        while (i3 < i4) {
            int iZzh2 = zzh(bArr, i3, zzgwyVar);
            int i10 = zzgwyVar.zza;
            if (i10 == i7) {
                i9 = i10;
                i3 = iZzh2;
                break;
            }
            i3 = zzg(i10, bArr, iZzh2, i4, zzhbjVarZzf, zzgwyVar);
            i9 = i10;
        }
        zzgwyVar.zze--;
        if (i3 > i4 || i9 != i7) {
            d.g("Failed to parse the message.");
            return 0;
        }
        zzhbjVar.zzj(i2, zzhbjVarZzf);
        return i3;
    }

    public static int zzh(byte[] bArr, int i2, zzgwy zzgwyVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzi(b, bArr, i3, zzgwyVar);
        }
        zzgwyVar.zza = b;
        return i3;
    }

    public static int zzi(int i2, byte[] bArr, int i3, zzgwy zzgwyVar) {
        byte b = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b >= 0) {
            zzgwyVar.zza = i5 | (b << 7);
            return i4;
        }
        int i6 = i5 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzgwyVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzgwyVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzgwyVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzgwyVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzj(int i2, byte[] bArr, int i3, int i4, zzgze zzgzeVar, zzgwy zzgwyVar) {
        zzgyt zzgytVar = (zzgyt) zzgzeVar;
        int iZzh = zzh(bArr, i3, zzgwyVar);
        zzgytVar.zzi(zzgwyVar.zza);
        while (iZzh < i4) {
            int iZzh2 = zzh(bArr, iZzh, zzgwyVar);
            if (i2 != zzgwyVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzgwyVar);
            zzgytVar.zzi(zzgwyVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i2, zzgwy zzgwyVar) {
        long j2 = bArr[i2];
        int i3 = i2 + 1;
        if (j2 >= 0) {
            zzgwyVar.zzb = j2;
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
        zzgwyVar.zzb = j3;
        return i4;
    }

    public static int zzl(Object obj, zzhaw zzhawVar, byte[] bArr, int i2, int i3, int i4, zzgwy zzgwyVar) throws IOException {
        int i5 = zzgwyVar.zze + 1;
        zzgwyVar.zze = i5;
        zzo(i5);
        int iZzc = ((zzhag) zzhawVar).zzc(obj, bArr, i2, i3, i4, zzgwyVar);
        zzgwyVar.zze--;
        zzgwyVar.zzc = obj;
        return iZzc;
    }

    public static int zzm(Object obj, zzhaw zzhawVar, byte[] bArr, int i2, int i3, zzgwy zzgwyVar) throws IOException {
        int iZzi = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZzi = zzi(i4, bArr, iZzi, zzgwyVar);
            i4 = zzgwyVar.zza;
        }
        int i5 = iZzi;
        if (i4 < 0 || i4 > i3 - i5) {
            d.g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = zzgwyVar.zze + 1;
        zzgwyVar.zze = i6;
        zzo(i6);
        int i7 = i5 + i4;
        zzhawVar.zzi(obj, bArr, i5, i7, zzgwyVar);
        zzgwyVar.zze--;
        zzgwyVar.zzc = obj;
        return i7;
    }

    public static long zzn(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    private static void zzo(int i2) throws zzgzh {
        if (i2 < zzb) {
            return;
        }
        d.g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
