package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89386a;

    public r0(byte[] bArr) {
        this.f89386a = bArr;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof r0) {
            return Arrays.equals(this.f89386a, ((r0) nVar).f89386a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89386a);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(19, z, this.f89386a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        byte[] bArr = this.f89386a;
        return j1.a(bArr.length) + 1 + bArr.length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    public final String toString() {
        return org.bouncycastle.util.h.a(this.f89386a);
    }
}
