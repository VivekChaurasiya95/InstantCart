package org.xbill.DNS.utils;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class base64 {
    public static String formatString(byte[] bArr, int i2, String str, boolean z) {
        String string = toString(bArr);
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = 0;
        while (i3 < string.length()) {
            stringBuffer.append(str);
            int i4 = i3 + i2;
            if (i4 >= string.length()) {
                stringBuffer.append(string.substring(i3));
                if (z) {
                    stringBuffer.append(" )");
                }
            } else {
                stringBuffer.append(string.substring(i3, i4));
                stringBuffer.append("\n");
            }
            i3 = i4;
        }
        return stringBuffer.toString();
    }

    public static String toString(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 0; i2 < (bArr.length + 2) / 3; i2++) {
            short[] sArr = new short[3];
            short[] sArr2 = new short[4];
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = (i2 * 3) + i3;
                if (i4 < bArr.length) {
                    sArr[i3] = (short) (bArr[i4] & 255);
                } else {
                    sArr[i3] = -1;
                }
            }
            sArr2[0] = (short) (sArr[0] >> 2);
            short s = sArr[1];
            if (s == -1) {
                sArr2[1] = (short) ((sArr[0] & 3) << 4);
            } else {
                sArr2[1] = (short) (((sArr[0] & 3) << 4) + (s >> 4));
            }
            short s2 = sArr[1];
            if (s2 == -1) {
                sArr2[3] = 64;
                sArr2[2] = 64;
            } else {
                short s3 = sArr[2];
                if (s3 == -1) {
                    sArr2[2] = (short) ((s2 & 15) << 2);
                    sArr2[3] = 64;
                } else {
                    sArr2[2] = (short) (((s2 & 15) << 2) + (s3 >> 6));
                    sArr2[3] = (short) (sArr[2] & 63);
                }
            }
            for (int i5 = 0; i5 < 4; i5++) {
                byteArrayOutputStream.write("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".charAt(sArr2[i5]));
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
