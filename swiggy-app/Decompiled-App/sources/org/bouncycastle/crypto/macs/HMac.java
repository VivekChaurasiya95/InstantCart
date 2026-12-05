package org.bouncycastle.crypto.macs;

import androidx.core.view.d2;
import java.util.Hashtable;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.d;
import org.bouncycastle.util.e;

/* JADX INFO: loaded from: classes3.dex */
public class HMac implements Mac {
    private static final byte IPAD = 54;
    private static final byte OPAD = 92;
    private static Hashtable blockLengths;
    private int blockLength;
    private Digest digest;
    private int digestSize;
    private byte[] inputPad;
    private e ipadState;
    private e opadState;
    private byte[] outputBuf;

    static {
        Hashtable hashtable = new Hashtable();
        blockLengths = hashtable;
        hashtable.put("GOST3411", d.valueOf(32));
        blockLengths.put("MD2", d.valueOf(16));
        blockLengths.put("MD4", d.valueOf(64));
        blockLengths.put("MD5", d.valueOf(64));
        blockLengths.put("RIPEMD128", d.valueOf(64));
        blockLengths.put("RIPEMD160", d.valueOf(64));
        blockLengths.put("SHA-1", d.valueOf(64));
        blockLengths.put("SHA-224", d.valueOf(64));
        blockLengths.put("SHA-256", d.valueOf(64));
        blockLengths.put("SHA-384", d.valueOf(128));
        blockLengths.put("SHA-512", d.valueOf(128));
        blockLengths.put("Tiger", d.valueOf(64));
        blockLengths.put("Whirlpool", d.valueOf(64));
    }

    private HMac(Digest digest, int i2) {
        this.digest = digest;
        int digestSize = digest.getDigestSize();
        this.digestSize = digestSize;
        this.blockLength = i2;
        this.inputPad = new byte[i2];
        this.outputBuf = new byte[i2 + digestSize];
    }

    private static int getByteLength(Digest digest) {
        if (digest instanceof ExtendedDigest) {
            return ((ExtendedDigest) digest).getByteLength();
        }
        Integer num = (Integer) blockLengths.get(digest.getAlgorithmName());
        if (num != null) {
            return num.intValue();
        }
        d2.q(digest.getAlgorithmName(), "unknown digest passed: ");
        return 0;
    }

    private static void xorPad(byte[] bArr, int i2, byte b) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ b);
        }
    }

    @Override // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i2) {
        this.digest.doFinal(this.outputBuf, this.blockLength);
        e eVar = this.opadState;
        Digest digest = this.digest;
        if (eVar != null) {
            ((e) digest).reset(eVar);
            Digest digest2 = this.digest;
            digest2.update(this.outputBuf, this.blockLength, digest2.getDigestSize());
        } else {
            byte[] bArr2 = this.outputBuf;
            digest.update(bArr2, 0, bArr2.length);
        }
        int iDoFinal = this.digest.doFinal(bArr, i2);
        int i3 = this.blockLength;
        while (true) {
            byte[] bArr3 = this.outputBuf;
            if (i3 >= bArr3.length) {
                break;
            }
            bArr3[i3] = 0;
            i3++;
        }
        e eVar2 = this.ipadState;
        Digest digest3 = this.digest;
        if (eVar2 != null) {
            ((e) digest3).reset(eVar2);
            return iDoFinal;
        }
        byte[] bArr4 = this.inputPad;
        digest3.update(bArr4, 0, bArr4.length);
        return iDoFinal;
    }

    @Override // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
        return this.digest.getAlgorithmName() + "/HMAC";
    }

    @Override // org.bouncycastle.crypto.Mac
    public int getMacSize() {
        return this.digestSize;
    }

    public Digest getUnderlyingDigest() {
        return this.digest;
    }

    @Override // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) {
        byte[] bArr;
        this.digest.reset();
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        int length = key.length;
        if (length > this.blockLength) {
            this.digest.update(key, 0, length);
            this.digest.doFinal(this.inputPad, 0);
            length = this.digestSize;
        } else {
            System.arraycopy(key, 0, this.inputPad, 0, length);
        }
        while (true) {
            bArr = this.inputPad;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = 0;
            length++;
        }
        System.arraycopy(bArr, 0, this.outputBuf, 0, this.blockLength);
        xorPad(this.inputPad, this.blockLength, IPAD);
        xorPad(this.outputBuf, this.blockLength, OPAD);
        Digest digest = this.digest;
        if (digest instanceof e) {
            e eVarCopy = ((e) digest).copy();
            this.opadState = eVarCopy;
            ((Digest) eVarCopy).update(this.outputBuf, 0, this.blockLength);
        }
        Digest digest2 = this.digest;
        byte[] bArr2 = this.inputPad;
        digest2.update(bArr2, 0, bArr2.length);
        Digest digest3 = this.digest;
        if (digest3 instanceof e) {
            this.ipadState = ((e) digest3).copy();
        }
    }

    @Override // org.bouncycastle.crypto.Mac
    public void reset() {
        this.digest.reset();
        Digest digest = this.digest;
        byte[] bArr = this.inputPad;
        digest.update(bArr, 0, bArr.length);
    }

    @Override // org.bouncycastle.crypto.Mac
    public void update(byte b) {
        this.digest.update(b);
    }

    public HMac(Digest digest) {
        this(digest, getByteLength(digest));
    }

    @Override // org.bouncycastle.crypto.Mac
    public void update(byte[] bArr, int i2, int i3) {
        this.digest.update(bArr, i2, i3);
    }
}
