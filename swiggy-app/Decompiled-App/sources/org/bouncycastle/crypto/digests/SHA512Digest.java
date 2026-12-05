package org.bouncycastle.crypto.digests;

import kotlin.jvm.internal.u;
import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes8.dex */
public class SHA512Digest extends LongDigest {
    private static final int DIGEST_LENGTH = 64;

    public SHA512Digest(byte[] bArr) {
        restoreState(bArr);
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.util.e
    public e copy() {
        return new SHA512Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i2) {
        finish();
        u.T(this.H1, bArr, i2);
        u.T(this.H2, bArr, i2 + 8);
        u.T(this.H3, bArr, i2 + 16);
        u.T(this.H4, bArr, i2 + 24);
        u.T(this.H5, bArr, i2 + 32);
        u.T(this.H6, bArr, i2 + 40);
        u.T(this.H7, bArr, i2 + 48);
        u.T(this.H8, bArr, i2 + 56);
        reset();
        return 64;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-512";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 64;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[getEncodedStateSize()];
        super.populateState(bArr);
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 7640891576956012808L;
        this.H2 = -4942790177534073029L;
        this.H3 = 4354685564936845355L;
        this.H4 = -6534734903238641935L;
        this.H5 = 5840696475078001361L;
        this.H6 = -7276294671716946913L;
        this.H7 = 2270897969802886507L;
        this.H8 = 6620516959819538809L;
    }

    public SHA512Digest(SHA512Digest sHA512Digest) {
        super(sHA512Digest);
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.util.e
    public void reset(e eVar) {
        copyIn((SHA512Digest) eVar);
    }

    public SHA512Digest() {
    }
}
