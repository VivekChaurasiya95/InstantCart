package org.bouncycastle.crypto.digests;

import kotlin.jvm.internal.u;
import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes8.dex */
public class SHA384Digest extends LongDigest {
    private static final int DIGEST_LENGTH = 48;

    public SHA384Digest(byte[] bArr) {
        restoreState(bArr);
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.util.e
    public e copy() {
        return new SHA384Digest(this);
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
        reset();
        return 48;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-384";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 48;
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
        this.H1 = -3766243637369397544L;
        this.H2 = 7105036623409894663L;
        this.H3 = -7973340178411365097L;
        this.H4 = 1526699215303891257L;
        this.H5 = 7436329637833083697L;
        this.H6 = -8163818279084223215L;
        this.H7 = -2662702644619276377L;
        this.H8 = 5167115440072839076L;
    }

    public SHA384Digest(SHA384Digest sHA384Digest) {
        super(sHA384Digest);
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.util.e
    public void reset(e eVar) {
        super.copyIn((SHA384Digest) eVar);
    }

    public SHA384Digest() {
    }
}
