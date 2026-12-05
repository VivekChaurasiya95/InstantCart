package org.bouncycastle.crypto;

import org.apache.commons.io.file.d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class StreamBlockCipher implements BlockCipher, StreamCipher {
    private final BlockCipher cipher;

    public StreamBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
    }

    public abstract byte calculateByte(byte b);

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws DataLengthException {
        int i5 = i2 + i3;
        if (i5 > bArr.length) {
            d.y("input buffer too small");
            return 0;
        }
        if (i4 + i3 > bArr2.length) {
            d.x("output buffer too short");
            return 0;
        }
        while (i2 < i5) {
            bArr2[i4] = calculateByte(bArr[i2]);
            i4++;
            i2++;
        }
        return i3;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public final byte returnByte(byte b) {
        return calculateByte(b);
    }
}
