package org.bouncycastle.crypto.params;

import in.swiggy.android.widget.multisizemxn.item.n;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes8.dex */
public class AEADParameters implements CipherParameters {
    private byte[] associatedText;
    private KeyParameter key;
    private int macSize;
    private byte[] nonce;

    public AEADParameters(KeyParameter keyParameter, int i2, byte[] bArr, byte[] bArr2) {
        this.key = keyParameter;
        this.nonce = n.g(bArr);
        this.macSize = i2;
        this.associatedText = n.g(bArr2);
    }

    public byte[] getAssociatedText() {
        return n.g(this.associatedText);
    }

    public KeyParameter getKey() {
        return this.key;
    }

    public int getMacSize() {
        return this.macSize;
    }

    public byte[] getNonce() {
        return n.g(this.nonce);
    }

    public AEADParameters(KeyParameter keyParameter, int i2, byte[] bArr) {
        this(keyParameter, i2, bArr, null);
    }
}
