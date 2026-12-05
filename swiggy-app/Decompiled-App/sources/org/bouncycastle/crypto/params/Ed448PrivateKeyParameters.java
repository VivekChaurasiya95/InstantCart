package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.math.ec.rfc8032.b;

/* JADX INFO: loaded from: classes8.dex */
public final class Ed448PrivateKeyParameters extends AsymmetricKeyParameter {
    public static final int KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private Ed448PublicKeyParameters cachedPublicKey;
    private final byte[] data;

    public Ed448PrivateKeyParameters(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[57];
        this.data = bArr;
        if (57 == h.E(inputStream, bArr, 0, bArr.length)) {
            return;
        }
        c.v("EOF encountered in middle of Ed448 private key");
        throw null;
    }

    public void encode(byte[] bArr, int i2) {
        System.arraycopy(this.data, 0, bArr, i2, 57);
    }

    public Ed448PublicKeyParameters generatePublicKey() {
        Ed448PublicKeyParameters ed448PublicKeyParameters;
        synchronized (this.data) {
            try {
                if (this.cachedPublicKey == null) {
                    byte[] bArr = new byte[57];
                    byte[] bArr2 = this.data;
                    SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
                    byte[] bArr3 = new byte[SIGNATURE_SIZE];
                    sHAKEDigest.update(bArr2, 0, 57);
                    sHAKEDigest.doFinal(bArr3, 0, SIGNATURE_SIZE);
                    byte[] bArr4 = new byte[57];
                    b.q(bArr3, bArr4);
                    in.swiggy.android.track.views.c cVar = new in.swiggy.android.track.views.c(5);
                    b.s(cVar, bArr4);
                    if (b.g(cVar, bArr) == 0) {
                        throw new IllegalStateException();
                    }
                    this.cachedPublicKey = new Ed448PublicKeyParameters(bArr, 0);
                }
                ed448PublicKeyParameters = this.cachedPublicKey;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ed448PublicKeyParameters;
    }

    public byte[] getEncoded() {
        return n.g(this.data);
    }

    public void sign(int i2, byte[] bArr, byte[] bArr2, int i3, int i4, byte[] bArr3, int i5) {
        byte[] bArr4 = new byte[57];
        generatePublicKey().encode(bArr4, 0);
        if (i2 == 0) {
            b.i(this.data, bArr4, bArr, (byte) 0, bArr2, i3, i4, bArr3, i5);
            return;
        }
        if (i2 != 1) {
            c.t("algorithm");
        } else if (64 == i4) {
            b.i(this.data, bArr4, bArr, (byte) 1, bArr2, i3, 64, bArr3, i5);
        } else {
            c.t("msgLen");
        }
    }

    public Ed448PrivateKeyParameters(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[57];
        this.data = bArr;
        secureRandom.nextBytes(bArr);
    }

    public Ed448PrivateKeyParameters(byte[] bArr, int i2) {
        super(true);
        byte[] bArr2 = new byte[57];
        this.data = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, 57);
    }

    public void sign(int i2, Ed448PublicKeyParameters ed448PublicKeyParameters, byte[] bArr, byte[] bArr2, int i3, int i4, byte[] bArr3, int i5) {
        sign(i2, bArr, bArr2, i3, i4, bArr3, i5);
    }
}
