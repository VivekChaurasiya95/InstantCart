package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzoc {
    private static final zzoe zza;

    static {
        if (zzny.zzc()) {
            zzny.zzd();
        }
        zza = new zzod();
    }

    public static int zza(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                int i4 = 0;
                while (i2 < length2) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < 2048) {
                        i4 += (127 - cCharAt2) >>> 31;
                    } else {
                        i4 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i2) < 65536) {
                                throw new zzog(i2, length2);
                            }
                            i2++;
                        }
                    }
                    i2++;
                }
                i3 += i4;
                break;
            }
            i3 += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (i3 >= length) {
            return i3;
        }
        c.t(l.k(((long) i3) + 4294967296L, "UTF-8 length does not fit in int: "));
        return 0;
    }

    public static String zzb(byte[] bArr, int i2, int i3) throws zzlk {
        return zza.zza(bArr, i2, i3);
    }

    public static boolean zzc(byte[] bArr, int i2, int i3) {
        return zza.zza(0, bArr, i2, i3) == 0;
    }

    public static int zza(String str, byte[] bArr, int i2, int i3) {
        return zza.zza(str, bArr, i2, i3);
    }

    public static /* synthetic */ int zza(byte[] bArr, int i2, int i3) {
        byte b = bArr[i2 - 1];
        int i4 = i3 - i2;
        if (i4 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i4 == 1) {
            byte b2 = bArr[i2];
            if (b > -12 || b2 > -65) {
                return -1;
            }
            return (b2 << 8) ^ b;
        }
        if (i4 == 2) {
            byte b3 = bArr[i2];
            byte b4 = bArr[i2 + 1];
            if (b > -12 || b3 > -65 || b4 > -65) {
                return -1;
            }
            return (b4 << 16) ^ ((b3 << 8) ^ b);
        }
        a.a();
        return 0;
    }
}
