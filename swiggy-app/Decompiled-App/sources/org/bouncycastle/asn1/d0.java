package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends r {
    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        Enumeration oVar;
        dVar.t(160, this.f89384a, z);
        dVar.l(128);
        boolean z2 = this.b;
        c cVar = this.f89385c;
        if (z2) {
            dVar.s(cVar.c(), true);
        } else {
            if (cVar instanceof l) {
                oVar = cVar instanceof x ? ((x) cVar).r() : new x(((l) cVar).f89324a, null).r();
            } else if (cVar instanceof p) {
                oVar = ((p) cVar).r();
            } else {
                if (!(cVar instanceof q)) {
                    throw new ASN1Exception("not implemented: ".concat(cVar.getClass().getName()));
                }
                oVar = new o((q) cVar, 1);
            }
            dVar.n(oVar);
        }
        dVar.l(0);
        dVar.l(0);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int iJ = this.f89385c.c().j();
        boolean z = this.b;
        int i2 = this.f89384a;
        if (z) {
            return j1.a(iJ) + j1.b(i2) + iJ;
        }
        return j1.b(i2) + (iJ - 1);
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return this.b || this.f89385c.c().m();
    }
}
