package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.android.exoplayer2.extractor.mp3.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzanf {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i2, zzane zzaneVar) throws zzaou {
        int iZzh = zzh(bArr, i2, zzaneVar);
        int i3 = zzaneVar.zza;
        if (i3 < 0) {
            d.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - iZzh) {
            d.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            zzaneVar.zzc = zzanp.zza;
            return iZzh;
        }
        zzaneVar.zzc = zzanp.zzj(bArr, iZzh, i3);
        return iZzh + i3;
    }

    public static int zzb(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        int i4 = bArr[i2 + 1] & 255;
        int i5 = bArr[i2 + 2] & 255;
        return ((bArr[i2 + 3] & 255) << 24) | (i4 << 8) | i3 | (i5 << 16);
    }

    public static int zzc(zzapx zzapxVar, byte[] bArr, int i2, int i3, int i4, zzane zzaneVar) throws IOException {
        Object objZzd = zzapxVar.zzd();
        int iZzl = zzl(objZzd, zzapxVar, bArr, i2, i3, i4, zzaneVar);
        zzapxVar.zze(objZzd);
        zzaneVar.zzc = objZzd;
        return iZzl;
    }

    public static int zzd(zzapx zzapxVar, byte[] bArr, int i2, int i3, zzane zzaneVar) throws IOException {
        Object objZzd = zzapxVar.zzd();
        int iZzm = zzm(objZzd, zzapxVar, bArr, i2, i3, zzaneVar);
        zzapxVar.zze(objZzd);
        zzaneVar.zzc = objZzd;
        return iZzm;
    }

    public static int zze(zzapx zzapxVar, int i2, byte[] bArr, int i3, int i4, zzaos zzaosVar, zzane zzaneVar) throws IOException {
        int iZzd = zzd(zzapxVar, bArr, i3, i4, zzaneVar);
        zzaosVar.add(zzaneVar.zzc);
        while (iZzd < i4) {
            int iZzh = zzh(bArr, iZzd, zzaneVar);
            if (i2 != zzaneVar.zza) {
                break;
            }
            iZzd = zzd(zzapxVar, bArr, iZzh, i4, zzaneVar);
            zzaosVar.add(zzaneVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i2, zzaos zzaosVar, zzane zzaneVar) throws IOException {
        zzaop zzaopVar = (zzaop) zzaosVar;
        int iZzh = zzh(bArr, i2, zzaneVar);
        int i3 = zzaneVar.zza + iZzh;
        while (iZzh < i3) {
            iZzh = zzh(bArr, iZzh, zzaneVar);
            zzaopVar.zze(zzaneVar.zza);
        }
        if (iZzh == i3) {
            return iZzh;
        }
        d.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int zzg(int i2, byte[] bArr, int i3, int i4, zzaqj zzaqjVar, zzane zzaneVar) throws zzaou {
        if ((i2 >>> 3) == 0) {
            d.k("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iZzk = zzk(bArr, i3, zzaneVar);
            zzaqjVar.zzh(i2, Long.valueOf(zzaneVar.zzb));
            return iZzk;
        }
        if (i5 == 1) {
            zzaqjVar.zzh(i2, Long.valueOf(zzn(bArr, i3)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iZzh = zzh(bArr, i3, zzaneVar);
            int i6 = zzaneVar.zza;
            if (i6 < 0) {
                d.k("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - iZzh) {
                d.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                zzaqjVar.zzh(i2, zzanp.zza);
            } else {
                zzaqjVar.zzh(i2, zzanp.zzj(bArr, iZzh, i6));
            }
            return iZzh + i6;
        }
        if (i5 != 3) {
            if (i5 == 5) {
                zzaqjVar.zzh(i2, Integer.valueOf(zzb(bArr, i3)));
                return i3 + 4;
            }
            d.k("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i2 & (-8)) | 4;
        zzaqj zzaqjVarZzd = zzaqj.zzd();
        int i8 = zzaneVar.zze + 1;
        zzaneVar.zze = i8;
        zzo(i8);
        int i9 = 0;
        while (i3 < i4) {
            int iZzh2 = zzh(bArr, i3, zzaneVar);
            int i10 = zzaneVar.zza;
            if (i10 == i7) {
                i9 = i10;
                i3 = iZzh2;
                break;
            }
            i3 = zzg(i10, bArr, iZzh2, i4, zzaqjVarZzd, zzaneVar);
            i9 = i10;
        }
        zzaneVar.zze--;
        if (i3 > i4 || i9 != i7) {
            d.k("Failed to parse the message.");
            return 0;
        }
        zzaqjVar.zzh(i2, zzaqjVarZzd);
        return i3;
    }

    public static int zzh(byte[] bArr, int i2, zzane zzaneVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return zzi(b, bArr, i3, zzaneVar);
        }
        zzaneVar.zza = b;
        return i3;
    }

    public static int zzi(int i2, byte[] bArr, int i3, zzane zzaneVar) {
        byte b = bArr[i3];
        int i4 = i3 + 1;
        int i5 = i2 & 127;
        if (b >= 0) {
            zzaneVar.zza = i5 | (b << 7);
            return i4;
        }
        int i6 = i5 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzaneVar.zza = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            zzaneVar.zza = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            zzaneVar.zza = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                zzaneVar.zza = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int zzj(int i2, byte[] bArr, int i3, int i4, zzaos zzaosVar, zzane zzaneVar) {
        zzaop zzaopVar = (zzaop) zzaosVar;
        int iZzh = zzh(bArr, i3, zzaneVar);
        zzaopVar.zze(zzaneVar.zza);
        while (iZzh < i4) {
            int iZzh2 = zzh(bArr, iZzh, zzaneVar);
            if (i2 != zzaneVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzaneVar);
            zzaopVar.zze(zzaneVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i2, zzane zzaneVar) {
        long j2 = bArr[i2];
        int i3 = i2 + 1;
        if (j2 >= 0) {
            zzaneVar.zzb = j2;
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
        zzaneVar.zzb = j3;
        return i4;
    }

    public static int zzl(Object obj, zzapx zzapxVar, byte[] bArr, int i2, int i3, int i4, zzane zzaneVar) throws IOException {
        int i5 = zzaneVar.zze + 1;
        zzaneVar.zze = i5;
        zzo(i5);
        int iZzb = ((zzapq) zzapxVar).zzb(obj, bArr, i2, i3, i4, zzaneVar);
        zzaneVar.zze--;
        zzaneVar.zzc = obj;
        return iZzb;
    }

    public static int zzm(Object obj, zzapx zzapxVar, byte[] bArr, int i2, int i3, zzane zzaneVar) throws IOException {
        int iZzi = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iZzi = zzi(i4, bArr, iZzi, zzaneVar);
            i4 = zzaneVar.zza;
        }
        int i5 = iZzi;
        if (i4 < 0 || i4 > i3 - i5) {
            d.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i6 = zzaneVar.zze + 1;
        zzaneVar.zze = i6;
        zzo(i6);
        int i7 = i5 + i4;
        zzapxVar.zzg(obj, bArr, i5, i7, zzaneVar);
        zzaneVar.zze--;
        zzaneVar.zzc = obj;
        return i7;
    }

    public static long zzn(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    private static void zzo(int i2) throws zzaou {
        if (i2 < zzb) {
            return;
        }
        d.k("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
