package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzhbr {
    public static final String zzc(ByteBuffer byteBuffer, int i2, int i3) throws zzgzh {
        int i4;
        if ((((byteBuffer.limit() - i2) - i3) | i2 | i3) < 0) {
            kotlinx.io.a.u("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)});
            return null;
        }
        int i5 = i2 + i3;
        char[] cArr = new char[i3];
        int i6 = 0;
        while (i2 < i5) {
            byte b = byteBuffer.get(i2);
            if (!zzhbq.zzd(b)) {
                break;
            }
            i2++;
            cArr[i6] = (char) b;
            i6++;
        }
        int i7 = i6;
        while (i2 < i5) {
            int i8 = i2 + 1;
            byte b2 = byteBuffer.get(i2);
            if (zzhbq.zzd(b2)) {
                cArr[i7] = (char) b2;
                i7++;
                i2 = i8;
                while (i2 < i5) {
                    byte b3 = byteBuffer.get(i2);
                    if (!zzhbq.zzd(b3)) {
                        break;
                    }
                    i2++;
                    cArr[i7] = (char) b3;
                    i7++;
                }
            } else {
                if (zzhbq.zzf(b2)) {
                    if (i8 >= i5) {
                        d.g("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i4 = i7 + 1;
                    i2 += 2;
                    zzhbq.zzc(b2, byteBuffer.get(i8), cArr, i7);
                } else if (zzhbq.zze(b2)) {
                    if (i8 >= i5 - 1) {
                        d.g("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i4 = i7 + 1;
                    int i9 = i2 + 2;
                    i2 += 3;
                    zzhbq.zzb(b2, byteBuffer.get(i8), byteBuffer.get(i9), cArr, i7);
                } else {
                    if (i8 >= i5 - 2) {
                        d.g("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    byte b4 = byteBuffer.get(i8);
                    int i10 = i2 + 3;
                    byte b5 = byteBuffer.get(i2 + 2);
                    i2 += 4;
                    zzhbq.zza(b2, b4, b5, byteBuffer.get(i10), cArr, i7);
                    i7 += 2;
                }
                i7 = i4;
            }
        }
        return new String(cArr, 0, i7);
    }

    public abstract int zza(int i2, byte[] bArr, int i3, int i4);

    public abstract String zzb(byte[] bArr, int i2, int i3) throws zzgzh;
}
