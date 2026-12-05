package com.mixpanel.android.util;

import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f23835a = new char[64];
    public static final byte[] b;

    static {
        char c2 = 'A';
        int i2 = 0;
        while (c2 <= 'Z') {
            f23835a[i2] = c2;
            c2 = (char) (c2 + 1);
            i2++;
        }
        char c3 = 'a';
        while (c3 <= 'z') {
            f23835a[i2] = c3;
            c3 = (char) (c3 + 1);
            i2++;
        }
        char c4 = '0';
        while (c4 <= '9') {
            f23835a[i2] = c4;
            c4 = (char) (c4 + 1);
            i2++;
        }
        char[] cArr = f23835a;
        cArr[i2] = '+';
        cArr[i2 + 1] = IOUtils.DIR_SEPARATOR_UNIX;
        b = new byte[128];
        int i3 = 0;
        while (true) {
            byte[] bArr = b;
            if (i3 >= bArr.length) {
                break;
            }
            bArr[i3] = -1;
            i3++;
        }
        for (int i4 = 0; i4 < 64; i4++) {
            b[f23835a[i4]] = (byte) i4;
        }
    }

    public static String a(String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        int i6 = ((length * 4) + 2) / 3;
        char[] cArr = new char[((length + 2) / 3) * 4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int i9 = i7 + 1;
            byte b2 = bytes[i7];
            int i10 = b2 & 255;
            if (i9 < length) {
                i2 = i7 + 2;
                i3 = bytes[i9] & 255;
            } else {
                i2 = i9;
                i3 = 0;
            }
            if (i2 < length) {
                i4 = i2 + 1;
                i5 = bytes[i2] & 255;
            } else {
                i4 = i2;
                i5 = 0;
            }
            int i11 = ((b2 & 3) << 4) | (i3 >>> 4);
            int i12 = ((i3 & 15) << 2) | (i5 >>> 6);
            int i13 = i5 & 63;
            char[] cArr2 = f23835a;
            cArr[i8] = cArr2[i10 >>> 2];
            int i14 = i8 + 2;
            cArr[i8 + 1] = cArr2[i11];
            char c2 = '=';
            cArr[i14] = i14 < i6 ? cArr2[i12] : '=';
            int i15 = i8 + 3;
            if (i15 < i6) {
                c2 = cArr2[i13];
            }
            cArr[i15] = c2;
            i8 += 4;
            i7 = i4;
        }
        return new String(cArr);
    }
}
