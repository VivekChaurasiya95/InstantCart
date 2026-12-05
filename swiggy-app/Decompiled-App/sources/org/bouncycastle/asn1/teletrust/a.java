package org.bouncycastle.asn1.teletrust;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.x9.i;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f89416a;
    public static final Hashtable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Hashtable f89417c;

    static {
        org.bouncycastle.asn1.sec.b bVar = new org.bouncycastle.asn1.sec.b(11);
        org.bouncycastle.asn1.sec.b bVar2 = new org.bouncycastle.asn1.sec.b(12);
        org.bouncycastle.asn1.sec.b bVar3 = new org.bouncycastle.asn1.sec.b(13);
        org.bouncycastle.asn1.sec.b bVar4 = new org.bouncycastle.asn1.sec.b(14);
        org.bouncycastle.asn1.sec.b bVar5 = new org.bouncycastle.asn1.sec.b(15);
        org.bouncycastle.asn1.sec.b bVar6 = new org.bouncycastle.asn1.sec.b(16);
        org.bouncycastle.asn1.sec.b bVar7 = new org.bouncycastle.asn1.sec.b(17);
        org.bouncycastle.asn1.sec.b bVar8 = new org.bouncycastle.asn1.sec.b(18);
        org.bouncycastle.asn1.sec.b bVar9 = new org.bouncycastle.asn1.sec.b(19);
        org.bouncycastle.asn1.sec.b bVar10 = new org.bouncycastle.asn1.sec.b(6);
        org.bouncycastle.asn1.sec.b bVar11 = new org.bouncycastle.asn1.sec.b(7);
        org.bouncycastle.asn1.sec.b bVar12 = new org.bouncycastle.asn1.sec.b(8);
        org.bouncycastle.asn1.sec.b bVar13 = new org.bouncycastle.asn1.sec.b(9);
        org.bouncycastle.asn1.sec.b bVar14 = new org.bouncycastle.asn1.sec.b(10);
        f89416a = new Hashtable();
        b = new Hashtable();
        f89417c = new Hashtable();
        c("brainpoolP160r1", b.f89420d, bVar);
        c("brainpoolP160t1", b.f89421e, bVar2);
        c("brainpoolP192r1", b.f89422f, bVar3);
        c("brainpoolP192t1", b.f89423g, bVar4);
        c("brainpoolP224r1", b.f89424h, bVar5);
        c("brainpoolP224t1", b.f89425i, bVar6);
        c("brainpoolP256r1", b.f89426j, bVar7);
        c("brainpoolP256t1", b.f89427k, bVar8);
        c("brainpoolP320r1", b.f89428l, bVar9);
        c("brainpoolP320t1", b.f89429m, bVar10);
        c("brainpoolP384r1", b.n, bVar11);
        c("brainpoolP384t1", b.o, bVar12);
        c("brainpoolP512r1", b.p, bVar13);
        c("brainpoolP512t1", b.q, bVar14);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, org.bouncycastle.util.encoders.a.c(str));
    }

    public static j b(g gVar, String str) {
        j jVar = new j(gVar, org.bouncycastle.util.encoders.a.c(str));
        b0.b(jVar.h());
        return jVar;
    }

    public static void c(String str, k kVar, i iVar) {
        f89416a.put(h.c(str), kVar);
        f89417c.put(kVar, str);
        b.put(kVar, iVar);
    }
}
