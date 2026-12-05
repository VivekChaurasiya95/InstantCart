package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class f extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89296a;

    public f(byte[] bArr) {
        if (bArr.length < 4) {
            com.google.gson.internal.c.t("GeneralizedTime string too short");
            throw null;
        }
        this.f89296a = bArr;
        if (p(0) && p(1) && p(2) && p(3)) {
            return;
        }
        com.google.gson.internal.c.t("illegal characters in GeneralizedTime string");
        throw null;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (!(nVar instanceof f)) {
            return false;
        }
        return Arrays.equals(this.f89296a, ((f) nVar).f89296a);
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89296a);
    }

    @Override // org.bouncycastle.asn1.n
    public void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(24, z, this.f89296a);
    }

    @Override // org.bouncycastle.asn1.n
    public int j() {
        int length = this.f89296a.length;
        return j1.a(length) + 1 + length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    @Override // org.bouncycastle.asn1.n
    public n n() {
        return new k0(this.f89296a);
    }

    @Override // org.bouncycastle.asn1.n
    public n o() {
        return new k0(this.f89296a);
    }

    public final boolean p(int i2) {
        byte b;
        byte[] bArr = this.f89296a;
        return bArr.length > i2 && (b = bArr[i2]) >= 48 && b <= 57;
    }
}
