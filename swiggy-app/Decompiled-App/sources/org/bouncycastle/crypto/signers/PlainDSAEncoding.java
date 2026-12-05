package org.bouncycastle.crypto.signers;

import com.google.gson.internal.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import java.util.Arrays;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class PlainDSAEncoding implements DSAEncoding {
    public static final PlainDSAEncoding INSTANCE = new PlainDSAEncoding();

    private void encodeValue(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr, int i2, int i3) {
        byte[] byteArray = checkValue(bigInteger, bigInteger2).toByteArray();
        int iMax = Math.max(0, byteArray.length - i3);
        int length = byteArray.length - iMax;
        int i4 = (i3 - length) + i2;
        Arrays.fill(bArr, i2, i4, (byte) 0);
        System.arraycopy(byteArray, iMax, bArr, i4, length);
    }

    public BigInteger checkValue(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() >= 0 && bigInteger2.compareTo(bigInteger) < 0) {
            return bigInteger2;
        }
        c.t("Value out of range");
        return null;
    }

    @Override // org.bouncycastle.crypto.signers.DSAEncoding
    public BigInteger[] decode(BigInteger bigInteger, byte[] bArr) {
        int i2 = b.i(bigInteger);
        if (bArr.length == i2 * 2) {
            return new BigInteger[]{decodeValue(bigInteger, bArr, 0, i2), decodeValue(bigInteger, bArr, i2, i2)};
        }
        c.t("Encoding has incorrect length");
        return null;
    }

    public BigInteger decodeValue(BigInteger bigInteger, byte[] bArr, int i2, int i3) {
        return checkValue(bigInteger, new BigInteger(1, n.p(i2, bArr, i3 + i2)));
    }

    @Override // org.bouncycastle.crypto.signers.DSAEncoding
    public byte[] encode(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        int i2 = b.i(bigInteger);
        byte[] bArr = new byte[i2 * 2];
        encodeValue(bigInteger, bigInteger2, bArr, 0, i2);
        encodeValue(bigInteger, bigInteger3, bArr, i2, i2);
        return bArr;
    }
}
