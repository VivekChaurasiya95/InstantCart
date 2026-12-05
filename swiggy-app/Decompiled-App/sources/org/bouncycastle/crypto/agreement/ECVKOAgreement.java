package org.bouncycastle.crypto.agreement;

import defpackage.e;
import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithUKM;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class ECVKOAgreement {
    private final Digest digest;
    private ECPrivateKeyParameters key;
    private BigInteger ukm;

    public ECVKOAgreement(Digest digest) {
        this.digest = digest;
    }

    private byte[] fromPoint(q qVar) {
        qVar.b();
        BigInteger bigIntegerT = qVar.b.t();
        BigInteger bigIntegerT2 = qVar.d().t();
        int i2 = bigIntegerT.toByteArray().length > 33 ? 64 : 32;
        int i3 = i2 * 2;
        byte[] bArr = new byte[i3];
        byte[] bArrC = b.c(bigIntegerT, i2);
        byte[] bArrC2 = b.c(bigIntegerT2, i2);
        for (int i4 = 0; i4 != i2; i4++) {
            bArr[i4] = bArrC[(i2 - i4) - 1];
        }
        for (int i5 = 0; i5 != i2; i5++) {
            bArr[i2 + i5] = bArrC2[(i2 - i5) - 1];
        }
        this.digest.update(bArr, 0, i3);
        byte[] bArr2 = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(bArr2, 0);
        return bArr2;
    }

    private static BigInteger toInteger(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i2 = 0; i2 != length; i2++) {
            bArr2[i2] = bArr[(bArr.length - i2) - 1];
        }
        return new BigInteger(1, bArr2);
    }

    public byte[] calculateAgreement(CipherParameters cipherParameters) {
        String str;
        ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) cipherParameters;
        ECDomainParameters parameters = this.key.getParameters();
        if (parameters.equals(eCPublicKeyParameters.getParameters())) {
            BigInteger bigIntegerMod = parameters.getH().multiply(this.ukm).multiply(this.key.getD()).mod(parameters.getN());
            q qVarA = b0.a(parameters.getCurve(), eCPublicKeyParameters.getQ());
            if (qVarA.j()) {
                str = "Infinity is not a valid public key for ECDHC";
            } else {
                q qVarN = qVarA.l(bigIntegerMod).n();
                if (!qVarN.j()) {
                    return fromPoint(qVarN);
                }
                str = "Infinity is not a valid agreement value for ECVKO";
            }
        } else {
            str = "ECVKO public key has wrong domain parameters";
        }
        e.f(str);
        return null;
    }

    public int getFieldSize() {
        return (this.key.getParameters().getCurve().k() + 7) / 8;
    }

    public void init(CipherParameters cipherParameters) {
        ParametersWithUKM parametersWithUKM = (ParametersWithUKM) cipherParameters;
        this.key = (ECPrivateKeyParameters) parametersWithUKM.getParameters();
        this.ukm = toInteger(parametersWithUKM.getUKM());
    }
}
