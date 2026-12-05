package org.bouncycastle.crypto.util;

import com.facebook.appevents.h;
import java.security.SecureRandom;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.nist.b;
import org.bouncycastle.asn1.ntt.a;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.generators.DESKeyGenerator;
import org.bouncycastle.crypto.generators.DESedeKeyGenerator;

/* JADX INFO: loaded from: classes8.dex */
public class CipherKeyGeneratorFactory {
    private CipherKeyGeneratorFactory() {
    }

    private static CipherKeyGenerator createCipherKeyGenerator(SecureRandom secureRandom, int i2) {
        CipherKeyGenerator cipherKeyGenerator = new CipherKeyGenerator();
        cipherKeyGenerator.init(new KeyGenerationParameters(secureRandom, i2));
        return cipherKeyGenerator;
    }

    public static CipherKeyGenerator createKeyGenerator(k kVar, SecureRandom secureRandom) throws IllegalArgumentException {
        if (b.q.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 128);
        }
        if (b.s.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 192);
        }
        if (b.u.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 256);
        }
        if (b.r.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 128);
        }
        if (b.t.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 192);
        }
        if (b.v.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 256);
        }
        if (org.bouncycastle.asn1.pkcs.b.f89358e.k(kVar)) {
            DESedeKeyGenerator dESedeKeyGenerator = new DESedeKeyGenerator();
            dESedeKeyGenerator.init(new KeyGenerationParameters(secureRandom, 192));
            return dESedeKeyGenerator;
        }
        if (a.f89343a.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 128);
        }
        if (a.b.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 192);
        }
        if (a.f89344c.k(kVar)) {
            return createCipherKeyGenerator(secureRandom, 256);
        }
        if (!org.bouncycastle.asn1.kisa.a.f89323a.k(kVar) && !AlgorithmIdentifierFactory.CAST5_CBC.k(kVar)) {
            if (org.bouncycastle.asn1.oiw.b.f89349a.k(kVar)) {
                DESKeyGenerator dESKeyGenerator = new DESKeyGenerator();
                dESKeyGenerator.init(new KeyGenerationParameters(secureRandom, 64));
                return dESKeyGenerator;
            }
            if (!org.bouncycastle.asn1.pkcs.b.f89360g.k(kVar) && !org.bouncycastle.asn1.pkcs.b.f89359f.k(kVar)) {
                h.g(kVar, "cannot recognise cipher: ");
                return null;
            }
            return createCipherKeyGenerator(secureRandom, 128);
        }
        return createCipherKeyGenerator(secureRandom, 128);
    }
}
