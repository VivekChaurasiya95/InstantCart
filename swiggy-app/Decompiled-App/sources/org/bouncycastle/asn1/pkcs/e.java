package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f89372a;
    public BigInteger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f89373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f89374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f89375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BigInteger f89376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BigInteger f89377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BigInteger f89378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BigInteger f89379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f89380j;

    public static e h(n nVar) {
        if (nVar != null) {
            p pVarP = p.p(nVar);
            e eVar = new e();
            eVar.f89380j = null;
            Enumeration enumerationR = pVarP.r();
            h hVar = (h) enumerationR.nextElement();
            int iV = hVar.v();
            if (iV >= 0 && iV <= 1) {
                eVar.f89372a = hVar.r();
                eVar.b = ((h) enumerationR.nextElement()).r();
                eVar.f89373c = ((h) enumerationR.nextElement()).r();
                eVar.f89374d = ((h) enumerationR.nextElement()).r();
                eVar.f89375e = ((h) enumerationR.nextElement()).r();
                eVar.f89376f = ((h) enumerationR.nextElement()).r();
                eVar.f89377g = ((h) enumerationR.nextElement()).r();
                eVar.f89378h = ((h) enumerationR.nextElement()).r();
                eVar.f89379i = ((h) enumerationR.nextElement()).r();
                if (enumerationR.hasMoreElements()) {
                    eVar.f89380j = (p) enumerationR.nextElement();
                }
                return eVar;
            }
            com.google.gson.internal.c.t("wrong version for RSA private key");
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(10);
        dVar.a(new h(this.f89372a));
        dVar.a(new h(this.b));
        dVar.a(new h(this.f89373c));
        dVar.a(new h(this.f89374d));
        dVar.a(new h(this.f89375e));
        dVar.a(new h(this.f89376f));
        dVar.a(new h(this.f89377g));
        dVar.a(new h(this.f89378h));
        dVar.a(new h(this.f89379i));
        p pVar = this.f89380j;
        if (pVar != null) {
            dVar.a(pVar);
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
