package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.asn1.h f89827a;
    public final org.bouncycastle.asn1.x509.a b;

    public h(p pVar) {
        this.f89827a = org.bouncycastle.asn1.h.p(pVar.q(0));
        this.b = org.bouncycastle.asn1.x509.a.h(pVar.q(1));
    }

    public static final h h(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(p.p(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(this.f89827a);
        dVar.a(this.b);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public h(org.bouncycastle.asn1.x509.a aVar) {
        this.f89827a = new org.bouncycastle.asn1.h(0L);
        this.b = aVar;
    }
}
