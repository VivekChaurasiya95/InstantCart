package com.b.a;

/* JADX INFO: loaded from: classes.dex */
public class WAFToken {
    public static void values(byte[] bArr, byte b, long j2) {
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (((1 << i2) & j2) != 0) {
                bArr[i2] = (byte) (bArr[i2] ^ b);
            }
        }
    }
}
