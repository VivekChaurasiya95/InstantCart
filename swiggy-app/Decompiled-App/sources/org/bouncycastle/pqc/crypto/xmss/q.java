package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.crypto.ExtendedDigest;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Map f89977h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f89978a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f89979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f89980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f89981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f89982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.i f89983g;

    static {
        HashMap map = new HashMap();
        Integer numValueOf = org.bouncycastle.util.d.valueOf(1);
        org.bouncycastle.asn1.k kVar = org.bouncycastle.asn1.nist.b.f89331a;
        map.put(numValueOf, new q(10, kVar));
        map.put(org.bouncycastle.util.d.valueOf(2), new q(16, kVar));
        map.put(org.bouncycastle.util.d.valueOf(3), new q(20, kVar));
        Integer numValueOf2 = org.bouncycastle.util.d.valueOf(4);
        org.bouncycastle.asn1.k kVar2 = org.bouncycastle.asn1.nist.b.f89332c;
        map.put(numValueOf2, new q(10, kVar2));
        map.put(org.bouncycastle.util.d.valueOf(5), new q(16, kVar2));
        map.put(org.bouncycastle.util.d.valueOf(6), new q(20, kVar2));
        Integer numValueOf3 = org.bouncycastle.util.d.valueOf(7);
        org.bouncycastle.asn1.k kVar3 = org.bouncycastle.asn1.nist.b.f89340k;
        map.put(numValueOf3, new q(10, kVar3));
        map.put(org.bouncycastle.util.d.valueOf(8), new q(16, kVar3));
        map.put(org.bouncycastle.util.d.valueOf(9), new q(20, kVar3));
        Integer numValueOf4 = org.bouncycastle.util.d.valueOf(10);
        org.bouncycastle.asn1.k kVar4 = org.bouncycastle.asn1.nist.b.f89341l;
        map.put(numValueOf4, new q(10, kVar4));
        map.put(org.bouncycastle.util.d.valueOf(11), new q(16, kVar4));
        map.put(org.bouncycastle.util.d.valueOf(12), new q(20, kVar4));
        f89977h = Collections.unmodifiableMap(map);
    }

    public q(int i2, org.bouncycastle.asn1.k kVar) {
        if (i2 < 2) {
            com.google.gson.internal.c.t("height must be >= 2");
            throw null;
        }
        if (kVar == null) {
            com.google.gson.internal.c.s("digest == null");
            throw null;
        }
        this.b = i2;
        int i3 = 2;
        while (true) {
            int i4 = this.b;
            if (i3 > i4) {
                defpackage.e.f("should never happen...");
                throw null;
            }
            if ((i4 - i3) % 2 == 0) {
                this.f89979c = i3;
                String str = (String) c.b.get(kVar);
                if (str == null) {
                    com.facebook.appevents.h.g(kVar, "unrecognized digest oid: ");
                    throw null;
                }
                this.f89981e = str;
                androidx.collection.i iVar = new androidx.collection.i(kVar);
                this.f89983g = iVar;
                int i5 = iVar.b;
                this.f89982f = i5;
                int i6 = iVar.f2146c;
                this.f89980d = i6;
                this.f89978a = (b) b.f89933c.get(b.a(i5, i6, iVar.f2147d, i2, str));
                return;
            }
            i3++;
        }
    }

    public q(ExtendedDigest extendedDigest, int i2) {
        this(i2, c.b(extendedDigest.getAlgorithmName()));
    }
}
