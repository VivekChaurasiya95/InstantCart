package org.bouncycastle.crypto.ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public interface ECDecryptor {
    q decrypt(ECPair eCPair);

    void init(CipherParameters cipherParameters);
}
