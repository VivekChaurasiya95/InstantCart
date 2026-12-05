package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f89394a;

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof s) {
            return Arrays.equals(this.f89394a, ((s) nVar).f89394a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89394a);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(23, z, this.f89394a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int length = this.f89394a.length;
        return j1.a(length) + 1 + length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    public final String toString() {
        return org.bouncycastle.util.h.a(this.f89394a);
    }
}
