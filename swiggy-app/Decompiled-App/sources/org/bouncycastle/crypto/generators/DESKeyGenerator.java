package org.bouncycastle.crypto.generators;

import com.google.gson.internal.c;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.DESParameters;

/* JADX INFO: loaded from: classes8.dex */
public class DESKeyGenerator extends CipherKeyGenerator {
    @Override // org.bouncycastle.crypto.CipherKeyGenerator
    public byte[] generateKey() {
        byte[] bArr = new byte[8];
        do {
            this.random.nextBytes(bArr);
            DESParameters.setOddParity(bArr);
        } while (DESParameters.isWeakKey(bArr, 0));
        return bArr;
    }

    @Override // org.bouncycastle.crypto.CipherKeyGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        super.init(keyGenerationParameters);
        int i2 = this.strength;
        if (i2 == 0 || i2 == 7) {
            this.strength = 8;
        } else {
            if (i2 == 8) {
                return;
            }
            c.t("DES key must be 64 bits long.");
        }
    }
}
