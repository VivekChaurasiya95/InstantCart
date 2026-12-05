package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89450a;

    public w0(byte[] bArr) {
        this.f89450a = bArr;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof w0) {
            return Arrays.equals(this.f89450a, ((w0) nVar).f89450a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89450a);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(12, z, this.f89450a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        byte[] bArr = this.f89450a;
        return j1.a(bArr.length) + 1 + bArr.length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    public final String toString() {
        int i2 = org.bouncycastle.util.h.f90051a;
        byte[] bArr = this.f89450a;
        int length = bArr.length;
        char[] cArr = new char[length];
        short[] sArr = org.bouncycastle.util.encoders.b.f90048a;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i3 < bArr.length) {
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b < 0) {
                short s = org.bouncycastle.util.encoders.b.f90048a[b & 127];
                int i6 = s >>> 8;
                byte b2 = (byte) s;
                while (true) {
                    if (b2 >= 0) {
                        if (i5 < bArr.length) {
                            int i7 = i5 + 1;
                            byte b3 = bArr[i5];
                            i6 = (i6 << 6) | (b3 & 63);
                            b2 = org.bouncycastle.util.encoders.b.b[b2 + ((b3 & 255) >>> 4)];
                            i5 = i7;
                        }
                    } else if (b2 != -2) {
                        if (i6 <= 65535) {
                            if (i4 < length) {
                                cArr[i4] = (char) i6;
                                i4++;
                                i3 = i5;
                            }
                        } else if (i4 < length - 1) {
                            int i8 = i4 + 1;
                            cArr[i4] = (char) ((i6 >>> 10) + 55232);
                            i4 += 2;
                            cArr[i8] = (char) ((i6 & 1023) | 56320);
                            i3 = i5;
                        }
                    }
                    i4 = -1;
                    break;
                }
            }
            if (i4 >= length) {
                i4 = -1;
                break;
            }
            cArr[i4] = (char) b;
            i3 = i5;
            i4++;
        }
        if (i4 >= 0) {
            return new String(cArr, 0, i4);
        }
        com.google.gson.internal.c.t("Invalid UTF-8 input");
        return null;
    }
}
