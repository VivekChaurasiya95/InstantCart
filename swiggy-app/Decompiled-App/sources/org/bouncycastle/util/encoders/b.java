package org.bouncycastle.util.encoders;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final short[] f90048a = new short[128];
    public static final byte[] b;

    static {
        byte[] bArr = new byte[112];
        b = bArr;
        byte[] bArr2 = new byte[128];
        a(bArr2, 0, (byte) 1, 15);
        a(bArr2, 16, (byte) 2, 31);
        a(bArr2, 32, (byte) 3, 63);
        a(bArr2, 64, (byte) 0, 65);
        a(bArr2, 66, (byte) 4, 95);
        a(bArr2, 96, (byte) 5, 96);
        a(bArr2, 97, (byte) 6, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        a(bArr2, 109, (byte) 7, 109);
        a(bArr2, 110, (byte) 6, 111);
        a(bArr2, 112, (byte) 8, 112);
        a(bArr2, 113, (byte) 9, 115);
        a(bArr2, 116, (byte) 10, 116);
        a(bArr2, 117, (byte) 0, 127);
        a(bArr, 0, (byte) -2, bArr.length - 1);
        a(bArr, 8, (byte) -1, 11);
        a(bArr, 24, (byte) 0, 27);
        a(bArr, 40, (byte) 16, 43);
        a(bArr, 58, (byte) 0, 59);
        a(bArr, 72, (byte) 0, 73);
        a(bArr, 89, (byte) 16, 91);
        a(bArr, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, (byte) 16, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        byte[] bArr3 = {0, 0, 0, 0, 31, 15, 15, 15, 7, 7, 7};
        byte[] bArr4 = {-2, -2, -2, -2, 0, 48, 16, 64, 80, 32, 96};
        for (int i2 = 0; i2 < 128; i2++) {
            byte b2 = bArr2[i2];
            f90048a[i2] = (short) (bArr4[b2] | ((bArr3[b2] & i2) << 8));
        }
    }

    public static void a(byte[] bArr, int i2, byte b2, int i3) {
        while (i2 <= i3) {
            bArr[i2] = b2;
            i2++;
        }
    }
}
