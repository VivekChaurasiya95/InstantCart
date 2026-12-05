package org.bouncycastle.crypto.signers;

import com.google.gson.internal.c;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import org.bouncycastle.asn1.d;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public class StandardDSAEncoding implements DSAEncoding {
    public static final StandardDSAEncoding INSTANCE = new StandardDSAEncoding();

    public BigInteger checkValue(BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger2.signum() >= 0 && (bigInteger == null || bigInteger2.compareTo(bigInteger) < 0)) {
            return bigInteger2;
        }
        c.t("Value out of range");
        return null;
    }

    @Override // org.bouncycastle.crypto.signers.DSAEncoding
    public BigInteger[] decode(BigInteger bigInteger, byte[] bArr) throws IOException {
        p pVar = (p) n.l(bArr);
        if (pVar.size() == 2) {
            BigInteger bigIntegerDecodeValue = decodeValue(bigInteger, pVar, 0);
            BigInteger bigIntegerDecodeValue2 = decodeValue(bigInteger, pVar, 1);
            if (Arrays.equals(encode(bigInteger, bigIntegerDecodeValue, bigIntegerDecodeValue2), bArr)) {
                return new BigInteger[]{bigIntegerDecodeValue, bigIntegerDecodeValue2};
            }
        }
        c.t("Malformed signature");
        return null;
    }

    public BigInteger decodeValue(BigInteger bigInteger, p pVar, int i2) {
        return checkValue(bigInteger, ((h) pVar.q(i2)).r());
    }

    @Override // org.bouncycastle.crypto.signers.DSAEncoding
    public byte[] encode(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) throws IOException {
        d dVar = new d();
        encodeValue(bigInteger, dVar, bigInteger2);
        encodeValue(bigInteger, dVar, bigInteger3);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var.g("DER");
    }

    public void encodeValue(BigInteger bigInteger, d dVar, BigInteger bigInteger2) {
        dVar.a(new h(checkValue(bigInteger, bigInteger2)));
    }
}
