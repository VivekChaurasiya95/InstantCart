package org.bouncycastle.crypto.kems;

import com.google.gson.internal.c;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.KeyEncapsulation;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.KDFParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.n;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.r;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class ECIESKeyEncapsulation implements KeyEncapsulation {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private boolean CofactorMode;
    private boolean OldCofactorMode;
    private boolean SingleHashMode;
    private DerivationFunction kdf;
    private ECKeyParameters key;
    private SecureRandom rnd;

    public ECIESKeyEncapsulation(DerivationFunction derivationFunction, SecureRandom secureRandom, boolean z, boolean z2, boolean z3) {
        this.kdf = derivationFunction;
        this.rnd = secureRandom;
        this.CofactorMode = z;
        if (z) {
            this.OldCofactorMode = false;
        } else {
            this.OldCofactorMode = z2;
        }
        this.SingleHashMode = z3;
    }

    public n createBasePointMultiplier() {
        return new r(0);
    }

    @Override // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters decrypt(byte[] bArr, int i2, int i3, int i4) throws IllegalArgumentException {
        ECKeyParameters eCKeyParameters = this.key;
        if (!(eCKeyParameters instanceof ECPrivateKeyParameters)) {
            c.t("Private key required for encryption");
            return null;
        }
        ECPrivateKeyParameters eCPrivateKeyParameters = (ECPrivateKeyParameters) eCKeyParameters;
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        h curve = parameters.getCurve();
        BigInteger n = parameters.getN();
        BigInteger h2 = parameters.getH();
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        q qVarG = curve.g(bArr2);
        if (this.CofactorMode || this.OldCofactorMode) {
            qVarG = qVarG.l(h2);
        }
        BigInteger d2 = eCPrivateKeyParameters.getD();
        if (this.CofactorMode) {
            d2 = d2.multiply(parameters.getHInv()).mod(n);
        }
        q qVarN = qVarG.l(d2).n();
        qVarN.b();
        return deriveKey(i4, bArr2, qVarN.b.e());
    }

    public KeyParameter deriveKey(int i2, byte[] bArr, byte[] bArr2) {
        if (!this.SingleHashMode) {
            byte[] bArrK = in.swiggy.android.widget.multisizemxn.item.n.k(bArr, bArr2);
            Arrays.fill(bArr2, (byte) 0);
            bArr2 = bArrK;
        }
        try {
            this.kdf.init(new KDFParameters(bArr2, null));
            byte[] bArr3 = new byte[i2];
            this.kdf.generateBytes(bArr3, 0, i2);
            return new KeyParameter(bArr3);
        } finally {
            Arrays.fill(bArr2, (byte) 0);
        }
    }

    @Override // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters encrypt(byte[] bArr, int i2, int i3) throws IllegalArgumentException {
        ECKeyParameters eCKeyParameters = this.key;
        if (!(eCKeyParameters instanceof ECPublicKeyParameters)) {
            c.t("Public key required for encryption");
            return null;
        }
        ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) eCKeyParameters;
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        h curve = parameters.getCurve();
        BigInteger n = parameters.getN();
        BigInteger h2 = parameters.getH();
        BigInteger bigIntegerF = b.f(ONE, n, this.rnd);
        q[] qVarArr = {((in.swiggy.android.foodcartcommons.services.c) createBasePointMultiplier()).K(parameters.getG(), bigIntegerF), eCPublicKeyParameters.getQ().l(this.OldCofactorMode ? bigIntegerF.multiply(h2).mod(n) : bigIntegerF)};
        curve.getClass();
        curve.o(qVarArr, 0, 2, null);
        q qVar = qVarArr[0];
        q qVar2 = qVarArr[1];
        byte[] bArrF = qVar.f();
        System.arraycopy(bArrF, 0, bArr, i2, bArrF.length);
        qVar2.b();
        return deriveKey(i3, bArrF, qVar2.b.e());
    }

    @Override // org.bouncycastle.crypto.KeyEncapsulation
    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof ECKeyParameters) {
            this.key = (ECKeyParameters) cipherParameters;
        } else {
            c.t("EC key required");
        }
    }

    public ECIESKeyEncapsulation(DerivationFunction derivationFunction, SecureRandom secureRandom) {
        this.kdf = derivationFunction;
        this.rnd = secureRandom;
        this.CofactorMode = false;
        this.OldCofactorMode = false;
        this.SingleHashMode = false;
    }

    public CipherParameters decrypt(byte[] bArr, int i2) {
        return decrypt(bArr, 0, bArr.length, i2);
    }

    public CipherParameters encrypt(byte[] bArr, int i2) {
        return encrypt(bArr, 0, i2);
    }
}
