package org.bouncycastle.crypto.params;

import in.swiggy.android.widget.multisizemxn.item.n;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes8.dex */
public class TweakableBlockCipherParameters implements CipherParameters {
    private final KeyParameter key;
    private final byte[] tweak;

    public TweakableBlockCipherParameters(KeyParameter keyParameter, byte[] bArr) {
        this.key = keyParameter;
        this.tweak = n.g(bArr);
    }

    public KeyParameter getKey() {
        return this.key;
    }

    public byte[] getTweak() {
        return this.tweak;
    }
}
