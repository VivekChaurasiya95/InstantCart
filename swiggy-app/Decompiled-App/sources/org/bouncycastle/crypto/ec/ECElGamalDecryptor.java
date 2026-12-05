package org.bouncycastle.crypto.ec;

import com.google.gson.internal.c;
import defpackage.e;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public class ECElGamalDecryptor implements ECDecryptor {
    private ECPrivateKeyParameters key;

    @Override // org.bouncycastle.crypto.ec.ECDecryptor
    public q decrypt(ECPair eCPair) {
        ECPrivateKeyParameters eCPrivateKeyParameters = this.key;
        if (eCPrivateKeyParameters == null) {
            e.f("ECElGamalDecryptor not initialised");
            return null;
        }
        h curve = eCPrivateKeyParameters.getParameters().getCurve();
        return b0.a(curve, eCPair.getY()).t(b0.a(curve, eCPair.getX()).l(this.key.getD())).n();
    }

    @Override // org.bouncycastle.crypto.ec.ECDecryptor
    public void init(CipherParameters cipherParameters) {
        if (cipherParameters instanceof ECPrivateKeyParameters) {
            this.key = (ECPrivateKeyParameters) cipherParameters;
        } else {
            c.t("ECPrivateKeyParameters are required for decryption.");
        }
    }
}
