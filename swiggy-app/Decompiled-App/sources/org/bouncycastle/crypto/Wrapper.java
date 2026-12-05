package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public interface Wrapper {
    String getAlgorithmName();

    void init(boolean z, CipherParameters cipherParameters);

    byte[] unwrap(byte[] bArr, int i2, int i3) throws InvalidCipherTextException;

    byte[] wrap(byte[] bArr, int i2, int i3);
}
