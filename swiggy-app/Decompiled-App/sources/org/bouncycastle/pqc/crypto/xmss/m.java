package org.bouncycastle.pqc.crypto.xmss;

import in.swiggy.android.dagger.j4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.ExtendedDigest;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f89957e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f89958a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f89959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f89960d;

    static {
        HashMap map = new HashMap();
        Integer numValueOf = org.bouncycastle.util.d.valueOf(1);
        org.bouncycastle.asn1.k kVar = org.bouncycastle.asn1.nist.b.f89331a;
        map.put(numValueOf, new m(20, 2, kVar));
        j4.p(20, 4, kVar, map, org.bouncycastle.util.d.valueOf(2));
        j4.p(40, 2, kVar, map, org.bouncycastle.util.d.valueOf(3));
        j4.p(40, 4, kVar, map, org.bouncycastle.util.d.valueOf(4));
        j4.p(40, 8, kVar, map, org.bouncycastle.util.d.valueOf(5));
        j4.p(60, 3, kVar, map, org.bouncycastle.util.d.valueOf(6));
        j4.p(60, 6, kVar, map, org.bouncycastle.util.d.valueOf(7));
        j4.p(60, 12, kVar, map, org.bouncycastle.util.d.valueOf(8));
        Integer numValueOf2 = org.bouncycastle.util.d.valueOf(9);
        org.bouncycastle.asn1.k kVar2 = org.bouncycastle.asn1.nist.b.f89332c;
        map.put(numValueOf2, new m(20, 2, kVar2));
        j4.p(20, 4, kVar2, map, org.bouncycastle.util.d.valueOf(10));
        j4.p(40, 2, kVar2, map, org.bouncycastle.util.d.valueOf(11));
        j4.p(40, 4, kVar2, map, org.bouncycastle.util.d.valueOf(12));
        j4.p(40, 8, kVar2, map, org.bouncycastle.util.d.valueOf(13));
        j4.p(60, 3, kVar2, map, org.bouncycastle.util.d.valueOf(14));
        j4.p(60, 6, kVar2, map, org.bouncycastle.util.d.valueOf(15));
        j4.p(60, 12, kVar2, map, org.bouncycastle.util.d.valueOf(16));
        Integer numValueOf3 = org.bouncycastle.util.d.valueOf(17);
        org.bouncycastle.asn1.k kVar3 = org.bouncycastle.asn1.nist.b.f89340k;
        map.put(numValueOf3, new m(20, 2, kVar3));
        j4.p(20, 4, kVar3, map, org.bouncycastle.util.d.valueOf(18));
        j4.p(40, 2, kVar3, map, org.bouncycastle.util.d.valueOf(19));
        j4.p(40, 4, kVar3, map, org.bouncycastle.util.d.valueOf(20));
        j4.p(40, 8, kVar3, map, org.bouncycastle.util.d.valueOf(21));
        j4.p(60, 3, kVar3, map, org.bouncycastle.util.d.valueOf(22));
        j4.p(60, 6, kVar3, map, org.bouncycastle.util.d.valueOf(23));
        j4.p(60, 12, kVar3, map, org.bouncycastle.util.d.valueOf(24));
        Integer numValueOf4 = org.bouncycastle.util.d.valueOf(25);
        org.bouncycastle.asn1.k kVar4 = org.bouncycastle.asn1.nist.b.f89341l;
        map.put(numValueOf4, new m(20, 2, kVar4));
        j4.p(20, 4, kVar4, map, org.bouncycastle.util.d.valueOf(26));
        j4.p(40, 2, kVar4, map, org.bouncycastle.util.d.valueOf(27));
        j4.p(40, 4, kVar4, map, org.bouncycastle.util.d.valueOf(28));
        j4.p(40, 8, kVar4, map, org.bouncycastle.util.d.valueOf(29));
        j4.p(60, 3, kVar4, map, org.bouncycastle.util.d.valueOf(30));
        j4.p(60, 6, kVar4, map, org.bouncycastle.util.d.valueOf(31));
        j4.p(60, 12, kVar4, map, org.bouncycastle.util.d.valueOf(32));
        f89957e = Collections.unmodifiableMap(map);
    }

    public m(int i2, int i3, org.bouncycastle.asn1.k kVar) {
        this.f89959c = i2;
        this.f89960d = i3;
        if (i2 < 2) {
            com.google.gson.internal.c.t("totalHeight must be > 1");
            throw null;
        }
        if (i2 % i3 != 0) {
            com.google.gson.internal.c.t("layers must divide totalHeight without remainder");
            throw null;
        }
        int i4 = i2 / i3;
        if (i4 == 1) {
            com.google.gson.internal.c.t("height / layers must be greater than 1");
            throw null;
        }
        q qVar = new q(i4, kVar);
        this.b = qVar;
        int i5 = qVar.f89983g.f2147d;
        String str = qVar.f89981e;
        if (str != null) {
            this.f89958a = (a) a.f89931c.get(a.a(str, qVar.f89982f, qVar.f89980d, i5, i2, i3));
        } else {
            Map map = a.f89931c;
            com.google.gson.internal.c.s("algorithmName == null");
            throw null;
        }
    }

    public m(int i2, int i3, ExtendedDigest extendedDigest) {
        this(i2, i3, c.b(extendedDigest.getAlgorithmName()));
    }
}
