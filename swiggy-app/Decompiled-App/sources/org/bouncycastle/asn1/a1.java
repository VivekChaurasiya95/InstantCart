package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 extends a {
    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        byte b = (byte) this.b;
        if (z) {
            dVar.l(3);
        } else {
            dVar.getClass();
        }
        byte[] bArr = this.f89258a;
        dVar.q(bArr.length + 1);
        dVar.l(b);
        dVar.m(bArr, 0, bArr.length);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        byte[] bArr = this.f89258a;
        return j1.a(bArr.length + 1) + 1 + bArr.length + 1;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    @Override // org.bouncycastle.asn1.n
    public final n o() {
        return this;
    }
}
