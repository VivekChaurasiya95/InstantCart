package org.bouncycastle.crypto.ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public interface ECEncryptor {
    ECPair encrypt(q qVar);

    void init(CipherParameters cipherParameters);
}
