package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import org.bouncycastle.crypto.DerivationParameters;

/* JADX INFO: loaded from: classes8.dex */
public class HKDFParameters implements DerivationParameters {
    private final byte[] ikm;
    private final byte[] info;
    private final byte[] salt;
    private final boolean skipExpand;

    private HKDFParameters(byte[] bArr, boolean z, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            c.t("IKM (input keying material) should not be null");
            throw null;
        }
        this.ikm = n.g(bArr);
        this.skipExpand = z;
        if (bArr2 == null || bArr2.length == 0) {
            this.salt = null;
        } else {
            this.salt = n.g(bArr2);
        }
        if (bArr3 == null) {
            this.info = new byte[0];
        } else {
            this.info = n.g(bArr3);
        }
    }

    public static HKDFParameters defaultParameters(byte[] bArr) {
        return new HKDFParameters(bArr, false, null, null);
    }

    public static HKDFParameters skipExtractParameters(byte[] bArr, byte[] bArr2) {
        return new HKDFParameters(bArr, true, null, bArr2);
    }

    public byte[] getIKM() {
        return n.g(this.ikm);
    }

    public byte[] getInfo() {
        return n.g(this.info);
    }

    public byte[] getSalt() {
        return n.g(this.salt);
    }

    public boolean skipExtract() {
        return this.skipExpand;
    }

    public HKDFParameters(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this(bArr, false, bArr2, bArr3);
    }
}
