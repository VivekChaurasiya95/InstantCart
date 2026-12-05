package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f89516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigInteger f89517d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BigInteger f89518h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, cramerShoupParameters);
        this.f89516c = bigInteger;
        this.f89517d = bigInteger2;
        this.f89518h = bigInteger3;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPublicKeyParameters)) {
            return false;
        }
        CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters = (CramerShoupPublicKeyParameters) obj;
        return cramerShoupPublicKeyParameters.getC().equals(this.f89516c) && cramerShoupPublicKeyParameters.getD().equals(this.f89517d) && cramerShoupPublicKeyParameters.getH().equals(this.f89518h) && super.equals(obj);
    }

    public BigInteger getC() {
        return this.f89516c;
    }

    public BigInteger getD() {
        return this.f89517d;
    }

    public BigInteger getH() {
        return this.f89518h;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return super.hashCode() ^ ((this.f89516c.hashCode() ^ this.f89517d.hashCode()) ^ this.f89518h.hashCode());
    }
}
