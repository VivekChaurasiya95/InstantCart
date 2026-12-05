package org.bouncycastle.crypto.agreement.kdf;

import com.google.android.gms.internal.ads.a;
import com.google.gson.internal.c;
import java.io.IOException;
import kotlin.jvm.internal.u;
import org.apache.commons.io.file.d;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;

/* JADX INFO: loaded from: classes8.dex */
public class DHKEKGenerator implements DerivationFunction {
    private k algorithm;
    private final Digest digest;
    private int keySize;
    private byte[] partyAInfo;
    private byte[] z;

    public DHKEKGenerator(Digest digest) {
        this.digest = digest;
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i2, int i3) throws DataLengthException, IllegalArgumentException {
        int i4 = i3;
        int i5 = 0;
        int i6 = i2;
        if (bArr.length - i4 < i6) {
            d.x("output buffer too small");
            return 0;
        }
        long j2 = i4;
        int digestSize = this.digest.getDigestSize();
        if (j2 > 8589934591L) {
            c.t("Output length too large");
            return 0;
        }
        long j3 = digestSize;
        int i7 = (int) (((j2 + j3) - 1) / j3);
        byte[] bArr2 = new byte[this.digest.getDigestSize()];
        int i8 = 0;
        int i9 = 1;
        while (true) {
            Digest digest = this.digest;
            if (i8 >= i7) {
                digest.reset();
                return (int) j2;
            }
            byte[] bArr3 = this.z;
            digest.update(bArr3, i5, bArr3.length);
            org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
            org.bouncycastle.asn1.d dVar2 = new org.bouncycastle.asn1.d();
            dVar2.a(this.algorithm);
            dVar2.a(new p0(u.D(i9)));
            s0 s0Var = new s0(dVar2);
            s0Var.b = -1;
            dVar.a(s0Var);
            byte[] bArr4 = this.partyAInfo;
            if (bArr4 != null) {
                dVar.a(new v0(true, 0, new p0(bArr4), 0));
            }
            int i10 = i7;
            dVar.a(new v0(true, 2, new p0(u.D(this.keySize)), 0));
            try {
                s0 s0Var2 = new s0(dVar);
                s0Var2.b = -1;
                byte[] bArrG = s0Var2.g("DER");
                this.digest.update(bArrG, 0, bArrG.length);
                this.digest.doFinal(bArr2, 0);
                if (i4 > digestSize) {
                    System.arraycopy(bArr2, 0, bArr, i6, digestSize);
                    i6 += digestSize;
                    i4 -= digestSize;
                } else {
                    System.arraycopy(bArr2, 0, bArr, i6, i4);
                }
                i9++;
                i8++;
                i7 = i10;
                i5 = 0;
            } catch (IOException e2) {
                c.t(a.e(e2, new StringBuilder("unable to encode parameter info: ")));
                return 0;
            }
        }
    }

    public Digest getDigest() {
        return this.digest;
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        DHKDFParameters dHKDFParameters = (DHKDFParameters) derivationParameters;
        this.algorithm = dHKDFParameters.getAlgorithm();
        this.keySize = dHKDFParameters.getKeySize();
        this.z = dHKDFParameters.getZ();
        this.partyAInfo = dHKDFParameters.getExtraInfo();
    }
}
