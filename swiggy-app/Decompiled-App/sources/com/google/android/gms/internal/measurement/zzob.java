package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class zzob {
    public static /* synthetic */ void zza(byte b, byte b2, byte b3, byte b4, char[] cArr, int i2) throws zzlk {
        if (!zza(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !zza(b3) && !zza(b4)) {
                int i3 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i2] = (char) ((i3 >>> 10) + 55232);
                cArr[i2 + 1] = (char) ((i3 & 1023) + 56320);
                return;
            }
        }
        throw zzlk.zzd();
    }

    private static boolean zza(byte b) {
        return b > -65;
    }

    public static /* synthetic */ void zza(byte b, char[] cArr, int i2) {
        cArr[i2] = (char) b;
    }

    public static /* synthetic */ void zza(byte b, byte b2, byte b3, char[] cArr, int i2) throws zzlk {
        if (!zza(b2) && ((b != -32 || b2 >= -96) && ((b != -19 || b2 < -96) && !zza(b3)))) {
            cArr[i2] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
            return;
        }
        throw zzlk.zzd();
    }

    public static /* synthetic */ void zza(byte b, byte b2, char[] cArr, int i2) throws zzlk {
        if (b >= -62 && !zza(b2)) {
            cArr[i2] = (char) (((b & 31) << 6) | (b2 & 63));
            return;
        }
        throw zzlk.zzd();
    }
}
