package org.bouncycastle.pqc.crypto.lms;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f89855e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89856a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f89857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.bouncycastle.asn1.k f89858d;

    static {
        org.bouncycastle.asn1.k kVar = org.bouncycastle.asn1.nist.b.f89331a;
        d dVar = new d(1, 1, 265, kVar);
        d dVar2 = new d(2, 2, 133, kVar);
        d dVar3 = new d(3, 4, 67, kVar);
        d dVar4 = new d(4, 8, 34, kVar);
        LMOtsParameters$1 lMOtsParameters$1 = new LMOtsParameters$1();
        lMOtsParameters$1.put(1, dVar);
        lMOtsParameters$1.put(2, dVar2);
        lMOtsParameters$1.put(3, dVar3);
        lMOtsParameters$1.put(4, dVar4);
        f89855e = lMOtsParameters$1;
    }

    public d(int i2, int i3, int i4, org.bouncycastle.asn1.k kVar) {
        this.f89856a = i2;
        this.b = i3;
        this.f89857c = i4;
        this.f89858d = kVar;
    }
}
