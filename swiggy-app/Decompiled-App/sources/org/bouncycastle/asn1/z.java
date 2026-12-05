package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends p {
    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        dVar.p(48, z, this.f89352a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int length = this.f89352a.length;
        int iJ = 0;
        for (int i2 = 0; i2 < length; i2++) {
            iJ += this.f89352a[i2].c().j();
        }
        return iJ + 4;
    }
}
