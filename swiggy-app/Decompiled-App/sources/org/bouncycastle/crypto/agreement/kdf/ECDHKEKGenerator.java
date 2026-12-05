package org.bouncycastle.crypto.agreement.kdf;

import com.google.gson.internal.c;
import java.io.IOException;
import kotlin.jvm.internal.u;
import org.apache.commons.io.file.d;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.DigestDerivationFunction;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.params.KDFParameters;

/* JADX INFO: loaded from: classes8.dex */
public class ECDHKEKGenerator implements DigestDerivationFunction {
    private k algorithm;
    private DigestDerivationFunction kdf;
    private int keySize;
    private byte[] z;

    public ECDHKEKGenerator(Digest digest) {
        this.kdf = new KDF2BytesGenerator(digest);
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i2, int i3) throws DataLengthException, IllegalArgumentException {
        if (i2 + i3 > bArr.length) {
            d.y("output buffer too small");
            return 0;
        }
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(new a(this.algorithm, n0.f89329a));
        dVar.a(new v0(true, 2, new p0(u.D(this.keySize)), 0));
        try {
            DigestDerivationFunction digestDerivationFunction = this.kdf;
            byte[] bArr2 = this.z;
            s0 s0Var = new s0(dVar);
            s0Var.b = -1;
            digestDerivationFunction.init(new KDFParameters(bArr2, s0Var.g("DER")));
            return this.kdf.generateBytes(bArr, i2, i3);
        } catch (IOException e2) {
            c.t(com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("unable to initialise kdf: ")));
            return 0;
        }
    }

    @Override // org.bouncycastle.crypto.DigestDerivationFunction
    public Digest getDigest() {
        return this.kdf.getDigest();
    }

    @Override // org.bouncycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        DHKDFParameters dHKDFParameters = (DHKDFParameters) derivationParameters;
        this.algorithm = dHKDFParameters.getAlgorithm();
        this.keySize = dHKDFParameters.getKeySize();
        this.z = dHKDFParameters.getZ();
    }
}
