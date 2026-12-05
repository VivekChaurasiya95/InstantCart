package org.xbill.DNS.utils;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class base32 {
    private String alphabet;
    private boolean lowercase;
    private boolean padding;

    public base32(String str, boolean z, boolean z2) {
        this.alphabet = str;
        this.padding = z;
        this.lowercase = z2;
    }

    private static int blockLenToPadding(int i2) {
        if (i2 == 1) {
            return 6;
        }
        if (i2 == 2) {
            return 4;
        }
        if (i2 == 3) {
            return 3;
        }
        if (i2 != 4) {
            return i2 != 5 ? -1 : 0;
        }
        return 1;
    }

    public String toString(byte[] bArr) {
        int i2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i3 = 0; i3 < (bArr.length + 4) / 5; i3++) {
            short[] sArr = new short[5];
            int i4 = 5;
            for (int i5 = 0; i5 < 5; i5++) {
                int i6 = (i3 * 5) + i5;
                if (i6 < bArr.length) {
                    sArr[i5] = (short) (bArr[i6] & 255);
                } else {
                    sArr[i5] = 0;
                    i4--;
                }
            }
            int iBlockLenToPadding = blockLenToPadding(i4);
            short s = sArr[0];
            short s2 = sArr[1];
            short s3 = sArr[2];
            short s4 = sArr[3];
            short s5 = sArr[4];
            int[] iArr = {(byte) ((s >> 3) & 31), (byte) (((s & 7) << 2) | ((s2 >> 6) & 3)), (byte) ((s2 >> 1) & 31), (byte) (((s2 & 1) << 4) | ((s3 >> 4) & 15)), (byte) (((s3 & 15) << 1) | ((s4 >> 7) & 1)), (byte) ((s4 >> 2) & 31), (byte) (((s5 >> 5) & 7) | ((s4 & 3) << 3)), (byte) (s5 & 31)};
            int i7 = 0;
            while (true) {
                i2 = 8 - iBlockLenToPadding;
                if (i7 >= i2) {
                    break;
                }
                char cCharAt = this.alphabet.charAt(iArr[i7]);
                if (this.lowercase) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                byteArrayOutputStream.write(cCharAt);
                i7++;
            }
            if (this.padding) {
                while (i2 < 8) {
                    byteArrayOutputStream.write(61);
                    i2++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
