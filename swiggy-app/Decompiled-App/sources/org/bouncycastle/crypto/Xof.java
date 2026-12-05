package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public interface Xof extends ExtendedDigest {
    int doFinal(byte[] bArr, int i2, int i3);

    int doOutput(byte[] bArr, int i2, int i3);
}
