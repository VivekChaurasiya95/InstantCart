package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89805a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.pqc.math.linearalgebra.a f89806c;

    public d(p pVar) {
        this.f89805a = ((org.bouncycastle.asn1.h) pVar.q(0)).v();
        this.b = ((org.bouncycastle.asn1.h) pVar.q(1)).v();
        this.f89806c = new org.bouncycastle.pqc.math.linearalgebra.a(((org.bouncycastle.asn1.l) pVar.q(2)).f89324a);
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(new org.bouncycastle.asn1.h(this.f89805a));
        dVar.a(new org.bouncycastle.asn1.h(this.b));
        dVar.a(new p0(this.f89806c.a()));
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public d(int i2, int i3, org.bouncycastle.pqc.math.linearalgebra.a aVar) {
        this.f89805a = i2;
        this.b = i3;
        this.f89806c = new org.bouncycastle.pqc.math.linearalgebra.a(aVar);
    }
}
