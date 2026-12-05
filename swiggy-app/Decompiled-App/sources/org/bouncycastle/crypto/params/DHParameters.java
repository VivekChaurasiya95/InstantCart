package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import java.math.BigInteger;
import java.security.AccessControlException;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes8.dex */
public class DHParameters implements CipherParameters {
    private static final int DEFAULT_MINIMUM_LENGTH = 160;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BigInteger f89519g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BigInteger f89520j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f89521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f89522m;
    private BigInteger p;
    private BigInteger q;
    private DHValidationParameters validation;

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i2, int i3, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        boolean zC;
        if (i3 != 0) {
            if (i3 > bigInteger.bitLength()) {
                c.t("when l value specified, it must satisfy 2^(l-1) <= p");
                throw null;
            }
            if (i3 < i2) {
                c.t("when l value specified, it may not be less than m value");
                throw null;
            }
        }
        if (i2 > bigInteger.bitLength()) {
            try {
                zC = f.c(f.a("org.bouncycastle.dh.allow_unsafe_p_value"));
            } catch (AccessControlException unused) {
                zC = false;
            }
            if (!zC) {
                c.t("unsafe p value so small specific l required");
                throw null;
            }
        }
        this.f89519g = bigInteger2;
        this.p = bigInteger;
        this.q = bigInteger3;
        this.f89522m = i2;
        this.f89521l = i3;
        this.f89520j = bigInteger4;
        this.validation = dHValidationParameters;
    }

    private static int getDefaultMParam(int i2) {
        return (i2 != 0 && i2 < DEFAULT_MINIMUM_LENGTH) ? i2 : DEFAULT_MINIMUM_LENGTH;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHParameters)) {
            return false;
        }
        DHParameters dHParameters = (DHParameters) obj;
        if (getQ() != null) {
            if (!getQ().equals(dHParameters.getQ())) {
                return false;
            }
        } else if (dHParameters.getQ() != null) {
            return false;
        }
        return dHParameters.getP().equals(this.p) && dHParameters.getG().equals(this.f89519g);
    }

    public BigInteger getG() {
        return this.f89519g;
    }

    public BigInteger getJ() {
        return this.f89520j;
    }

    public int getL() {
        return this.f89521l;
    }

    public int getM() {
        return this.f89522m;
    }

    public BigInteger getP() {
        return this.p;
    }

    public BigInteger getQ() {
        return this.q;
    }

    public DHValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getQ() != null ? getQ().hashCode() : 0) ^ (getP().hashCode() ^ getG().hashCode());
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this(bigInteger, bigInteger2, bigInteger3, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i2) {
        this(bigInteger, bigInteger2, bigInteger3, getDefaultMParam(i2), i2, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i2, int i3) {
        this(bigInteger, bigInteger2, bigInteger3, i2, i3, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        this(bigInteger, bigInteger2, bigInteger3, DEFAULT_MINIMUM_LENGTH, 0, bigInteger4, dHValidationParameters);
    }
}
