package org.bouncycastle.crypto.signers;

import com.google.gson.internal.c;
import defpackage.e;
import in.swiggy.android.widget.multisizemxn.item.n;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.math.ec.rfc8032.a;

/* JADX INFO: loaded from: classes8.dex */
public class Ed25519phSigner implements Signer {
    private final byte[] context;
    private boolean forSigning;
    private final Digest prehash = new SHA512Digest();
    private Ed25519PrivateKeyParameters privateKey;
    private Ed25519PublicKeyParameters publicKey;

    public Ed25519phSigner(byte[] bArr) {
        this.context = n.g(bArr);
    }

    @Override // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() {
        String str;
        if (!this.forSigning || this.privateKey == null) {
            str = "Ed25519phSigner not initialised for signature generation.";
        } else {
            byte[] bArr = new byte[64];
            if (64 == this.prehash.doFinal(bArr, 0)) {
                byte[] bArr2 = new byte[64];
                this.privateKey.sign(2, this.context, bArr, 0, 64, bArr2, 0);
                return bArr2;
            }
            str = "Prehash digest failed";
        }
        e.f(str);
        return null;
    }

    @Override // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters) {
        this.forSigning = z;
        if (z) {
            this.privateKey = (Ed25519PrivateKeyParameters) cipherParameters;
            this.publicKey = null;
        } else {
            this.privateKey = null;
            this.publicKey = (Ed25519PublicKeyParameters) cipherParameters;
        }
        reset();
    }

    @Override // org.bouncycastle.crypto.Signer
    public void reset() {
        this.prehash.reset();
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte b) {
        this.prehash.update(b);
    }

    @Override // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] bArr) {
        Ed25519PublicKeyParameters ed25519PublicKeyParameters;
        if (this.forSigning || (ed25519PublicKeyParameters = this.publicKey) == null) {
            e.f("Ed25519phSigner not initialised for verification");
            return false;
        }
        if (64 != bArr.length) {
            this.prehash.reset();
            return false;
        }
        byte[] encoded = ed25519PublicKeyParameters.getEncoded();
        byte[] bArr2 = this.context;
        byte[] bArr3 = new byte[64];
        if (64 == this.prehash.doFinal(bArr3, 0)) {
            return a.j(bArr, encoded, bArr2, (byte) 1, bArr3, 64);
        }
        c.t("ph");
        return false;
    }

    @Override // org.bouncycastle.crypto.Signer
    public void update(byte[] bArr, int i2, int i3) {
        this.prehash.update(bArr, i2, i3);
    }
}
