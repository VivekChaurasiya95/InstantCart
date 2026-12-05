package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f89457a;
    public h0 b;

    public d(a aVar, i iVar) {
        this.b = new h0(iVar.c().g("DER"), 0);
        this.f89457a = aVar;
    }

    public static d h(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            p pVarP = p.p(obj);
            d dVar = new d();
            if (pVarP.size() == 2) {
                Enumeration enumerationR = pVarP.r();
                dVar.f89457a = a.h(enumerationR.nextElement());
                dVar.b = h0.r(enumerationR.nextElement());
                return dVar;
            }
            com.google.gson.internal.c.h(pVarP.size(), "Bad sequence size: ");
        }
        return null;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        dVar.a(this.f89457a);
        dVar.a(this.b);
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }

    public final n i() {
        return n.l(this.b.q());
    }

    public d(a aVar, byte[] bArr) {
        this.b = new h0(bArr, 0);
        this.f89457a = aVar;
    }
}
