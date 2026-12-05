package org.bouncycastle.crypto.prng.drbg;

import com.google.gson.internal.c;
import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public class DualECPoints {
    private final int cofactor;
    private final q p;
    private final q q;
    private final int securityStrength;

    public DualECPoints(int i2, q qVar, q qVar2, int i3) {
        if (!qVar.f89751a.i(qVar2.f89751a)) {
            c.t("points need to be on the same curve");
            throw null;
        }
        this.securityStrength = i2;
        this.p = qVar;
        this.q = qVar2;
        this.cofactor = i3;
    }

    private static int log2(int i2) {
        int i3 = 0;
        while (true) {
            i2 >>= 1;
            if (i2 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public int getCofactor() {
        return this.cofactor;
    }

    public int getMaxOutlen() {
        return ((this.p.f89751a.k() - (log2(this.cofactor) + 13)) / 8) * 8;
    }

    public q getP() {
        return this.p;
    }

    public q getQ() {
        return this.q;
    }

    public int getSecurityStrength() {
        return this.securityStrength;
    }

    public int getSeedLen() {
        return this.p.f89751a.k();
    }
}
