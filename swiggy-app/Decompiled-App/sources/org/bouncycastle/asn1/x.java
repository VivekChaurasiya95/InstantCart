package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends l {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l[] f89451c;

    public x(byte[] bArr, l[] lVarArr) {
        super(bArr);
        this.f89451c = lVarArr;
        this.b = 1000;
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        Enumeration enumerationR = r();
        if (z) {
            dVar.l(36);
        }
        dVar.l(128);
        dVar.n(enumerationR);
        dVar.l(0);
        dVar.l(0);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        Enumeration enumerationR = r();
        int iJ = 0;
        while (enumerationR.hasMoreElements()) {
            iJ += ((c) enumerationR.nextElement()).c().j();
        }
        return iJ + 4;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return true;
    }

    public final Enumeration r() {
        return this.f89451c == null ? new w(this, 0) : new w(this, 1);
    }
}
