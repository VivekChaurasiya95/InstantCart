package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends n {
    public static final e[] b = new e[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89290a;

    public e(byte[] bArr) {
        if (h.w(bArr)) {
            com.google.gson.internal.c.t("malformed enumerated");
            throw null;
        }
        int i2 = 0;
        if ((bArr[0] & 128) != 0) {
            com.google.gson.internal.c.t("enumerated must be non-negative");
            throw null;
        }
        this.f89290a = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        int length = bArr.length - 1;
        while (i2 < length) {
            byte b2 = bArr[i2];
            i2++;
            if (b2 != (bArr[i2] >> 7)) {
                return;
            }
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof e) {
            return Arrays.equals(this.f89290a, ((e) nVar).f89290a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89290a);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(10, z, this.f89290a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        byte[] bArr = this.f89290a;
        return j1.a(bArr.length) + 1 + bArr.length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }
}
