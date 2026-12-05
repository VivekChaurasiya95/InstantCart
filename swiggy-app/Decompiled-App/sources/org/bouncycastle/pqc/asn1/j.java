package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.asn1.h f89830a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f89831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.bouncycastle.asn1.x509.a f89832d;

    public j(p pVar) {
        this.f89830a = org.bouncycastle.asn1.h.p(pVar.q(0));
        this.b = org.bouncycastle.asn1.h.p(pVar.q(1)).v();
        this.f89831c = org.bouncycastle.asn1.h.p(pVar.q(2)).v();
        this.f89832d = org.bouncycastle.asn1.x509.a.h(pVar.q(3));
    }

    public static j h(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(p.p(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(this.f89830a);
        dVar.a(new org.bouncycastle.asn1.h(this.b));
        dVar.a(new org.bouncycastle.asn1.h(this.f89831c));
        dVar.a(this.f89832d);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public j(int i2, int i3, org.bouncycastle.asn1.x509.a aVar) {
        this.f89830a = new org.bouncycastle.asn1.h(0L);
        this.b = i2;
        this.f89831c = i3;
        this.f89832d = aVar;
    }
}
