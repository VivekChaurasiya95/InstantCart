package org.bouncycastle.crypto.agreement;

import com.google.gson.internal.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithID;
import org.bouncycastle.crypto.params.SM2KeyExchangePrivateParameters;
import org.bouncycastle.crypto.params.SM2KeyExchangePublicParameters;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.m;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes8.dex */
public class SM2KeyExchange {
    private final Digest digest;
    private ECDomainParameters ecParams;
    private ECPrivateKeyParameters ephemeralKey;
    private q ephemeralPubPoint;
    private boolean initiator;
    private ECPrivateKeyParameters staticKey;
    private q staticPubPoint;
    private byte[] userID;
    private int w;

    public SM2KeyExchange() {
        this(new SM3Digest());
    }

    private byte[] S1(Digest digest, q qVar, byte[] bArr) {
        digest.update((byte) 2);
        addFieldElement(digest, qVar.d());
        digest.update(bArr, 0, bArr.length);
        return digestDoFinal();
    }

    private byte[] S2(Digest digest, q qVar, byte[] bArr) {
        digest.update((byte) 3);
        addFieldElement(digest, qVar.d());
        digest.update(bArr, 0, bArr.length);
        return digestDoFinal();
    }

    private void addFieldElement(Digest digest, m mVar) {
        byte[] bArrE = mVar.e();
        digest.update(bArrE, 0, bArrE.length);
    }

    private void addUserID(Digest digest, byte[] bArr) {
        int length = bArr.length * 8;
        digest.update((byte) (length >>> 8));
        digest.update((byte) length);
        digest.update(bArr, 0, bArr.length);
    }

    private byte[] calculateInnerHash(Digest digest, q qVar, byte[] bArr, byte[] bArr2, q qVar2, q qVar3) {
        qVar.b();
        addFieldElement(digest, qVar.b);
        digest.update(bArr, 0, bArr.length);
        digest.update(bArr2, 0, bArr2.length);
        qVar2.b();
        addFieldElement(digest, qVar2.b);
        addFieldElement(digest, qVar2.d());
        qVar3.b();
        addFieldElement(digest, qVar3.b);
        addFieldElement(digest, qVar3.d());
        return digestDoFinal();
    }

    private q calculateU(SM2KeyExchangePublicParameters sM2KeyExchangePublicParameters) {
        ECDomainParameters parameters = this.staticKey.getParameters();
        q qVarA = b0.a(parameters.getCurve(), sM2KeyExchangePublicParameters.getStaticPublicKey().getQ());
        q qVarA2 = b0.a(parameters.getCurve(), sM2KeyExchangePublicParameters.getEphemeralPublicKey().getQ());
        q qVar = this.ephemeralPubPoint;
        qVar.b();
        BigInteger bigIntegerReduce = reduce(qVar.b.t());
        qVarA2.b();
        BigInteger bigIntegerReduce2 = reduce(qVarA2.b.t());
        BigInteger bigIntegerMod = this.ecParams.getH().multiply(this.staticKey.getD().add(bigIntegerReduce.multiply(this.ephemeralKey.getD()))).mod(this.ecParams.getN());
        return b0.m(qVarA, bigIntegerMod, qVarA2, bigIntegerMod.multiply(bigIntegerReduce2).mod(this.ecParams.getN())).n();
    }

    private byte[] digestDoFinal() {
        byte[] bArr = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(bArr, 0);
        return bArr;
    }

    private byte[] getZ(Digest digest, byte[] bArr, q qVar) {
        addUserID(digest, bArr);
        addFieldElement(digest, this.ecParams.getCurve().b);
        addFieldElement(digest, this.ecParams.getCurve().f89735c);
        q g2 = this.ecParams.getG();
        g2.b();
        addFieldElement(digest, g2.b);
        addFieldElement(digest, this.ecParams.getG().d());
        qVar.b();
        addFieldElement(digest, qVar.b);
        addFieldElement(digest, qVar.d());
        return digestDoFinal();
    }

    private byte[] kdf(q qVar, byte[] bArr, byte[] bArr2, int i2) {
        e eVar;
        e eVarCopy;
        int digestSize = this.digest.getDigestSize();
        byte[] bArr3 = new byte[Math.max(4, digestSize)];
        int i3 = (i2 + 7) / 8;
        byte[] bArr4 = new byte[i3];
        Digest digest = this.digest;
        if (digest instanceof e) {
            qVar.b();
            addFieldElement(digest, qVar.b);
            addFieldElement(this.digest, qVar.d());
            this.digest.update(bArr, 0, bArr.length);
            this.digest.update(bArr2, 0, bArr2.length);
            eVar = (e) this.digest;
            eVarCopy = eVar.copy();
        } else {
            eVar = null;
            eVarCopy = null;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            if (eVar != null) {
                eVar.reset(eVarCopy);
            } else {
                Digest digest2 = this.digest;
                qVar.b();
                addFieldElement(digest2, qVar.b);
                addFieldElement(this.digest, qVar.d());
                this.digest.update(bArr, 0, bArr.length);
                this.digest.update(bArr2, 0, bArr2.length);
            }
            i5++;
            u.B(i5, bArr3, 0);
            this.digest.update(bArr3, 0, 4);
            this.digest.doFinal(bArr3, 0);
            int iMin = Math.min(digestSize, i3 - i4);
            System.arraycopy(bArr3, 0, bArr4, i4, iMin);
            i4 += iMin;
        }
        return bArr4;
    }

    private BigInteger reduce(BigInteger bigInteger) {
        return bigInteger.and(BigInteger.valueOf(1L).shiftLeft(this.w).subtract(BigInteger.valueOf(1L))).setBit(this.w);
    }

    public byte[] calculateKey(int i2, CipherParameters cipherParameters) {
        SM2KeyExchangePublicParameters sM2KeyExchangePublicParameters;
        byte[] id;
        if (cipherParameters instanceof ParametersWithID) {
            ParametersWithID parametersWithID = (ParametersWithID) cipherParameters;
            sM2KeyExchangePublicParameters = (SM2KeyExchangePublicParameters) parametersWithID.getParameters();
            id = parametersWithID.getID();
        } else {
            sM2KeyExchangePublicParameters = (SM2KeyExchangePublicParameters) cipherParameters;
            id = new byte[0];
        }
        byte[] z = getZ(this.digest, this.userID, this.staticPubPoint);
        byte[] z2 = getZ(this.digest, id, sM2KeyExchangePublicParameters.getStaticPublicKey().getQ());
        q qVarCalculateU = calculateU(sM2KeyExchangePublicParameters);
        return this.initiator ? kdf(qVarCalculateU, z, z2, i2) : kdf(qVarCalculateU, z2, z, i2);
    }

    public byte[][] calculateKeyWithConfirmation(int i2, byte[] bArr, CipherParameters cipherParameters) {
        SM2KeyExchangePublicParameters sM2KeyExchangePublicParameters;
        byte[] id;
        if (cipherParameters instanceof ParametersWithID) {
            ParametersWithID parametersWithID = (ParametersWithID) cipherParameters;
            sM2KeyExchangePublicParameters = (SM2KeyExchangePublicParameters) parametersWithID.getParameters();
            id = parametersWithID.getID();
        } else {
            sM2KeyExchangePublicParameters = (SM2KeyExchangePublicParameters) cipherParameters;
            id = new byte[0];
        }
        if (this.initiator && bArr == null) {
            c.t("if initiating, confirmationTag must be set");
            return null;
        }
        byte[] z = getZ(this.digest, this.userID, this.staticPubPoint);
        byte[] z2 = getZ(this.digest, id, sM2KeyExchangePublicParameters.getStaticPublicKey().getQ());
        q qVarCalculateU = calculateU(sM2KeyExchangePublicParameters);
        if (!this.initiator) {
            byte[] bArrKdf = kdf(qVarCalculateU, z2, z, i2);
            byte[] bArrCalculateInnerHash = calculateInnerHash(this.digest, qVarCalculateU, z2, z, sM2KeyExchangePublicParameters.getEphemeralPublicKey().getQ(), this.ephemeralPubPoint);
            return new byte[][]{bArrKdf, S1(this.digest, qVarCalculateU, bArrCalculateInnerHash), S2(this.digest, qVarCalculateU, bArrCalculateInnerHash)};
        }
        byte[] bArrKdf2 = kdf(qVarCalculateU, z, z2, i2);
        byte[] bArrCalculateInnerHash2 = calculateInnerHash(this.digest, qVarCalculateU, z, z2, this.ephemeralPubPoint, sM2KeyExchangePublicParameters.getEphemeralPublicKey().getQ());
        if (n.m(S1(this.digest, qVarCalculateU, bArrCalculateInnerHash2), bArr)) {
            return new byte[][]{bArrKdf2, S2(this.digest, qVarCalculateU, bArrCalculateInnerHash2)};
        }
        defpackage.e.f("confirmation tag mismatch");
        return null;
    }

    public void init(CipherParameters cipherParameters) {
        SM2KeyExchangePrivateParameters sM2KeyExchangePrivateParameters;
        if (cipherParameters instanceof ParametersWithID) {
            ParametersWithID parametersWithID = (ParametersWithID) cipherParameters;
            sM2KeyExchangePrivateParameters = (SM2KeyExchangePrivateParameters) parametersWithID.getParameters();
            this.userID = parametersWithID.getID();
        } else {
            sM2KeyExchangePrivateParameters = (SM2KeyExchangePrivateParameters) cipherParameters;
            this.userID = new byte[0];
        }
        this.initiator = sM2KeyExchangePrivateParameters.isInitiator();
        this.staticKey = sM2KeyExchangePrivateParameters.getStaticPrivateKey();
        this.ephemeralKey = sM2KeyExchangePrivateParameters.getEphemeralPrivateKey();
        this.ecParams = this.staticKey.getParameters();
        this.staticPubPoint = sM2KeyExchangePrivateParameters.getStaticPublicPoint();
        this.ephemeralPubPoint = sM2KeyExchangePrivateParameters.getEphemeralPublicPoint();
        this.w = (this.ecParams.getCurve().k() / 2) - 1;
    }

    public SM2KeyExchange(Digest digest) {
        this.digest = digest;
    }
}
