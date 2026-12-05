package org.bouncycastle.crypto.params;

import in.swiggy.android.widget.multisizemxn.item.n;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes8.dex */
public class IESParameters implements CipherParameters {
    private byte[] derivation;
    private byte[] encoding;
    private int macKeySize;

    public IESParameters(byte[] bArr, byte[] bArr2, int i2) {
        this.derivation = n.g(bArr);
        this.encoding = n.g(bArr2);
        this.macKeySize = i2;
    }

    public byte[] getDerivationV() {
        return n.g(this.derivation);
    }

    public byte[] getEncodingV() {
        return n.g(this.encoding);
    }

    public int getMacKeySize() {
        return this.macKeySize;
    }
}
