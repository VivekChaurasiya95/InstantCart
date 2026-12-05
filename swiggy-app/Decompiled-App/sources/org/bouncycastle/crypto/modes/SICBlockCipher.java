package org.bouncycastle.crypto.modes;

import androidx.camera.camera2.internal.l;
import androidx.compose.runtime.f;
import com.google.gson.internal.c;
import defpackage.e;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Arrays;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.SkippingStreamCipher;
import org.bouncycastle.crypto.StreamBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes8.dex */
public class SICBlockCipher extends StreamBlockCipher implements SkippingStreamCipher {
    private byte[] IV;
    private final int blockSize;
    private int byteCount;
    private final BlockCipher cipher;
    private byte[] counter;
    private byte[] counterOut;

    public SICBlockCipher(BlockCipher blockCipher) {
        super(blockCipher);
        this.cipher = blockCipher;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.IV = new byte[blockSize];
        this.counter = new byte[blockSize];
        this.counterOut = new byte[blockSize];
        this.byteCount = 0;
    }

    private void adjustCounter(long j2) {
        long j3;
        long j4;
        int i2 = this.byteCount;
        int i3 = 5;
        if (j2 >= 0) {
            long j5 = (((long) i2) + j2) / ((long) this.blockSize);
            if (j5 > 255) {
                j4 = j5;
                while (i3 >= 1) {
                    long j6 = 1 << (i3 * 8);
                    while (j4 >= j6) {
                        incrementCounterAt(i3);
                        j4 -= j6;
                    }
                    i3--;
                }
            } else {
                j4 = j5;
            }
            incrementCounter((int) j4);
            this.byteCount = (int) ((j2 + ((long) this.byteCount)) - (((long) this.blockSize) * j5));
            return;
        }
        long j7 = ((-j2) - ((long) i2)) / ((long) this.blockSize);
        if (j7 > 255) {
            j3 = j7;
            while (i3 >= 1) {
                long j8 = 1 << (i3 * 8);
                while (j3 > j8) {
                    decrementCounterAt(i3);
                    j3 -= j8;
                }
                i3--;
            }
        } else {
            j3 = j7;
        }
        for (long j9 = 0; j9 != j3; j9++) {
            decrementCounterAt(0);
        }
        int i4 = (int) ((((long) this.blockSize) * j7) + ((long) this.byteCount) + j2);
        if (i4 >= 0) {
            this.byteCount = 0;
        } else {
            decrementCounterAt(0);
            this.byteCount = this.blockSize + i4;
        }
    }

    private void checkCounter() {
        if (this.IV.length >= this.blockSize) {
            return;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr = this.IV;
            if (i2 == bArr.length) {
                return;
            }
            if (this.counter[i2] != bArr[i2]) {
                e.f("Counter in CTR/SIC mode out of range.");
                return;
            }
            i2++;
        }
    }

    private void decrementCounterAt(int i2) {
        byte b;
        int length = this.counter.length - i2;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.counter;
            b = (byte) (bArr[length] - 1);
            bArr[length] = b;
        } while (b == -1);
    }

    private void incrementCounter(int i2) {
        byte[] bArr = this.counter;
        byte b = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + i2);
        if (b == 0 || bArr[bArr.length - 1] >= b) {
            return;
        }
        incrementCounterAt(1);
    }

    private void incrementCounterAt(int i2) {
        byte b;
        int length = this.counter.length - i2;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.counter;
            b = (byte) (bArr[length] + 1);
            bArr[length] = b;
        } while (b == 0);
    }

    @Override // org.bouncycastle.crypto.StreamBlockCipher
    public byte calculateByte(byte b) throws IllegalStateException, DataLengthException {
        int i2 = this.byteCount;
        if (i2 == 0) {
            this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
            byte[] bArr = this.counterOut;
            int i3 = this.byteCount;
            this.byteCount = i3 + 1;
            return (byte) (bArr[i3] ^ b);
        }
        byte[] bArr2 = this.counterOut;
        int i4 = i2 + 1;
        this.byteCount = i4;
        byte b2 = (byte) (b ^ bArr2[i2]);
        if (i4 == this.counter.length) {
            this.byteCount = 0;
            incrementCounterAt(0);
            checkCounter();
        }
        return b2;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/SIC";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long getPosition() {
        byte[] bArr = this.counter;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i2 = length - 1;
        while (i2 >= 1) {
            byte[] bArr3 = this.IV;
            int i3 = i2 < bArr3.length ? (bArr2[i2] & 255) - (bArr3[i2] & 255) : bArr2[i2] & 255;
            if (i3 < 0) {
                int i4 = i2 - 1;
                bArr2[i4] = (byte) (bArr2[i4] - 1);
                i3 += 256;
            }
            bArr2[i2] = (byte) i3;
            i2--;
        }
        return (u.p(bArr2, length - 8) * ((long) this.blockSize)) + ((long) this.byteCount);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof ParametersWithIV)) {
            c.t("CTR/SIC mode requires ParametersWithIV");
            return;
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        byte[] bArrG = n.g(parametersWithIV.getIV());
        this.IV = bArrG;
        int i2 = this.blockSize;
        if (i2 < bArrG.length) {
            c.t(l.r(new StringBuilder("CTR/SIC mode requires IV no greater than: "), this.blockSize, " bytes."));
            return;
        }
        int i3 = 8 > i2 / 2 ? i2 / 2 : 8;
        if (i2 - bArrG.length > i3) {
            f.i("CTR/SIC mode requires IV of at least: ", this.blockSize - i3, " bytes.");
            return;
        }
        if (parametersWithIV.getParameters() != null) {
            this.cipher.init(true, parametersWithIV.getParameters());
        }
        reset();
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i2, byte[] bArr2, int i3) throws IllegalStateException, DataLengthException {
        processBytes(bArr, i2, this.blockSize, bArr2, i3);
        return this.blockSize;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        Arrays.fill(this.counter, (byte) 0);
        byte[] bArr = this.IV;
        System.arraycopy(bArr, 0, this.counter, 0, bArr.length);
        this.cipher.reset();
        this.byteCount = 0;
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long seekTo(long j2) {
        reset();
        return skip(j2);
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long skip(long j2) {
        adjustCounter(j2);
        checkCounter();
        this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
        return j2;
    }
}
