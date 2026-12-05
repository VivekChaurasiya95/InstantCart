package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import in.swiggy.android.mvvm.services.f;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.math.ec.rfc8032.a;

/* JADX INFO: loaded from: classes8.dex */
public final class Ed25519PrivateKeyParameters extends AsymmetricKeyParameter {
    public static final int KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;
    private Ed25519PublicKeyParameters cachedPublicKey;
    private final byte[] data;

    public Ed25519PrivateKeyParameters(InputStream inputStream) throws IOException {
        super(true);
        byte[] bArr = new byte[32];
        this.data = bArr;
        if (32 == h.E(inputStream, bArr, 0, bArr.length)) {
            return;
        }
        c.v("EOF encountered in middle of Ed25519 private key");
        throw null;
    }

    public void encode(byte[] bArr, int i2) {
        System.arraycopy(this.data, 0, bArr, i2, 32);
    }

    public Ed25519PublicKeyParameters generatePublicKey() {
        Ed25519PublicKeyParameters ed25519PublicKeyParameters;
        synchronized (this.data) {
            try {
                if (this.cachedPublicKey == null) {
                    byte[] bArr = new byte[32];
                    byte[] bArr2 = this.data;
                    SHA512Digest sHA512Digest = new SHA512Digest();
                    byte[] bArr3 = new byte[sHA512Digest.getDigestSize()];
                    sHA512Digest.update(bArr2, 0, 32);
                    sHA512Digest.doFinal(bArr3, 0);
                    byte[] bArr4 = new byte[32];
                    a.q(bArr3, bArr4);
                    f fVar = new f();
                    a.s(fVar, bArr4);
                    if (a.g(fVar, bArr) == 0) {
                        throw new IllegalStateException();
                    }
                    this.cachedPublicKey = new Ed25519PublicKeyParameters(bArr, 0);
                }
                ed25519PublicKeyParameters = this.cachedPublicKey;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ed25519PublicKeyParameters;
    }

    public byte[] getEncoded() {
        return n.g(this.data);
    }

    public void sign(int i2, byte[] bArr, byte[] bArr2, int i3, int i4, byte[] bArr3, int i5) {
        byte[] bArr4 = new byte[32];
        generatePublicKey().encode(bArr4, 0);
        if (i2 == 0) {
            if (bArr == null) {
                a.i(this.data, bArr4, null, (byte) 0, bArr2, i3, i4, bArr3, i5);
                return;
            } else {
                c.t("ctx");
                return;
            }
        }
        if (i2 == 1) {
            a.i(this.data, bArr4, bArr, (byte) 0, bArr2, i3, i4, bArr3, i5);
            return;
        }
        if (i2 != 2) {
            c.t("algorithm");
        } else if (64 == i4) {
            a.i(this.data, bArr4, bArr, (byte) 1, bArr2, i3, 64, bArr3, i5);
        } else {
            c.t("msgLen");
        }
    }

    public Ed25519PrivateKeyParameters(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.data = bArr;
        secureRandom.nextBytes(bArr);
    }

    public Ed25519PrivateKeyParameters(byte[] bArr, int i2) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.data = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, 32);
    }

    public void sign(int i2, Ed25519PublicKeyParameters ed25519PublicKeyParameters, byte[] bArr, byte[] bArr2, int i3, int i4, byte[] bArr3, int i5) {
        sign(i2, bArr, bArr2, i3, i4, bArr3, i5);
    }
}
