package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89796a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.pqc.math.linearalgebra.a f89797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.bouncycastle.asn1.x509.a f89798d;

    public b(p pVar) {
        this.f89796a = ((org.bouncycastle.asn1.h) pVar.q(0)).v();
        this.b = ((org.bouncycastle.asn1.h) pVar.q(1)).v();
        this.f89797c = new org.bouncycastle.pqc.math.linearalgebra.a(((org.bouncycastle.asn1.l) pVar.q(2)).f89324a);
        this.f89798d = org.bouncycastle.asn1.x509.a.h(pVar.q(3));
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(new org.bouncycastle.asn1.h(this.f89796a));
        dVar.a(new org.bouncycastle.asn1.h(this.b));
        dVar.a(new p0(this.f89797c.a()));
        dVar.a(this.f89798d);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public b(int i2, int i3, org.bouncycastle.pqc.math.linearalgebra.a aVar, org.bouncycastle.asn1.x509.a aVar2) {
        this.f89796a = i2;
        this.b = i3;
        this.f89797c = new org.bouncycastle.pqc.math.linearalgebra.a(aVar.a());
        this.f89798d = aVar2;
    }
}
