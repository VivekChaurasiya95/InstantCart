package org.bouncycastle.crypto.prng.drbg;

import com.google.gson.internal.c;
import defpackage.e;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Hashtable;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes8.dex */
public class HashSP800DRBG implements SP80090DRBG {
    private static final int MAX_BITS_REQUEST = 262144;
    private static final byte[] ONE = {1};
    private static final long RESEED_MAX = 140737488355328L;
    private static final Hashtable seedlens;
    private byte[] _C;
    private byte[] _V;
    private Digest _digest;
    private EntropySource _entropySource;
    private long _reseedCounter;
    private int _securityStrength;
    private int _seedLength;

    static {
        Hashtable hashtable = new Hashtable();
        seedlens = hashtable;
        hashtable.put("SHA-1", d.valueOf(440));
        hashtable.put("SHA-224", d.valueOf(440));
        hashtable.put("SHA-256", d.valueOf(440));
        hashtable.put("SHA-512/256", d.valueOf(440));
        hashtable.put("SHA-512/224", d.valueOf(440));
        hashtable.put("SHA-384", d.valueOf(888));
        hashtable.put("SHA-512", d.valueOf(888));
    }

    public HashSP800DRBG(Digest digest, int i2, EntropySource entropySource, byte[] bArr, byte[] bArr2) {
        if (i2 > Utils.getMaxSecurityStrength(digest)) {
            c.t("Requested security strength is not supported by the derivation function");
            throw null;
        }
        if (entropySource.entropySize() < i2) {
            c.t("Not enough entropy for security strength required");
            throw null;
        }
        this._digest = digest;
        this._entropySource = entropySource;
        this._securityStrength = i2;
        this._seedLength = ((Integer) seedlens.get(digest.getAlgorithmName())).intValue();
        byte[] bArrHash_df = Utils.hash_df(this._digest, n.l(getEntropy(), bArr2, bArr), this._seedLength);
        this._V = bArrHash_df;
        byte[] bArr3 = new byte[bArrHash_df.length + 1];
        System.arraycopy(bArrHash_df, 0, bArr3, 1, bArrHash_df.length);
        this._C = Utils.hash_df(this._digest, bArr3, this._seedLength);
        this._reseedCounter = 1L;
    }

    private void addTo(byte[] bArr, byte[] bArr2) {
        int i2 = 0;
        for (int i3 = 1; i3 <= bArr2.length; i3++) {
            int i4 = (bArr[bArr.length - i3] & 255) + (bArr2[bArr2.length - i3] & 255) + i2;
            i2 = i4 > 255 ? 1 : 0;
            bArr[bArr.length - i3] = (byte) i4;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i5 = (bArr[bArr.length - length] & 255) + i2;
            i2 = i5 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i5;
        }
    }

    private void doHash(byte[] bArr, byte[] bArr2) {
        this._digest.update(bArr, 0, bArr.length);
        this._digest.doFinal(bArr2, 0);
    }

    private byte[] getEntropy() {
        byte[] entropy = this._entropySource.getEntropy();
        if (entropy.length >= (this._securityStrength + 7) / 8) {
            return entropy;
        }
        e.f("Insufficient entropy provided by entropy source");
        return null;
    }

    private byte[] hash(byte[] bArr) {
        byte[] bArr2 = new byte[this._digest.getDigestSize()];
        doHash(bArr, bArr2);
        return bArr2;
    }

    private byte[] hashgen(byte[] bArr, int i2) {
        int i3 = i2 / 8;
        int digestSize = i3 / this._digest.getDigestSize();
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = new byte[i3];
        int digestSize2 = this._digest.getDigestSize();
        byte[] bArr4 = new byte[digestSize2];
        for (int i4 = 0; i4 <= digestSize; i4++) {
            doHash(bArr2, bArr4);
            int i5 = i4 * digestSize2;
            int i6 = i3 - i5;
            if (i6 > digestSize2) {
                i6 = digestSize2;
            }
            System.arraycopy(bArr4, 0, bArr3, i5, i6);
            addTo(bArr2, ONE);
        }
        return bArr3;
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int generate(byte[] bArr, byte[] bArr2, boolean z) {
        int length = bArr.length * 8;
        if (length > MAX_BITS_REQUEST) {
            c.t("Number of bits per request limited to 262144");
            return 0;
        }
        if (this._reseedCounter > RESEED_MAX) {
            return -1;
        }
        if (z) {
            reseed(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            byte[] bArr3 = this._V;
            byte[] bArr4 = new byte[bArr3.length + 1 + bArr2.length];
            bArr4[0] = 2;
            System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
            System.arraycopy(bArr2, 0, bArr4, this._V.length + 1, bArr2.length);
            addTo(this._V, hash(bArr4));
        }
        byte[] bArrHashgen = hashgen(this._V, length);
        byte[] bArr5 = this._V;
        byte[] bArr6 = new byte[bArr5.length + 1];
        System.arraycopy(bArr5, 0, bArr6, 1, bArr5.length);
        bArr6[0] = 3;
        addTo(this._V, hash(bArr6));
        addTo(this._V, this._C);
        long j2 = this._reseedCounter;
        addTo(this._V, new byte[]{(byte) (j2 >> 24), (byte) (j2 >> 16), (byte) (j2 >> 8), (byte) j2});
        this._reseedCounter++;
        System.arraycopy(bArrHashgen, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int getBlockSize() {
        return this._digest.getDigestSize() * 8;
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public void reseed(byte[] bArr) {
        byte[] bArrL;
        byte[] entropy = getEntropy();
        byte[] bArr2 = ONE;
        byte[] bArr3 = this._V;
        if (bArr2 == null) {
            bArrL = n.l(bArr3, entropy, bArr);
        } else if (bArr3 == null) {
            bArrL = n.l(bArr2, entropy, bArr);
        } else if (entropy == null) {
            bArrL = n.l(bArr2, bArr3, bArr);
        } else if (bArr == null) {
            bArrL = n.l(bArr2, bArr3, entropy);
        } else {
            byte[] bArr4 = new byte[bArr2.length + bArr3.length + entropy.length + bArr.length];
            System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
            int length = bArr2.length;
            System.arraycopy(bArr3, 0, bArr4, length, bArr3.length);
            int length2 = length + bArr3.length;
            System.arraycopy(entropy, 0, bArr4, length2, entropy.length);
            System.arraycopy(bArr, 0, bArr4, length2 + entropy.length, bArr.length);
            bArrL = bArr4;
        }
        byte[] bArrHash_df = Utils.hash_df(this._digest, bArrL, this._seedLength);
        this._V = bArrHash_df;
        byte[] bArr5 = new byte[bArrHash_df.length + 1];
        bArr5[0] = 0;
        System.arraycopy(bArrHash_df, 0, bArr5, 1, bArrHash_df.length);
        this._C = Utils.hash_df(this._digest, bArr5, this._seedLength);
        this._reseedCounter = 1L;
    }
}
