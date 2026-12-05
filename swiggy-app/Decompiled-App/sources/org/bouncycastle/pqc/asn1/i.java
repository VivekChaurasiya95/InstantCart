package org.bouncycastle.pqc.asn1;

import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.asn1.h f89828a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.asn1.x509.a f89829c;

    public i(p pVar) {
        this.f89828a = org.bouncycastle.asn1.h.p(pVar.q(0));
        this.b = org.bouncycastle.asn1.h.p(pVar.q(1)).v();
        this.f89829c = org.bouncycastle.asn1.x509.a.h(pVar.q(2));
    }

    public static i h(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(p.p(obj));
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final org.bouncycastle.asn1.n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d();
        dVar.a(this.f89828a);
        dVar.a(new org.bouncycastle.asn1.h(this.b));
        dVar.a(this.f89829c);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public i(int i2, org.bouncycastle.asn1.x509.a aVar) {
        this.f89828a = new org.bouncycastle.asn1.h(0L);
        this.b = i2;
        this.f89829c = aVar;
    }
}
