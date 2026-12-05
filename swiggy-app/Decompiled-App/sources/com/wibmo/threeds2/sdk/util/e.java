package com.wibmo.threeds2.sdk.util;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f27286a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".toCharArray();
    public static final byte[] b = new byte[256];

    static {
        for (int i2 = 0; i2 < 256; i2++) {
            b[i2] = -1;
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            b[i3] = (byte) (i3 - 65);
        }
        for (int i4 = 97; i4 <= 122; i4++) {
            b[i4] = (byte) (i4 - 71);
        }
        for (int i5 = 48; i5 <= 57; i5++) {
            b[i5] = (byte) (i5 + 4);
        }
        byte[] bArr = b;
        bArr[43] = 62;
        bArr[47] = 63;
    }

    public static byte[] a(char[] cArr) {
        byte[] bArr;
        int length = cArr.length;
        int i2 = 0;
        while (true) {
            int length2 = cArr.length;
            bArr = b;
            if (i2 >= length2) {
                break;
            }
            char c2 = cArr[i2];
            if (c2 > 255 || bArr[c2] < 0) {
                length--;
            }
            i2++;
        }
        int i3 = (length / 4) * 3;
        int i4 = length % 4;
        if (i4 == 3) {
            i3 += 2;
        }
        if (i4 == 2) {
            i3++;
        }
        byte[] bArr2 = new byte[i3];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < cArr.length; i8++) {
            char c3 = cArr[i8];
            byte b2 = c3 > 255 ? (byte) -1 : bArr[c3];
            if (b2 >= 0) {
                int i9 = i7 + 6;
                i6 = (i6 << 6) | b2;
                if (i9 >= 8) {
                    i7 -= 2;
                    bArr2[i5] = (byte) ((i6 >> i7) & 255);
                    i5++;
                } else {
                    i7 = i9;
                }
            }
        }
        if (i5 == i3) {
            return bArr2;
        }
        throw new Error(w.l("Miscalculated data length (wrote ", " instead of ", i5, i3, ")"));
    }

    public static char[] b(byte[] bArr) {
        boolean z;
        char[] cArr = new char[((bArr.length + 2) / 3) * 4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr.length) {
            int i4 = (bArr[i2] & 255) << 8;
            int i5 = i2 + 1;
            boolean z2 = true;
            if (i5 < bArr.length) {
                i4 |= bArr[i5] & 255;
                z = true;
            } else {
                z = false;
            }
            int i6 = i4 << 8;
            int i7 = i2 + 2;
            if (i7 < bArr.length) {
                i6 |= bArr[i7] & 255;
            } else {
                z2 = false;
            }
            int i8 = i3 + 3;
            int i9 = 64;
            int i10 = z2 ? i6 & 63 : 64;
            char[] cArr2 = f27286a;
            cArr[i8] = cArr2[i10];
            int i11 = i6 >> 6;
            int i12 = i3 + 2;
            if (z) {
                i9 = i11 & 63;
            }
            cArr[i12] = cArr2[i9];
            cArr[i3 + 1] = cArr2[(i6 >> 12) & 63];
            cArr[i3] = cArr2[(i6 >> 18) & 63];
            i2 += 3;
            i3 += 4;
        }
        return cArr;
    }
}
