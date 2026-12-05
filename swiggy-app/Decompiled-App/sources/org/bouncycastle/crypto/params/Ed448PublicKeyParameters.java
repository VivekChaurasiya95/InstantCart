package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class Ed448PublicKeyParameters extends AsymmetricKeyParameter {
    public static final int KEY_SIZE = 57;
    private final byte[] data;

    public Ed448PublicKeyParameters(InputStream inputStream) throws IOException {
        super(false);
        byte[] bArr = new byte[57];
        this.data = bArr;
        if (57 == h.E(inputStream, bArr, 0, bArr.length)) {
            return;
        }
        c.v("EOF encountered in middle of Ed448 public key");
        throw null;
    }

    public void encode(byte[] bArr, int i2) {
        System.arraycopy(this.data, 0, bArr, i2, 57);
    }

    public byte[] getEncoded() {
        return n.g(this.data);
    }

    public Ed448PublicKeyParameters(byte[] bArr, int i2) {
        super(false);
        byte[] bArr2 = new byte[57];
        this.data = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, 57);
    }
}
