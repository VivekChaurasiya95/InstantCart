package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 extends a {
    public static h0 r(Object obj) {
        if (obj == null || (obj instanceof h0)) {
            return (h0) obj;
        }
        if (obj instanceof a1) {
            a1 a1Var = (a1) obj;
            return new h0(a1Var.f89258a, a1Var.b);
        }
        if (!(obj instanceof byte[])) {
            com.google.gson.internal.c.t("illegal object in getInstance: ".concat(obj.getClass().getName()));
            return null;
        }
        try {
            return (h0) n.l((byte[]) obj);
        } catch (Exception e2) {
            org.apache.commons.io.file.d.n(e2, "encoding error in getInstance: ");
            return null;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        byte[] bArr = this.f89258a;
        int length = bArr.length;
        int i2 = this.b;
        if (length != 0 && i2 != 0) {
            int i3 = length - 1;
            byte b = bArr[i3];
            byte b2 = (byte) ((255 << i2) & b);
            if (b != b2) {
                byte b3 = (byte) i2;
                if (z) {
                    dVar.l(3);
                }
                dVar.q(length + 1);
                dVar.l(b3);
                dVar.m(bArr, 0, i3);
                dVar.l(b2);
                return;
            }
        }
        byte b4 = (byte) i2;
        if (z) {
            dVar.l(3);
        } else {
            dVar.getClass();
        }
        dVar.q(bArr.length + 1);
        dVar.l(b4);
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

    @Override // org.bouncycastle.asn1.a, org.bouncycastle.asn1.n
    public final n n() {
        return this;
    }

    @Override // org.bouncycastle.asn1.n
    public final n o() {
        return this;
    }
}
