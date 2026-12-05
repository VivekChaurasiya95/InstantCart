package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.asn1.k;
import org.bouncycastle.crypto.DerivationParameters;

/* JADX INFO: loaded from: classes8.dex */
public class DHKDFParameters implements DerivationParameters {
    private k algorithm;
    private byte[] extraInfo;
    private int keySize;
    private byte[] z;

    public DHKDFParameters(k kVar, int i2, byte[] bArr, byte[] bArr2) {
        this.algorithm = kVar;
        this.keySize = i2;
        this.z = bArr;
        this.extraInfo = bArr2;
    }

    public k getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getExtraInfo() {
        return this.extraInfo;
    }

    public int getKeySize() {
        return this.keySize;
    }

    public byte[] getZ() {
        return this.z;
    }

    public DHKDFParameters(k kVar, int i2, byte[] bArr) {
        this(kVar, i2, bArr, null);
    }
}
