package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89482a;

    public z0(byte[] bArr) {
        this.f89482a = bArr;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (!(nVar instanceof z0)) {
            return false;
        }
        return Arrays.equals(this.f89482a, ((z0) nVar).f89482a);
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89482a);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(26, z, this.f89482a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        byte[] bArr = this.f89482a;
        return j1.a(bArr.length) + 1 + bArr.length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    public final String toString() {
        return org.bouncycastle.util.h.a(this.f89482a);
    }
}
