package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends f {
    @Override // org.bouncycastle.asn1.f, org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(24, z, q());
    }

    @Override // org.bouncycastle.asn1.f, org.bouncycastle.asn1.n
    public final int j() {
        int length = q().length;
        return j1.a(length) + 1 + length;
    }

    @Override // org.bouncycastle.asn1.f, org.bouncycastle.asn1.n
    public final n n() {
        return this;
    }

    @Override // org.bouncycastle.asn1.f, org.bouncycastle.asn1.n
    public final n o() {
        return this;
    }

    public final byte[] q() {
        byte[] bArr = this.f89296a;
        if (bArr[bArr.length - 1] == 90) {
            if (!p(10) || !p(11)) {
                byte[] bArr2 = new byte[bArr.length + 4];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                System.arraycopy(org.bouncycastle.util.h.b("0000Z"), 0, bArr2, bArr.length - 1, 5);
                return bArr2;
            }
            if (!p(12) || !p(13)) {
                byte[] bArr3 = new byte[bArr.length + 2];
                System.arraycopy(bArr, 0, bArr3, 0, bArr.length - 1);
                System.arraycopy(org.bouncycastle.util.h.b("00Z"), 0, bArr3, bArr.length - 1, 3);
                return bArr3;
            }
            for (int i2 = 0; i2 != bArr.length; i2++) {
                if (bArr[i2] == 46 && i2 == 14) {
                    int length = bArr.length - 2;
                    while (length > 0 && bArr[length] == 48) {
                        length--;
                    }
                    if (bArr[length] == 46) {
                        byte[] bArr4 = new byte[length + 1];
                        System.arraycopy(bArr, 0, bArr4, 0, length);
                        bArr4[length] = 90;
                        return bArr4;
                    }
                    byte[] bArr5 = new byte[length + 2];
                    int i3 = length + 1;
                    System.arraycopy(bArr, 0, bArr5, 0, i3);
                    bArr5[i3] = 90;
                    return bArr5;
                }
            }
        }
        return bArr;
    }
}
