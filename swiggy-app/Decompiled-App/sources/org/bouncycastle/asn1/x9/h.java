package org.bouncycastle.asn1.x9;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends org.bouncycastle.asn1.i implements l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f89471g = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f89472a;
    public org.bouncycastle.math.ec.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f89473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BigInteger f89474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BigInteger f89475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f89476f;

    public h(org.bouncycastle.math.ec.h hVar, j jVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        k kVar;
        this.b = hVar;
        this.f89473c = jVar;
        this.f89474d = bigInteger;
        this.f89475e = bigInteger2;
        this.f89476f = n.g(bArr);
        boolean z = hVar.f89734a.a() == 1;
        org.bouncycastle.math.field.a aVar = hVar.f89734a;
        if (z) {
            BigInteger bigIntegerB = aVar.b();
            kVar = new k();
            kVar.f89479a = l.k1;
            kVar.b = new org.bouncycastle.asn1.h(bigIntegerB);
        } else {
            if (aVar.a() <= 1 || !aVar.b().equals(org.bouncycastle.math.ec.a.f89547c) || !(aVar instanceof org.bouncycastle.math.field.d)) {
                com.google.gson.internal.c.t("'curve' is of an unsupported type");
                throw null;
            }
            int[] iArr = ((org.bouncycastle.math.field.d) aVar).b.f89788a;
            int[] iArr2 = iArr == null ? null : (int[]) iArr.clone();
            if (iArr2.length == 3) {
                kVar = new k(iArr2[2], iArr2[1], 0, 0);
            } else {
                if (iArr2.length != 5) {
                    com.google.gson.internal.c.t("Only trinomial and pentomial curves are supported");
                    throw null;
                }
                kVar = new k(iArr2[4], iArr2[1], iArr2[2], iArr2[3]);
            }
        }
        this.f89472a = kVar;
    }

    public static h h(org.bouncycastle.asn1.n nVar) {
        k kVar;
        int iV;
        int iV2;
        int iV3;
        org.bouncycastle.math.ec.h fVar;
        if (nVar != null) {
            p pVarP = p.p(nVar);
            h hVar = new h();
            if ((pVarP.q(0) instanceof org.bouncycastle.asn1.h) && ((org.bouncycastle.asn1.h) pVarP.q(0)).s(f89471g)) {
                BigInteger bigIntegerR = ((org.bouncycastle.asn1.h) pVarP.q(4)).r();
                hVar.f89474d = bigIntegerR;
                if (pVarP.size() == 6) {
                    hVar.f89475e = ((org.bouncycastle.asn1.h) pVarP.q(5)).r();
                }
                org.bouncycastle.asn1.c cVarQ = pVarP.q(1);
                if (cVarQ instanceof k) {
                    kVar = (k) cVarQ;
                } else if (cVarQ != null) {
                    p pVarP2 = p.p(cVarQ);
                    k kVar2 = new k();
                    kVar2.f89479a = org.bouncycastle.asn1.k.r(pVarP2.q(0));
                    kVar2.b = pVarP2.q(1).c();
                    kVar = kVar2;
                } else {
                    kVar = null;
                }
                BigInteger bigInteger = hVar.f89475e;
                p pVarP3 = p.p(pVarP.q(2));
                org.bouncycastle.asn1.k kVar3 = kVar.f89479a;
                org.bouncycastle.asn1.n nVar2 = kVar.b;
                if (kVar3.k(l.k1)) {
                    fVar = new org.bouncycastle.math.ec.g(((org.bouncycastle.asn1.h) nVar2).r(), new BigInteger(1, org.bouncycastle.asn1.l.p(pVarP3.q(0)).f89324a), new BigInteger(1, org.bouncycastle.asn1.l.p(pVarP3.q(1)).f89324a), bigIntegerR, bigInteger);
                } else {
                    if (!kVar3.k(l.l1)) {
                        com.google.gson.internal.c.t("This type of ECCurve is not implemented");
                        return null;
                    }
                    p pVarP4 = p.p(nVar2);
                    int iV4 = ((org.bouncycastle.asn1.h) pVarP4.q(0)).v();
                    org.bouncycastle.asn1.k kVar4 = (org.bouncycastle.asn1.k) pVarP4.q(1);
                    if (kVar4.k(l.m1)) {
                        iV2 = 0;
                        iV = org.bouncycastle.asn1.h.p(pVarP4.q(2)).v();
                        iV3 = 0;
                    } else {
                        if (!kVar4.k(l.n1)) {
                            com.google.gson.internal.c.t("This type of EC basis is not implemented");
                            return null;
                        }
                        p pVarP5 = p.p(pVarP4.q(2));
                        iV = org.bouncycastle.asn1.h.p(pVarP5.q(0)).v();
                        iV2 = org.bouncycastle.asn1.h.p(pVarP5.q(1)).v();
                        iV3 = org.bouncycastle.asn1.h.p(pVarP5.q(2)).v();
                    }
                    fVar = new org.bouncycastle.math.ec.f(iV4, iV, iV2, iV3, new BigInteger(1, org.bouncycastle.asn1.l.p(pVarP3.q(0)).f89324a), new BigInteger(1, org.bouncycastle.asn1.l.p(pVarP3.q(1)).f89324a), bigIntegerR, bigInteger);
                }
                byte[] bArrP = pVarP3.size() == 3 ? ((h0) pVarP3.q(2)).p() : null;
                hVar.b = fVar;
                org.bouncycastle.asn1.c cVarQ2 = pVarP.q(3);
                if (cVarQ2 instanceof j) {
                    hVar.f89473c = (j) cVarQ2;
                } else {
                    hVar.f89473c = new j(fVar, ((org.bouncycastle.asn1.l) cVarQ2).f89324a);
                }
                hVar.f89476f = n.g(bArrP);
                return hVar;
            }
            com.google.gson.internal.c.t("bad version in X9ECParameters");
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.k kVar;
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(6);
        dVar.a(new org.bouncycastle.asn1.h(f89471g));
        dVar.a(this.f89472a);
        org.bouncycastle.math.ec.h hVar = this.b;
        byte[] bArr = this.f89476f;
        g gVar = new g();
        gVar.f89470c = null;
        gVar.f89469a = hVar;
        gVar.b = n.g(bArr);
        if (hVar.f89734a.a() == 1) {
            kVar = l.k1;
        } else {
            org.bouncycastle.math.field.a aVar = hVar.f89734a;
            if (aVar.a() <= 1 || !aVar.b().equals(org.bouncycastle.math.ec.a.f89547c) || !(aVar instanceof org.bouncycastle.math.field.d)) {
                com.google.gson.internal.c.t("This type of ECCurve is not implemented");
                return null;
            }
            kVar = l.l1;
        }
        gVar.f89470c = kVar;
        dVar.a(gVar);
        dVar.a(this.f89473c);
        dVar.a(new org.bouncycastle.asn1.h(this.f89474d));
        BigInteger bigInteger = this.f89475e;
        if (bigInteger != null) {
            dVar.a(new org.bouncycastle.asn1.h(bigInteger));
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
