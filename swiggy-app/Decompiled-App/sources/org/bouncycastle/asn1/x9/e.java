package org.bouncycastle.asn1.x9;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.math.ec.b0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f89466a;
    public static final Hashtable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Hashtable f89467c;

    static {
        d dVar = new d(0);
        d dVar2 = new d(5);
        d dVar3 = new d(6);
        d dVar4 = new d(7);
        d dVar5 = new d(8);
        d dVar6 = new d(9);
        d dVar7 = new d(10);
        d dVar8 = new d(11);
        d dVar9 = new d(12);
        org.bouncycastle.asn1.sec.b bVar = new org.bouncycastle.asn1.sec.b(20);
        org.bouncycastle.asn1.sec.b bVar2 = new org.bouncycastle.asn1.sec.b(21);
        org.bouncycastle.asn1.sec.b bVar3 = new org.bouncycastle.asn1.sec.b(22);
        org.bouncycastle.asn1.sec.b bVar4 = new org.bouncycastle.asn1.sec.b(23);
        org.bouncycastle.asn1.sec.b bVar5 = new org.bouncycastle.asn1.sec.b(24);
        org.bouncycastle.asn1.sec.b bVar6 = new org.bouncycastle.asn1.sec.b(25);
        org.bouncycastle.asn1.sec.b bVar7 = new org.bouncycastle.asn1.sec.b(26);
        org.bouncycastle.asn1.sec.b bVar8 = new org.bouncycastle.asn1.sec.b(27);
        org.bouncycastle.asn1.sec.b bVar9 = new org.bouncycastle.asn1.sec.b(28);
        org.bouncycastle.asn1.sec.b bVar10 = new org.bouncycastle.asn1.sec.b(29);
        d dVar10 = new d(1);
        d dVar11 = new d(2);
        d dVar12 = new d(3);
        d dVar13 = new d(4);
        f89466a = new Hashtable();
        b = new Hashtable();
        f89467c = new Hashtable();
        c("prime192v1", l.K1, dVar);
        c("prime192v2", l.L1, dVar2);
        c("prime192v3", l.M1, dVar3);
        c("prime239v1", l.N1, dVar4);
        c("prime239v2", l.O1, dVar5);
        c("prime239v3", l.P1, dVar6);
        c("prime256v1", l.Q1, dVar7);
        c("c2pnb163v1", l.q1, dVar8);
        c("c2pnb163v2", l.r1, dVar9);
        c("c2pnb163v3", l.s1, bVar);
        c("c2pnb176w1", l.t1, bVar2);
        c("c2tnb191v1", l.u1, bVar3);
        c("c2tnb191v2", l.v1, bVar4);
        c("c2tnb191v3", l.w1, bVar5);
        c("c2pnb208w1", l.z1, bVar6);
        c("c2tnb239v1", l.B1, bVar7);
        c("c2tnb239v2", l.D1, bVar8);
        c("c2tnb239v3", l.E1, bVar9);
        c("c2pnb272w1", l.F1, bVar10);
        c("c2pnb304w1", l.G1, dVar10);
        c("c2tnb359v1", l.H1, dVar11);
        c("c2pnb368w1", l.I1, dVar12);
        c("c2tnb431r1", l.J1, dVar13);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, org.bouncycastle.util.encoders.a.c(str));
    }

    public static j b(org.bouncycastle.math.ec.h hVar, String str) {
        j jVar = new j(hVar, org.bouncycastle.util.encoders.a.c(str));
        b0.b(jVar.h());
        return jVar;
    }

    public static void c(String str, org.bouncycastle.asn1.k kVar, i iVar) {
        f89466a.put(str, kVar);
        f89467c.put(kVar, str);
        b.put(kVar, iVar);
    }
}
