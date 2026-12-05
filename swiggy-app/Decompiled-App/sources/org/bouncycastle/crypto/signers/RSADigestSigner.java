package org.bouncycastle.crypto.signers;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.teletrust.b;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.asn1.x509.c;
import org.bouncycastle.asn1.x509.e;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;

/* JADX INFO: loaded from: classes8.dex */
public class RSADigestSigner implements Signer {
    private static final Hashtable oidMap;
    private final a algId;
    private final Digest digest;
    private boolean forSigning;
    private final AsymmetricBlockCipher rsaEngine;

    static {
        Hashtable hashtable = new Hashtable();
        oidMap = hashtable;
        hashtable.put("RIPEMD128", b.b);
        hashtable.put("RIPEMD160", b.f89418a);
        hashtable.put("RIPEMD256", b.f89419c);
        hashtable.put("SHA-1", e.f89458a);
        hashtable.put("SHA-224", org.bouncycastle.asn1.nist.b.f89333d);
        hashtable.put("SHA-256", org.bouncycastle.asn1.nist.b.f89331a);
        hashtable.put("SHA-384", org.bouncycastle.asn1.nist.b.b);
        hashtable.put("SHA-512", org.bouncycastle.asn1.nist.b.f89332c);
        hashtable.put("SHA-512/224", org.bouncycastle.asn1.nist.b.f89334e);
        hashtable.put("SHA-512/256", org.bouncycastle.asn1.nist.b.f89335f);
        hashtable.put("SHA3-224", org.bouncycastle.asn1.nist.b.f89336g);
        hashtable.put("SHA3-256", org.bouncycastle.asn1.nist.b.f89337h);
        hashtable.put("SHA3-384", org.bouncycastle.asn1.nist.b.f89338i);
        hashtable.put("SHA3-512", org.bouncycastle.asn1.nist.b.f89339j);
        hashtable.put("MD2", org.bouncycastle.asn1.pkcs.b.f89361h);
        hashtable.put("MD4", org.bouncycastle.asn1.pkcs.b.f89362i);
        hashtable.put("MD5", org.bouncycastle.asn1.pkcs.b.f89363j);
    }

    public RSADigestSigner(Digest digest, k kVar) {
        this.rsaEngine = new PKCS1Encoding(new RSABlindedEngine());
        this.digest = digest;
        this.algId = kVar != null ? new a(kVar, n0.f89329a) : null;
    }

    private byte[] derEncode(byte[] bArr) throws IOException {
        a aVar = this.algId;
        if (aVar != null) {
            c cVar = new c();
            cVar.f89456a = n.g(bArr);
            cVar.b = aVar;
            return cVar.g("DER");
        }
        try {
            if (!(bArr instanceof c) && bArr != null) {
                Enumeration enumerationR = p.p(bArr).r();
                a.h(enumerationR.nextElement());
                byte[] bArr2 = l.p(enumerationR.nextElement()).f89324a;
            }
            return bArr;
        } catch (IllegalArgumentException e2) {
            kotlinx.io.a.r(e2.getMessage(), "malformed DigestInfo for NONEwithRSA hash: ");
            return null;
        }
    }

    @Override // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() throws DataLengthException, CryptoException {
        if (!this.forSigning) {
            defpackage.e.f("RSADigestSigner not initialised for signature generation.");
            return null;
        }
        byte[] bArr = new byte[this.digest.getDigestSize()];
        this.digest.doFinal(bArr, 0);
        try {
            byte[] bArrDerEncode = derEncode(bArr);
            return this.rsaEngine.processBlock(bArrDerEncode, 0, bArrDerEncode.length);
        } catch (IOException e2) {
            throw new CryptoException(com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("unable to encode signature: ")), e2);
        }
    }

    public String getAlgorithmName() {
        return this.digest.getAlgorithmName() + "withRSA";
    }

    @Override // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters) {
        this.forSigning = z;
        AsymmetricKeyParameter asymmetricKeyParameter = cipherParameters instanceof ParametersWithRandom ? (AsymmetricKeyParameter) ((ParametersWithRandom) cipherParameters).getParameters() : (AsymmetricKeyParameter) cipherParameters;
        if (z && !asymmetricKeyParameter.isPrivate()) {
            com.google.gson.internal.c.t("signing requires private key");
        } else if (!z && asymmetricKeyParameter.isPrivate()) {
            com.google.gson.internal.c.t("verification requires public key");
        } else {
            reset();
            this.rsaEngine.init(z, cipherParameters);
        }
    }

    @Override // org.bouncycastle.crypto.Signer
    public void reset() {
        this.digest.reset();
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte b) {
        this.digest.update(b);
    }

    @Override // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] bArr) {
        if (this.forSigning) {
            defpackage.e.f("RSADigestSigner not initialised for verification");
            return false;
        }
        int digestSize = this.digest.getDigestSize();
        byte[] bArr2 = new byte[digestSize];
        this.digest.doFinal(bArr2, 0);
        try {
            byte[] bArrProcessBlock = this.rsaEngine.processBlock(bArr, 0, bArr.length);
            byte[] bArrDerEncode = derEncode(bArr2);
            if (bArrProcessBlock.length == bArrDerEncode.length) {
                return n.m(bArrProcessBlock, bArrDerEncode);
            }
            if (bArrProcessBlock.length != bArrDerEncode.length - 2) {
                n.m(bArrDerEncode, bArrDerEncode);
                return false;
            }
            int length = (bArrProcessBlock.length - digestSize) - 2;
            int length2 = (bArrDerEncode.length - digestSize) - 2;
            bArrDerEncode[1] = (byte) (bArrDerEncode[1] - 2);
            bArrDerEncode[3] = (byte) (bArrDerEncode[3] - 2);
            int i2 = 0;
            for (int i3 = 0; i3 < digestSize; i3++) {
                i2 |= bArrProcessBlock[length + i3] ^ bArrDerEncode[length2 + i3];
            }
            for (int i4 = 0; i4 < length; i4++) {
                i2 |= bArrProcessBlock[i4] ^ bArrDerEncode[i4];
            }
            return i2 == 0;
        } catch (Exception unused) {
        }
    }

    public RSADigestSigner(Digest digest) {
        this(digest, (k) oidMap.get(digest.getAlgorithmName()));
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte[] bArr, int i2, int i3) {
        this.digest.update(bArr, i2, i3);
    }
}
