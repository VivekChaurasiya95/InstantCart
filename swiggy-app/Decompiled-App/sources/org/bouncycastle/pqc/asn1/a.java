package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f89791a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f89792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f89793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f89794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.bouncycastle.asn1.x509.a f89795f;

    public static a h(org.bouncycastle.asn1.n nVar) {
        if (nVar == null) {
            return null;
        }
        p pVarP = p.p(nVar);
        a aVar = new a();
        aVar.f89791a = ((org.bouncycastle.asn1.h) pVarP.q(0)).v();
        aVar.b = ((org.bouncycastle.asn1.h) pVarP.q(1)).v();
        aVar.f89792c = ((org.bouncycastle.asn1.l) pVarP.q(2)).f89324a;
        aVar.f89793d = ((org.bouncycastle.asn1.l) pVarP.q(3)).f89324a;
        aVar.f89794e = ((org.bouncycastle.asn1.l) pVarP.q(4)).f89324a;
        aVar.f89795f = org.bouncycastle.asn1.x509.a.h(pVarP.q(5));
        return aVar;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(new org.bouncycastle.asn1.h(this.f89791a));
        dVar.a(new org.bouncycastle.asn1.h(this.b));
        dVar.a(new p0(this.f89792c));
        dVar.a(new p0(this.f89793d));
        dVar.a(new p0(this.f89794e));
        dVar.a(this.f89795f);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
