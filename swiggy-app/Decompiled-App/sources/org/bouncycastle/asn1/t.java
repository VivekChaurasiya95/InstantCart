package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f89411a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f89412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f89413d;

    public t(byte[] bArr, int i2, int i3, boolean z) {
        this.f89413d = i3;
        this.f89411a = z;
        this.b = i2;
        this.f89412c = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (!(nVar instanceof t)) {
            return false;
        }
        t tVar = (t) nVar;
        return this.f89411a == tVar.f89411a && this.b == tVar.b && Arrays.equals(this.f89412c, tVar.f89412c);
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        boolean z = this.f89411a;
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89412c) ^ ((z ? 1 : 0) ^ this.b);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        int i2 = this.f89413d;
        byte[] bArr = this.f89412c;
        int i3 = this.b;
        boolean z2 = this.f89411a;
        switch (i2) {
            case 0:
                dVar.t(z2 ? 96 : 64, i3, z);
                dVar.l(128);
                dVar.m(bArr, 0, bArr.length);
                dVar.l(0);
                dVar.l(0);
                break;
            default:
                dVar.t(z2 ? 96 : 64, i3, z);
                dVar.q(bArr.length);
                dVar.m(bArr, 0, bArr.length);
                break;
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int iB = j1.b(this.b);
        byte[] bArr = this.f89412c;
        return j1.a(bArr.length) + iB + bArr.length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return this.f89411a;
    }

    public final String toString() {
        String strA;
        StringBuffer stringBuffer = new StringBuffer("[");
        if (this.f89411a) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(this.b));
        stringBuffer.append("]");
        byte[] bArr = this.f89412c;
        if (bArr != null) {
            stringBuffer.append(" #");
            strA = org.bouncycastle.util.h.a(org.bouncycastle.util.encoders.a.d(bArr.length, bArr));
        } else {
            strA = " #null";
        }
        stringBuffer.append(strA);
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }
}
