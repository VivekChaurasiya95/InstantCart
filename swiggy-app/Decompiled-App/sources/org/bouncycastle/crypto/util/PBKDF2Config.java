package org.bouncycastle.crypto.util;

import com.facebook.appevents.h;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.pkcs.b;
import org.bouncycastle.asn1.x509.a;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes8.dex */
public class PBKDF2Config extends PBKDFConfig {
    private static final Map PRFS_SALT;
    public static final a PRF_SHA1;
    public static final a PRF_SHA256;
    public static final a PRF_SHA3_256;
    public static final a PRF_SHA3_512;
    public static final a PRF_SHA512;
    private final int iterationCount;
    private final a prf;
    private final int saltLength;

    public static class Builder {
        private int iterationCount = 1024;
        private int saltLength = -1;
        private a prf = PBKDF2Config.PRF_SHA1;

        public PBKDF2Config build() {
            return new PBKDF2Config(this);
        }

        public Builder withIterationCount(int i2) {
            this.iterationCount = i2;
            return this;
        }

        public Builder withPRF(a aVar) {
            this.prf = aVar;
            return this;
        }

        public Builder withSaltLength(int i2) {
            this.saltLength = i2;
            return this;
        }
    }

    static {
        k kVar = b.f89364k;
        n0 n0Var = n0.f89329a;
        PRF_SHA1 = new a(kVar, n0Var);
        k kVar2 = b.f89366m;
        PRF_SHA256 = new a(kVar2, n0Var);
        k kVar3 = b.o;
        PRF_SHA512 = new a(kVar3, n0Var);
        k kVar4 = org.bouncycastle.asn1.nist.b.n;
        PRF_SHA3_256 = new a(kVar4, n0Var);
        k kVar5 = org.bouncycastle.asn1.nist.b.p;
        PRF_SHA3_512 = new a(kVar5, n0Var);
        HashMap map = new HashMap();
        PRFS_SALT = map;
        map.put(kVar, d.valueOf(20));
        map.put(kVar2, d.valueOf(32));
        map.put(kVar3, d.valueOf(64));
        map.put(b.f89365l, d.valueOf(28));
        map.put(b.n, d.valueOf(48));
        map.put(org.bouncycastle.asn1.nist.b.f89342m, d.valueOf(28));
        map.put(kVar4, d.valueOf(32));
        map.put(org.bouncycastle.asn1.nist.b.o, d.valueOf(48));
        map.put(kVar5, d.valueOf(64));
        map.put(org.bouncycastle.asn1.cryptopro.a.f89275a, d.valueOf(32));
        map.put(org.bouncycastle.asn1.rosstandart.a.f89387a, d.valueOf(32));
        map.put(org.bouncycastle.asn1.rosstandart.a.b, d.valueOf(64));
        map.put(org.bouncycastle.asn1.gm.b.f89309c, d.valueOf(32));
    }

    private PBKDF2Config(Builder builder) {
        super(b.f89357d);
        this.iterationCount = builder.iterationCount;
        a aVar = builder.prf;
        this.prf = aVar;
        this.saltLength = builder.saltLength < 0 ? getSaltSize(aVar.f89453a) : builder.saltLength;
    }

    public static int getSaltSize(k kVar) {
        Map map = PRFS_SALT;
        if (map.containsKey(kVar)) {
            return ((Integer) map.get(kVar)).intValue();
        }
        h.j(kVar, "no salt size for algorithm: ");
        return 0;
    }

    public int getIterationCount() {
        return this.iterationCount;
    }

    public a getPRF() {
        return this.prf;
    }

    public int getSaltLength() {
        return this.saltLength;
    }
}
