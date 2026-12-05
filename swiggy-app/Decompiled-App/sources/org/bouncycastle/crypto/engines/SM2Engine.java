package org.bouncycastle.crypto.engines;

import androidx.activity.a;
import com.google.gson.internal.c;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import kotlin.jvm.internal.u;
import org.apache.commons.io.file.d;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.SM3Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECKeyParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.math.ec.m;
import org.bouncycastle.math.ec.n;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.math.ec.r;
import org.bouncycastle.util.b;
import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes8.dex */
public class SM2Engine {
    private int curveLength;
    private final Digest digest;
    private ECKeyParameters ecKey;
    private ECDomainParameters ecParams;
    private boolean forEncryption;
    private final Mode mode;
    private SecureRandom random;

    /* JADX INFO: renamed from: org.bouncycastle.crypto.engines.SM2Engine$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$bouncycastle$crypto$engines$SM2Engine$Mode;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$org$bouncycastle$crypto$engines$SM2Engine$Mode = iArr;
            try {
                iArr[Mode.C1C3C2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public enum Mode {
        C1C2C3,
        C1C3C2
    }

    public SM2Engine(Digest digest, Mode mode) {
        if (mode == null) {
            c.t("mode cannot be NULL");
            throw null;
        }
        this.digest = digest;
        this.mode = mode;
    }

    private void addFieldElement(Digest digest, m mVar) {
        byte[] bArrC = b.c(mVar.t(), this.curveLength);
        digest.update(bArrC, 0, bArrC.length);
    }

    private byte[] decrypt(byte[] bArr, int i2, int i3) throws InvalidCipherTextException {
        String str;
        int i4;
        int i5 = (this.curveLength * 2) + 1;
        byte[] bArr2 = new byte[i5];
        System.arraycopy(bArr, i2, bArr2, 0, i5);
        q qVarG = this.ecParams.getCurve().g(bArr2);
        if (qVarG.l(this.ecParams.getH()).j()) {
            str = "[h]C1 at infinity";
        } else {
            q qVarN = qVarG.l(((ECPrivateKeyParameters) this.ecKey).getD()).n();
            int digestSize = this.digest.getDigestSize();
            int i6 = (i3 - i5) - digestSize;
            byte[] bArr3 = new byte[i6];
            Mode mode = this.mode;
            Mode mode2 = Mode.C1C3C2;
            if (mode == mode2) {
                System.arraycopy(bArr, i2 + i5 + digestSize, bArr3, 0, i6);
            } else {
                System.arraycopy(bArr, i2 + i5, bArr3, 0, i6);
            }
            kdf(this.digest, qVarN, bArr3);
            int digestSize2 = this.digest.getDigestSize();
            byte[] bArr4 = new byte[digestSize2];
            Digest digest = this.digest;
            qVarN.b();
            addFieldElement(digest, qVarN.b);
            this.digest.update(bArr3, 0, i6);
            addFieldElement(this.digest, qVarN.d());
            this.digest.doFinal(bArr4, 0);
            if (this.mode == mode2) {
                i4 = 0;
                for (int i7 = 0; i7 != digestSize2; i7++) {
                    i4 |= bArr4[i7] ^ bArr[(i2 + i5) + i7];
                }
            } else {
                int i8 = 0;
                for (int i9 = 0; i9 != digestSize2; i9++) {
                    i8 |= bArr4[i9] ^ bArr[a.a(i2, i5, i6, i9)];
                }
                i4 = i8;
            }
            Arrays.fill(bArr2, (byte) 0);
            Arrays.fill(bArr4, (byte) 0);
            if (i4 == 0) {
                return bArr3;
            }
            Arrays.fill(bArr3, (byte) 0);
            str = "invalid cipher text";
        }
        d.r(str);
        return null;
    }

    private byte[] encrypt(byte[] bArr, int i2, int i3) throws InvalidCipherTextException {
        byte[] bArrF;
        q qVarN;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        n nVarCreateBasePointMultiplier = createBasePointMultiplier();
        do {
            BigInteger bigIntegerNextK = nextK();
            bArrF = ((in.swiggy.android.foodcartcommons.services.c) nVarCreateBasePointMultiplier).K(this.ecParams.getG(), bigIntegerNextK).n().f();
            qVarN = ((ECPublicKeyParameters) this.ecKey).getQ().l(bigIntegerNextK).n();
            kdf(this.digest, qVarN, bArr2);
        } while (notEncrypted(bArr2, bArr, i2));
        byte[] bArr3 = new byte[this.digest.getDigestSize()];
        Digest digest = this.digest;
        qVarN.b();
        addFieldElement(digest, qVarN.b);
        this.digest.update(bArr, i2, i3);
        addFieldElement(this.digest, qVarN.d());
        this.digest.doFinal(bArr3, 0);
        return AnonymousClass1.$SwitchMap$org$bouncycastle$crypto$engines$SM2Engine$Mode[this.mode.ordinal()] != 1 ? in.swiggy.android.widget.multisizemxn.item.n.l(bArrF, bArr2, bArr3) : in.swiggy.android.widget.multisizemxn.item.n.l(bArrF, bArr3, bArr2);
    }

    private void kdf(Digest digest, q qVar, byte[] bArr) {
        e eVar;
        e eVarCopy;
        int digestSize = digest.getDigestSize();
        byte[] bArr2 = new byte[Math.max(4, digestSize)];
        if (digest instanceof e) {
            qVar.b();
            addFieldElement(digest, qVar.b);
            addFieldElement(digest, qVar.d());
            eVar = (e) digest;
            eVarCopy = eVar.copy();
        } else {
            eVar = null;
            eVarCopy = null;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr.length) {
            if (eVar != null) {
                eVar.reset(eVarCopy);
            } else {
                qVar.b();
                addFieldElement(digest, qVar.b);
                addFieldElement(digest, qVar.d());
            }
            i3++;
            u.B(i3, bArr2, 0);
            digest.update(bArr2, 0, 4);
            digest.doFinal(bArr2, 0);
            int iMin = Math.min(digestSize, bArr.length - i2);
            xor(bArr, bArr2, i2, iMin);
            i2 += iMin;
        }
    }

    private BigInteger nextK() {
        int iBitLength = this.ecParams.getN().bitLength();
        while (true) {
            BigInteger bigIntegerE = b.e(this.random, iBitLength);
            if (!bigIntegerE.equals(b.f90040a) && bigIntegerE.compareTo(this.ecParams.getN()) < 0) {
                return bigIntegerE;
            }
        }
    }

    private boolean notEncrypted(byte[] bArr, byte[] bArr2, int i2) {
        for (int i3 = 0; i3 != bArr.length; i3++) {
            if (bArr[i3] != bArr2[i2 + i3]) {
                return false;
            }
        }
        return true;
    }

    private void xor(byte[] bArr, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 != i3; i4++) {
            int i5 = i2 + i4;
            bArr[i5] = (byte) (bArr[i5] ^ bArr2[i4]);
        }
    }

    public n createBasePointMultiplier() {
        return new r(0);
    }

    public int getOutputSize(int i2) {
        return this.digest.getDigestSize() + androidx.compose.ui.unit.a.a(this.curveLength, 2, 1, i2);
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        this.forEncryption = z;
        if (z) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            ECKeyParameters eCKeyParameters = (ECKeyParameters) parametersWithRandom.getParameters();
            this.ecKey = eCKeyParameters;
            this.ecParams = eCKeyParameters.getParameters();
            if (((ECPublicKeyParameters) this.ecKey).getQ().l(this.ecParams.getH()).j()) {
                c.t("invalid key: [h]Q at infinity");
                return;
            }
            this.random = parametersWithRandom.getRandom();
        } else {
            ECKeyParameters eCKeyParameters2 = (ECKeyParameters) cipherParameters;
            this.ecKey = eCKeyParameters2;
            this.ecParams = eCKeyParameters2.getParameters();
        }
        this.curveLength = (this.ecParams.getCurve().k() + 7) / 8;
    }

    public byte[] processBlock(byte[] bArr, int i2, int i3) throws InvalidCipherTextException {
        return this.forEncryption ? encrypt(bArr, i2, i3) : decrypt(bArr, i2, i3);
    }

    public SM2Engine(Digest digest) {
        this(digest, Mode.C1C2C3);
    }

    public SM2Engine() {
        this(new SM3Digest());
    }

    public SM2Engine(Mode mode) {
        this(new SM3Digest(), mode);
    }
}
