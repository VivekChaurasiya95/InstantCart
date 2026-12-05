package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends org.bouncycastle.asn1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.bouncycastle.asn1.h f89460a;
    public final org.bouncycastle.asn1.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.bouncycastle.asn1.h f89461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.bouncycastle.asn1.h f89462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f89463e;

    public b(p pVar) {
        c cVar = null;
        if (pVar.size() < 3 || pVar.size() > 5) {
            com.google.gson.internal.c.h(pVar.size(), "Bad sequence size: ");
            throw null;
        }
        Enumeration enumerationR = pVar.r();
        this.f89460a = org.bouncycastle.asn1.h.p(enumerationR.nextElement());
        this.b = org.bouncycastle.asn1.h.p(enumerationR.nextElement());
        this.f89461c = org.bouncycastle.asn1.h.p(enumerationR.nextElement());
        org.bouncycastle.asn1.c cVar2 = enumerationR.hasMoreElements() ? (org.bouncycastle.asn1.c) enumerationR.nextElement() : null;
        if (cVar2 == null || !(cVar2 instanceof org.bouncycastle.asn1.h)) {
            this.f89462d = null;
        } else {
            this.f89462d = org.bouncycastle.asn1.h.p(cVar2);
            cVar2 = enumerationR.hasMoreElements() ? (org.bouncycastle.asn1.c) enumerationR.nextElement() : null;
        }
        if (cVar2 == null) {
            this.f89463e = null;
            return;
        }
        n nVarC = cVar2.c();
        if (nVarC != null) {
            p pVarP = p.p(nVarC);
            c cVar3 = new c();
            if (pVarP.size() != 2) {
                com.google.gson.internal.c.h(pVarP.size(), "Bad sequence size: ");
                throw null;
            }
            cVar3.f89464a = h0.r(pVarP.q(0));
            cVar3.b = org.bouncycastle.asn1.h.p(pVarP.q(1));
            cVar = cVar3;
        }
        this.f89463e = cVar;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(5);
        dVar.a(this.f89460a);
        dVar.a(this.b);
        dVar.a(this.f89461c);
        org.bouncycastle.asn1.h hVar = this.f89462d;
        if (hVar != null) {
            dVar.a(hVar);
        }
        c cVar = this.f89463e;
        if (cVar != null) {
            dVar.a(cVar);
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
