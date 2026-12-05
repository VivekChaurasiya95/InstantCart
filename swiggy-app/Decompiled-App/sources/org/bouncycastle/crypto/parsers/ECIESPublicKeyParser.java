package org.bouncycastle.crypto.parsers;

import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.io.IOException;
import java.io.InputStream;
import kotlinx.io.a;
import org.bouncycastle.crypto.KeyParser;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;

/* JADX INFO: loaded from: classes8.dex */
public class ECIESPublicKeyParser implements KeyParser {
    private ECDomainParameters ecParams;

    public ECIESPublicKeyParser(ECDomainParameters eCDomainParameters) {
        this.ecParams = eCDomainParameters;
    }

    @Override // org.bouncycastle.crypto.KeyParser
    public AsymmetricKeyParameter readKey(InputStream inputStream) throws IOException {
        int iK;
        int i2 = inputStream.read();
        if (i2 == 0) {
            a.B("Sender's public key invalid.");
            return null;
        }
        if (i2 == 2 || i2 == 3) {
            iK = (this.ecParams.getCurve().k() + 7) / 8;
        } else {
            if (i2 != 4 && i2 != 6 && i2 != 7) {
                a.r(Integer.toString(i2, 16), "Sender's public key has invalid point encoding 0x");
                return null;
            }
            iK = ((this.ecParams.getCurve().k() + 7) / 8) * 2;
        }
        byte[] bArr = new byte[iK + 1];
        bArr[0] = (byte) i2;
        h.E(inputStream, bArr, 1, bArr.length - 1);
        return new ECPublicKeyParameters(this.ecParams.getCurve().g(bArr), this.ecParams);
    }
}
