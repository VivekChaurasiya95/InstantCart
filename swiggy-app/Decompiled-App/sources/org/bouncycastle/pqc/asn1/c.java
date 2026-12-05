package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f89799a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f89800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f89801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f89802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f89803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f89804g;

    public static c h(org.bouncycastle.asn1.n nVar) {
        if (nVar == null) {
            return null;
        }
        p pVarP = p.p(nVar);
        c cVar = new c();
        cVar.f89799a = ((org.bouncycastle.asn1.h) pVarP.q(0)).v();
        cVar.b = ((org.bouncycastle.asn1.h) pVarP.q(1)).v();
        cVar.f89800c = ((org.bouncycastle.asn1.l) pVarP.q(2)).f89324a;
        cVar.f89801d = ((org.bouncycastle.asn1.l) pVarP.q(3)).f89324a;
        cVar.f89803f = ((org.bouncycastle.asn1.l) pVarP.q(4)).f89324a;
        cVar.f89804g = ((org.bouncycastle.asn1.l) pVarP.q(5)).f89324a;
        cVar.f89802e = ((org.bouncycastle.asn1.l) pVarP.q(6)).f89324a;
        return cVar;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(new org.bouncycastle.asn1.h(this.f89799a));
        dVar.a(new org.bouncycastle.asn1.h(this.b));
        dVar.a(new p0(this.f89800c));
        dVar.a(new p0(this.f89801d));
        dVar.a(new p0(this.f89803f));
        dVar.a(new p0(this.f89804g));
        dVar.a(new p0(this.f89802e));
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
