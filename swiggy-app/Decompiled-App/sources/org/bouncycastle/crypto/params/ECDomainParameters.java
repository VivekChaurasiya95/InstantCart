package org.bouncycastle.crypto.params;

import com.google.gson.internal.c;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import org.bouncycastle.math.ec.a;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.q;
import org.bouncycastle.util.b;

/* JADX INFO: loaded from: classes8.dex */
public class ECDomainParameters implements a {
    private final q G;
    private final h curve;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final BigInteger f89525h;
    private BigInteger hInv;
    private final BigInteger n;
    private final byte[] seed;

    public ECDomainParameters(h hVar, q qVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.hInv = null;
        if (hVar == null) {
            c.s("curve");
            throw null;
        }
        if (bigInteger == null) {
            c.s("n");
            throw null;
        }
        this.curve = hVar;
        this.G = validatePublicPoint(hVar, qVar);
        this.n = bigInteger;
        this.f89525h = bigInteger2;
        this.seed = n.g(bArr);
    }

    public static q validatePublicPoint(h hVar, q qVar) {
        if (qVar == null) {
            c.s("Point cannot be null");
            return null;
        }
        if (!hVar.i(qVar.f89751a)) {
            c.t("Point must be on the same curve");
            return null;
        }
        q qVarN = hVar.m(qVar).n();
        if (qVarN.j()) {
            c.t("Point at infinity");
            return null;
        }
        if (qVarN.i(false, true)) {
            return qVarN;
        }
        c.t("Point not on curve");
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECDomainParameters)) {
            return false;
        }
        ECDomainParameters eCDomainParameters = (ECDomainParameters) obj;
        return this.curve.i(eCDomainParameters.curve) && this.G.c(eCDomainParameters.G) && this.n.equals(eCDomainParameters.n);
    }

    public h getCurve() {
        return this.curve;
    }

    public q getG() {
        return this.G;
    }

    public BigInteger getH() {
        return this.f89525h;
    }

    public synchronized BigInteger getHInv() {
        try {
            if (this.hInv == null) {
                this.hInv = b.k(this.n, this.f89525h);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.hInv;
    }

    public BigInteger getN() {
        return this.n;
    }

    public byte[] getSeed() {
        return n.g(this.seed);
    }

    public int hashCode() {
        return this.n.hashCode() ^ ((((this.curve.hashCode() ^ 1028) * 257) ^ this.G.hashCode()) * 257);
    }

    public BigInteger validatePrivateScalar(BigInteger bigInteger) {
        if (bigInteger == null) {
            c.s("Scalar cannot be null");
            return null;
        }
        if (bigInteger.compareTo(a.b) >= 0 && bigInteger.compareTo(getN()) < 0) {
            return bigInteger;
        }
        c.t("Scalar is not in the interval [1, n - 1]");
        return null;
    }

    public ECDomainParameters(h hVar, q qVar, BigInteger bigInteger) {
        this(hVar, qVar, bigInteger, a.b, null);
    }

    public ECDomainParameters(h hVar, q qVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(hVar, qVar, bigInteger, bigInteger2, null);
    }

    public ECDomainParameters(org.bouncycastle.asn1.x9.h hVar) {
        this(hVar.b, hVar.f89473c.h(), hVar.f89474d, hVar.f89475e, n.g(hVar.f89476f));
    }

    public q validatePublicPoint(q qVar) {
        return validatePublicPoint(getCurve(), qVar);
    }
}
