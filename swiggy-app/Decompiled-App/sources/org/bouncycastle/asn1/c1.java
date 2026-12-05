package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 extends p {
    public int b;

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        if (z) {
            dVar.l(48);
        }
        in.swiggy.dls.do_component_kit.offerwidget.v3.d dVarH = dVar.h();
        int length = this.f89352a.length;
        int i2 = 0;
        if (this.b >= 0 || length > 16) {
            dVar.q(t());
            while (i2 < length) {
                dVarH.s(this.f89352a[i2].c(), true);
                i2++;
            }
            return;
        }
        n[] nVarArr = new n[length];
        int iJ = 0;
        for (int i3 = 0; i3 < length; i3++) {
            n nVarO = this.f89352a[i3].c().o();
            nVarArr[i3] = nVarO;
            iJ += nVarO.j();
        }
        this.b = iJ;
        dVar.q(iJ);
        while (i2 < length) {
            dVarH.s(nVarArr[i2], true);
            i2++;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int iT = t();
        return j1.a(iT) + 1 + iT;
    }

    @Override // org.bouncycastle.asn1.p, org.bouncycastle.asn1.n
    public final n o() {
        return this;
    }

    public final int t() {
        if (this.b < 0) {
            int length = this.f89352a.length;
            int iJ = 0;
            for (int i2 = 0; i2 < length; i2++) {
                iJ += this.f89352a[i2].c().o().j();
            }
            this.b = iJ;
        }
        return this.b;
    }
}
