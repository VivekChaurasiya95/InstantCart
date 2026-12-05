package org.bouncycastle.pqc.crypto.lms;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f89875d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89876a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.asn1.k f89877c;

    static {
        org.bouncycastle.asn1.k kVar = org.bouncycastle.asn1.nist.b.f89331a;
        k kVar2 = new k(5, 5, kVar);
        k kVar3 = new k(6, 10, kVar);
        k kVar4 = new k(7, 15, kVar);
        k kVar5 = new k(8, 20, kVar);
        k kVar6 = new k(9, 25, kVar);
        LMSigParameters$1 lMSigParameters$1 = new LMSigParameters$1();
        lMSigParameters$1.put(5, kVar2);
        lMSigParameters$1.put(6, kVar3);
        lMSigParameters$1.put(7, kVar4);
        lMSigParameters$1.put(8, kVar5);
        lMSigParameters$1.put(9, kVar6);
        f89875d = lMSigParameters$1;
    }

    public k(int i2, int i3, org.bouncycastle.asn1.k kVar) {
        this.f89876a = i2;
        this.b = i3;
        this.f89877c = kVar;
    }
}
