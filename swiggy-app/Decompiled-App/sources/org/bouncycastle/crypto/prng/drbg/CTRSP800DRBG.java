package org.bouncycastle.crypto.prng.drbg;

import com.google.gson.internal.c;
import com.newrelic.agent.android.logging.MessageValidator;
import defpackage.e;
import in.swiggy.android.widget.multisizemxn.item.n;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.util.encoders.a;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class CTRSP800DRBG implements SP80090DRBG {
    private static final int AES_MAX_BITS_REQUEST = 262144;
    private static final long AES_RESEED_MAX = 140737488355328L;
    private static final byte[] K_BITS = a.c("000102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F");
    private static final int TDEA_MAX_BITS_REQUEST = 4096;
    private static final long TDEA_RESEED_MAX = 2147483648L;
    private byte[] _Key;
    private byte[] _V;
    private BlockCipher _engine;
    private EntropySource _entropySource;
    private boolean _isTDEA;
    private int _keySizeInBits;
    private long _reseedCounter = 0;
    private int _securityStrength;
    private int _seedLength;

    public CTRSP800DRBG(BlockCipher blockCipher, int i2, int i3, EntropySource entropySource, byte[] bArr, byte[] bArr2) {
        this._isTDEA = false;
        this._entropySource = entropySource;
        this._engine = blockCipher;
        this._keySizeInBits = i2;
        this._securityStrength = i3;
        this._seedLength = (blockCipher.getBlockSize() * 8) + i2;
        this._isTDEA = isTDEA(blockCipher);
        if (i3 > 256) {
            c.t("Requested security strength is not supported by the derivation function");
            throw null;
        }
        if (getMaxSecurityStrength(blockCipher, i2) < i3) {
            c.t("Requested security strength is not supported by block cipher and key size");
            throw null;
        }
        if (entropySource.entropySize() >= i3) {
            CTR_DRBG_Instantiate_algorithm(getEntropy(), bArr2, bArr);
        } else {
            c.t("Not enough entropy for security strength required");
            throw null;
        }
    }

    private void BCC(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int blockSize = this._engine.getBlockSize();
        byte[] bArr5 = new byte[blockSize];
        int length = bArr4.length / blockSize;
        byte[] bArr6 = new byte[blockSize];
        this._engine.init(true, new KeyParameter(expandKey(bArr2)));
        this._engine.processBlock(bArr3, 0, bArr5, 0);
        for (int i2 = 0; i2 < length; i2++) {
            XOR(bArr6, bArr5, bArr4, i2 * blockSize);
            this._engine.processBlock(bArr6, 0, bArr5, 0);
        }
        System.arraycopy(bArr5, 0, bArr, 0, bArr.length);
    }

    private byte[] Block_Cipher_df(byte[] bArr, int i2) {
        int blockSize = this._engine.getBlockSize();
        int length = bArr.length;
        int i3 = i2 / 8;
        byte[] bArr2 = new byte[((((length + 9) + blockSize) - 1) / blockSize) * blockSize];
        copyIntToByteArray(bArr2, length, 0);
        copyIntToByteArray(bArr2, i3, 4);
        System.arraycopy(bArr, 0, bArr2, 8, length);
        bArr2[length + 8] = -128;
        int i4 = this._keySizeInBits;
        int i5 = (i4 / 8) + blockSize;
        byte[] bArr3 = new byte[i5];
        byte[] bArr4 = new byte[blockSize];
        byte[] bArr5 = new byte[blockSize];
        int i6 = i4 / 8;
        byte[] bArr6 = new byte[i6];
        System.arraycopy(K_BITS, 0, bArr6, 0, i6);
        int i7 = 0;
        while (true) {
            int i8 = i7 * blockSize;
            if (i8 * 8 >= (blockSize * 8) + this._keySizeInBits) {
                break;
            }
            copyIntToByteArray(bArr5, i7, 0);
            BCC(bArr4, bArr6, bArr5, bArr2);
            int i9 = i5 - i8;
            if (i9 > blockSize) {
                i9 = blockSize;
            }
            System.arraycopy(bArr4, 0, bArr3, i8, i9);
            i7++;
        }
        byte[] bArr7 = new byte[blockSize];
        System.arraycopy(bArr3, 0, bArr6, 0, i6);
        System.arraycopy(bArr3, i6, bArr7, 0, blockSize);
        byte[] bArr8 = new byte[i3];
        this._engine.init(true, new KeyParameter(expandKey(bArr6)));
        int i10 = 0;
        while (true) {
            int i11 = i10 * blockSize;
            if (i11 >= i3) {
                return bArr8;
            }
            this._engine.processBlock(bArr7, 0, bArr7, 0);
            int i12 = i3 - i11;
            if (i12 > blockSize) {
                i12 = blockSize;
            }
            System.arraycopy(bArr7, 0, bArr8, i11, i12);
            i10++;
        }
    }

    private void CTR_DRBG_Instantiate_algorithm(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrBlock_Cipher_df = Block_Cipher_df(n.l(bArr, bArr2, bArr3), this._seedLength);
        int blockSize = this._engine.getBlockSize();
        byte[] bArr4 = new byte[(this._keySizeInBits + 7) / 8];
        this._Key = bArr4;
        byte[] bArr5 = new byte[blockSize];
        this._V = bArr5;
        CTR_DRBG_Update(bArrBlock_Cipher_df, bArr4, bArr5);
        this._reseedCounter = 1L;
    }

    private void CTR_DRBG_Reseed_algorithm(byte[] bArr) {
        CTR_DRBG_Update(Block_Cipher_df(n.k(getEntropy(), bArr), this._seedLength), this._Key, this._V);
        this._reseedCounter = 1L;
    }

    private void CTR_DRBG_Update(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int length = bArr.length;
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[this._engine.getBlockSize()];
        int blockSize = this._engine.getBlockSize();
        this._engine.init(true, new KeyParameter(expandKey(bArr2)));
        int i2 = 0;
        while (true) {
            int i3 = i2 * blockSize;
            if (i3 >= bArr.length) {
                XOR(bArr4, bArr, bArr4, 0);
                System.arraycopy(bArr4, 0, bArr2, 0, bArr2.length);
                System.arraycopy(bArr4, bArr2.length, bArr3, 0, bArr3.length);
                return;
            } else {
                addOneTo(bArr3);
                this._engine.processBlock(bArr3, 0, bArr5, 0);
                int i4 = length - i3;
                if (i4 > blockSize) {
                    i4 = blockSize;
                }
                System.arraycopy(bArr5, 0, bArr4, i3, i4);
                i2++;
            }
        }
    }

    private void XOR(byte[] bArr, byte[] bArr2, byte[] bArr3, int i2) {
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr2[i3] ^ bArr3[i3 + i2]);
        }
    }

    private void addOneTo(byte[] bArr) {
        int i2 = 1;
        for (int i3 = 1; i3 <= bArr.length; i3++) {
            int i4 = (bArr[bArr.length - i3] & 255) + i2;
            i2 = i4 > 255 ? 1 : 0;
            bArr[bArr.length - i3] = (byte) i4;
        }
    }

    private void copyIntToByteArray(byte[] bArr, int i2, int i3) {
        bArr[i3] = (byte) (i2 >> 24);
        bArr[i3 + 1] = (byte) (i2 >> 16);
        bArr[i3 + 2] = (byte) (i2 >> 8);
        bArr[i3 + 3] = (byte) i2;
    }

    private byte[] getEntropy() {
        byte[] entropy = this._entropySource.getEntropy();
        if (entropy.length >= (this._securityStrength + 7) / 8) {
            return entropy;
        }
        e.f("Insufficient entropy provided by entropy source");
        return null;
    }

    private int getMaxSecurityStrength(BlockCipher blockCipher, int i2) {
        if (isTDEA(blockCipher) && i2 == 168) {
            return 112;
        }
        if (blockCipher.getAlgorithmName().equals(CLConstants.AES_KEY_VAULT_KEY)) {
            return i2;
        }
        return -1;
    }

    private boolean isTDEA(BlockCipher blockCipher) {
        return blockCipher.getAlgorithmName().equals("DESede") || blockCipher.getAlgorithmName().equals("TDEA");
    }

    private void padKey(byte[] bArr, int i2, byte[] bArr2, int i3) {
        bArr2[i3] = (byte) (bArr[i2] & 254);
        int i4 = i2 + 1;
        bArr2[i3 + 1] = (byte) ((bArr[i2] << 7) | ((bArr[i4] & 252) >>> 1));
        int i5 = bArr[i4] << 6;
        int i6 = i2 + 2;
        bArr2[i3 + 2] = (byte) (i5 | ((bArr[i6] & 248) >>> 2));
        int i7 = bArr[i6] << 5;
        int i8 = i2 + 3;
        bArr2[i3 + 3] = (byte) (i7 | ((bArr[i8] & 240) >>> 3));
        int i9 = bArr[i8] << 4;
        int i10 = i2 + 4;
        bArr2[i3 + 4] = (byte) (i9 | ((bArr[i10] & 224) >>> 4));
        int i11 = bArr[i10] << 3;
        int i12 = i2 + 5;
        bArr2[i3 + 5] = (byte) (i11 | ((bArr[i12] & 192) >>> 5));
        int i13 = i2 + 6;
        bArr2[i3 + 6] = (byte) ((bArr[i12] << 2) | ((bArr[i13] & 128) >>> 6));
        int i14 = i3 + 7;
        bArr2[i14] = (byte) (bArr[i13] << 1);
        while (i3 <= i14) {
            byte b = bArr2[i3];
            bArr2[i3] = (byte) (((((b >> 7) ^ ((((((b >> 1) ^ (b >> 2)) ^ (b >> 3)) ^ (b >> 4)) ^ (b >> 5)) ^ (b >> 6))) ^ 1) & 1) | (b & 254));
            i3++;
        }
    }

    public byte[] expandKey(byte[] bArr) {
        if (!this._isTDEA) {
            return bArr;
        }
        byte[] bArr2 = new byte[24];
        padKey(bArr, 0, bArr2, 0);
        padKey(bArr, 7, bArr2, 8);
        padKey(bArr, 14, bArr2, 16);
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088 A[SYNTHETIC] */
    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int generate(byte[] bArr, byte[] bArr2, boolean z) {
        String str;
        int i2;
        byte[] bArrBlock_Cipher_df;
        int length;
        byte[] bArr3;
        int i3;
        int i4;
        int length2;
        boolean z2 = this._isTDEA;
        long j2 = this._reseedCounter;
        if (z2) {
            if (j2 > TDEA_RESEED_MAX) {
                return -1;
            }
            if (Utils.isTooLarge(bArr, 512)) {
                str = "Number of bits per request limited to 4096";
                c.t(str);
                return 0;
            }
            if (z) {
                CTR_DRBG_Reseed_algorithm(bArr2);
                bArr2 = null;
            }
            i2 = this._seedLength;
            if (bArr2 != null) {
                bArrBlock_Cipher_df = Block_Cipher_df(bArr2, i2);
                CTR_DRBG_Update(bArrBlock_Cipher_df, this._Key, this._V);
            } else {
                bArrBlock_Cipher_df = new byte[i2 / 8];
            }
            length = this._V.length;
            bArr3 = new byte[length];
            this._engine.init(true, new KeyParameter(expandKey(this._Key)));
            for (i3 = 0; i3 <= bArr.length / length; i3++) {
                i4 = i3 * length;
                if (bArr.length - i4 > length) {
                    length2 = length;
                } else {
                    length2 = bArr.length - (this._V.length * i3);
                }
                if (length2 != 0) {
                    addOneTo(this._V);
                    this._engine.processBlock(this._V, 0, bArr3, 0);
                    System.arraycopy(bArr3, 0, bArr, i4, length2);
                }
            }
            CTR_DRBG_Update(bArrBlock_Cipher_df, this._Key, this._V);
            this._reseedCounter++;
            return bArr.length * 8;
        }
        if (j2 > AES_RESEED_MAX) {
            return -1;
        }
        if (Utils.isTooLarge(bArr, MessageValidator.MAX_MESSAGE_LEN)) {
            str = "Number of bits per request limited to 262144";
            c.t(str);
            return 0;
        }
        if (z) {
            CTR_DRBG_Reseed_algorithm(bArr2);
            bArr2 = null;
        }
        i2 = this._seedLength;
        if (bArr2 != null) {
            bArrBlock_Cipher_df = Block_Cipher_df(bArr2, i2);
            CTR_DRBG_Update(bArrBlock_Cipher_df, this._Key, this._V);
        } else {
            bArrBlock_Cipher_df = new byte[i2 / 8];
        }
        length = this._V.length;
        bArr3 = new byte[length];
        this._engine.init(true, new KeyParameter(expandKey(this._Key)));
        while (i3 <= bArr.length / length) {
            i4 = i3 * length;
            if (bArr.length - i4 > length) {
                length2 = length;
            } else {
                length2 = bArr.length - (this._V.length * i3);
            }
            if (length2 != 0) {
                addOneTo(this._V);
                this._engine.processBlock(this._V, 0, bArr3, 0);
                System.arraycopy(bArr3, 0, bArr, i4, length2);
            }
        }
        CTR_DRBG_Update(bArrBlock_Cipher_df, this._Key, this._V);
        this._reseedCounter++;
        return bArr.length * 8;
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int getBlockSize() {
        return this._V.length * 8;
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public void reseed(byte[] bArr) {
        CTR_DRBG_Reseed_algorithm(bArr);
    }
}
