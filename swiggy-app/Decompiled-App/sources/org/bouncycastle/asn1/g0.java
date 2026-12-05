package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f89305a;

    public g0(char[] cArr) {
        this.f89305a = cArr;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof g0) {
            return Arrays.equals(this.f89305a, ((g0) nVar).f89305a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        char[] cArr = this.f89305a;
        int length = cArr.length;
        int i2 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i2;
            }
            i2 = (i2 * 257) ^ cArr[length];
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) throws IOException {
        char[] cArr = this.f89305a;
        int length = cArr.length;
        if (z) {
            dVar.l(30);
        }
        dVar.q(length * 2);
        byte[] bArr = new byte[8];
        int i2 = length & (-4);
        int i3 = 0;
        while (i3 < i2) {
            char c2 = cArr[i3];
            char c3 = cArr[i3 + 1];
            char c4 = cArr[i3 + 2];
            char c5 = cArr[i3 + 3];
            i3 += 4;
            bArr[0] = (byte) (c2 >> '\b');
            bArr[1] = (byte) c2;
            bArr[2] = (byte) (c3 >> '\b');
            bArr[3] = (byte) c3;
            bArr[4] = (byte) (c4 >> '\b');
            bArr[5] = (byte) c4;
            bArr[6] = (byte) (c5 >> '\b');
            bArr[7] = (byte) c5;
            dVar.m(bArr, 0, 8);
        }
        if (i3 < length) {
            int i4 = 0;
            do {
                char c6 = cArr[i3];
                i3++;
                int i5 = i4 + 1;
                bArr[i4] = (byte) (c6 >> '\b');
                i4 += 2;
                bArr[i5] = (byte) c6;
            } while (i3 < length);
            dVar.m(bArr, 0, i4);
        }
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        char[] cArr = this.f89305a;
        return (cArr.length * 2) + j1.a(cArr.length * 2) + 1;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    public final String toString() {
        return new String(this.f89305a);
    }
}
