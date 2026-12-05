package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends p {
    public int b;

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        if (z) {
            dVar.l(48);
        }
        q0 q0VarF = dVar.f();
        int length = this.f89352a.length;
        int i2 = 0;
        if (this.b >= 0 || length > 16) {
            dVar.q(t());
            while (i2 < length) {
                this.f89352a[i2].c().n().i(q0VarF, true);
                i2++;
            }
            return;
        }
        n[] nVarArr = new n[length];
        int iJ = 0;
        for (int i3 = 0; i3 < length; i3++) {
            n nVarN = this.f89352a[i3].c().n();
            nVarArr[i3] = nVarN;
            iJ += nVarN.j();
        }
        this.b = iJ;
        dVar.q(iJ);
        while (i2 < length) {
            nVarArr[i2].i(q0VarF, true);
            i2++;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int iT = t();
        return j1.a(iT) + 1 + iT;
    }

    @Override // org.bouncycastle.asn1.p, org.bouncycastle.asn1.n
    public final n n() {
        return this;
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
                iJ += this.f89352a[i2].c().n().j();
            }
            this.b = iJ;
        }
        return this.b;
    }
}
