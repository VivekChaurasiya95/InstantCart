package org.bouncycastle.asn1.sec;

import defpackage.e;
import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.x9.i;
import org.bouncycastle.asn1.x9.j;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.g;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.n;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hashtable f89397a;
    public static final Hashtable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Hashtable f89398c;

    static {
        org.bouncycastle.asn1.anssi.a aVar = new org.bouncycastle.asn1.anssi.a(13);
        org.bouncycastle.asn1.anssi.a aVar2 = new org.bouncycastle.asn1.anssi.a(24);
        org.bouncycastle.asn1.anssi.a aVar3 = new org.bouncycastle.asn1.anssi.a(29);
        b bVar = new b(0);
        b bVar2 = new b(1);
        b bVar3 = new b(2);
        b bVar4 = new b(3);
        b bVar5 = new b(4);
        b bVar6 = new b(5);
        org.bouncycastle.asn1.anssi.a aVar4 = new org.bouncycastle.asn1.anssi.a(3);
        org.bouncycastle.asn1.anssi.a aVar5 = new org.bouncycastle.asn1.anssi.a(4);
        org.bouncycastle.asn1.anssi.a aVar6 = new org.bouncycastle.asn1.anssi.a(5);
        org.bouncycastle.asn1.anssi.a aVar7 = new org.bouncycastle.asn1.anssi.a(6);
        org.bouncycastle.asn1.anssi.a aVar8 = new org.bouncycastle.asn1.anssi.a(7);
        org.bouncycastle.asn1.anssi.a aVar9 = new org.bouncycastle.asn1.anssi.a(8);
        org.bouncycastle.asn1.anssi.a aVar10 = new org.bouncycastle.asn1.anssi.a(9);
        org.bouncycastle.asn1.anssi.a aVar11 = new org.bouncycastle.asn1.anssi.a(10);
        org.bouncycastle.asn1.anssi.a aVar12 = new org.bouncycastle.asn1.anssi.a(11);
        org.bouncycastle.asn1.anssi.a aVar13 = new org.bouncycastle.asn1.anssi.a(12);
        org.bouncycastle.asn1.anssi.a aVar14 = new org.bouncycastle.asn1.anssi.a(14);
        org.bouncycastle.asn1.anssi.a aVar15 = new org.bouncycastle.asn1.anssi.a(15);
        org.bouncycastle.asn1.anssi.a aVar16 = new org.bouncycastle.asn1.anssi.a(16);
        org.bouncycastle.asn1.anssi.a aVar17 = new org.bouncycastle.asn1.anssi.a(17);
        org.bouncycastle.asn1.anssi.a aVar18 = new org.bouncycastle.asn1.anssi.a(18);
        org.bouncycastle.asn1.anssi.a aVar19 = new org.bouncycastle.asn1.anssi.a(19);
        org.bouncycastle.asn1.anssi.a aVar20 = new org.bouncycastle.asn1.anssi.a(20);
        org.bouncycastle.asn1.anssi.a aVar21 = new org.bouncycastle.asn1.anssi.a(21);
        org.bouncycastle.asn1.anssi.a aVar22 = new org.bouncycastle.asn1.anssi.a(22);
        org.bouncycastle.asn1.anssi.a aVar23 = new org.bouncycastle.asn1.anssi.a(23);
        org.bouncycastle.asn1.anssi.a aVar24 = new org.bouncycastle.asn1.anssi.a(25);
        org.bouncycastle.asn1.anssi.a aVar25 = new org.bouncycastle.asn1.anssi.a(26);
        org.bouncycastle.asn1.anssi.a aVar26 = new org.bouncycastle.asn1.anssi.a(27);
        org.bouncycastle.asn1.anssi.a aVar27 = new org.bouncycastle.asn1.anssi.a(28);
        f89397a = new Hashtable();
        b = new Hashtable();
        f89398c = new Hashtable();
        d("secp112r1", d.f89403f, aVar);
        d("secp112r2", d.f89404g, aVar2);
        d("secp128r1", d.t, aVar3);
        d("secp128r2", d.u, bVar);
        d("secp160k1", d.f89406i, bVar2);
        d("secp160r1", d.f89405h, bVar3);
        d("secp160r2", d.v, bVar4);
        d("secp192k1", d.w, bVar5);
        d("secp192r1", d.F, bVar6);
        d("secp224k1", d.x, aVar4);
        d("secp224r1", d.y, aVar5);
        d("secp256k1", d.f89407j, aVar6);
        d("secp256r1", d.G, aVar7);
        d("secp384r1", d.z, aVar8);
        d("secp521r1", d.A, aVar9);
        d("sect113r1", d.f89401d, aVar10);
        d("sect113r2", d.f89402e, aVar11);
        d("sect131r1", d.n, aVar12);
        d("sect131r2", d.o, aVar13);
        d("sect163k1", d.f89399a, aVar14);
        d("sect163r1", d.b, aVar15);
        d("sect163r2", d.f89408k, aVar16);
        d("sect193r1", d.p, aVar17);
        d("sect193r2", d.q, aVar18);
        d("sect233k1", d.r, aVar19);
        d("sect233r1", d.s, aVar20);
        d("sect239k1", d.f89400c, aVar21);
        d("sect283k1", d.f89409l, aVar22);
        d("sect283r1", d.f89410m, aVar23);
        d("sect409k1", d.B, aVar24);
        d("sect409r1", d.C, aVar25);
        d("sect571k1", d.D, aVar26);
        d("sect571r1", d.E, aVar27);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, org.bouncycastle.util.encoders.a.c(str));
    }

    public static j b(h hVar, String str) {
        j jVar = new j(hVar, org.bouncycastle.util.encoders.a.c(str));
        b0.b(jVar.h());
        return jVar;
    }

    public static h c(g gVar, org.bouncycastle.math.ec.endo.c cVar) {
        int i2;
        n nVar;
        String str;
        synchronized (gVar) {
            i2 = gVar.f89738f;
            nVar = gVar.f89740h;
        }
        org.bouncycastle.math.ec.endo.b bVar = new org.bouncycastle.math.ec.endo.b(gVar, cVar);
        if (gVar.r(i2)) {
            h hVarA = gVar.a();
            if (hVarA != gVar) {
                synchronized (hVarA) {
                    hVarA.f89738f = i2;
                    hVarA.f89739g = bVar;
                    hVarA.f89740h = nVar;
                }
                return hVarA;
            }
            str = "implementation returned current curve";
        } else {
            str = "unsupported coordinate system";
        }
        e.f(str);
        return null;
    }

    public static void d(String str, k kVar, i iVar) {
        f89397a.put(str, kVar);
        f89398c.put(kVar, str);
        b.put(kVar, iVar);
    }

    public static org.bouncycastle.asn1.x9.h e(k kVar) {
        i iVar = (i) b.get(kVar);
        if (iVar == null) {
            return null;
        }
        return iVar.getParameters();
    }
}
