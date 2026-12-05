package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 extends q {
    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        dVar.p(49, z, this.f89382a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int iJ = 0;
        for (c cVar : this.f89382a) {
            iJ += cVar.c().j();
        }
        return iJ + 4;
    }
}
