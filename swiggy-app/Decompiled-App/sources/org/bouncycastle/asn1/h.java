package org.bouncycastle.asn1;

import java.math.BigInteger;
import java.security.AccessControlException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89310a;
    public final int b;

    public h(boolean z, byte[] bArr) {
        if (w(bArr)) {
            com.google.gson.internal.c.t("malformed integer");
            throw null;
        }
        this.f89310a = z ? in.swiggy.android.widget.multisizemxn.item.n.g(bArr) : bArr;
        int length = bArr.length - 1;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (bArr[i2] != (bArr[i3] >> 7)) {
                break;
            } else {
                i2 = i3;
            }
        }
        this.b = i2;
    }

    public static h p(Object obj) {
        if (obj == null || (obj instanceof h)) {
            return (h) obj;
        }
        if (!(obj instanceof byte[])) {
            com.google.gson.internal.c.t("illegal object in getInstance: ".concat(obj.getClass().getName()));
            return null;
        }
        try {
            return (h) n.l((byte[]) obj);
        } catch (Exception e2) {
            org.apache.commons.io.file.d.n(e2, "encoding error in getInstance: ");
            return null;
        }
    }

    public static int u(int i2, byte[] bArr, int i3) {
        int length = bArr.length;
        int iMax = Math.max(i2, length - 4);
        int i4 = i3 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i4;
            }
            i4 = (i4 << 8) | (bArr[iMax] & 255);
        }
    }

    public static boolean w(byte[] bArr) {
        boolean zC;
        int length = bArr.length;
        if (length != 0) {
            if (length != 1 && bArr[0] == (bArr[1] >> 7)) {
                try {
                    zC = org.bouncycastle.util.f.c(org.bouncycastle.util.f.a("org.bouncycastle.asn1.allow_unsafe_integer"));
                } catch (AccessControlException unused) {
                    zC = false;
                }
                if (!zC) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar instanceof h) {
            return Arrays.equals(this.f89310a, ((h) nVar).f89310a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.x(this.f89310a);
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(2, z, this.f89310a);
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        byte[] bArr = this.f89310a;
        return j1.a(bArr.length) + 1 + bArr.length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    public final BigInteger q() {
        return new BigInteger(1, this.f89310a);
    }

    public final BigInteger r() {
        return new BigInteger(this.f89310a);
    }

    public final boolean s(BigInteger bigInteger) {
        return bigInteger != null && u(this.b, this.f89310a, -1) == bigInteger.intValue() && r().equals(bigInteger);
    }

    public final int t() {
        byte[] bArr = this.f89310a;
        int length = bArr.length;
        int i2 = this.b;
        int i3 = length - i2;
        if (i3 <= 4 && (i3 != 4 || (bArr[i2] & 128) == 0)) {
            return u(i2, bArr, 255);
        }
        kotlinx.io.a.C("ASN.1 Integer out of positive int range");
        return 0;
    }

    public final String toString() {
        return r().toString();
    }

    public final int v() {
        byte[] bArr = this.f89310a;
        int length = bArr.length;
        int i2 = this.b;
        if (length - i2 <= 4) {
            return u(i2, bArr, -1);
        }
        kotlinx.io.a.C("ASN.1 Integer out of int range");
        return 0;
    }

    public final long x() {
        byte[] bArr = this.f89310a;
        int length = bArr.length;
        int i2 = this.b;
        if (length - i2 > 8) {
            kotlinx.io.a.C("ASN.1 Integer out of long range");
            return 0L;
        }
        int length2 = bArr.length;
        int iMax = Math.max(i2, length2 - 8);
        long j2 = bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length2) {
                return j2;
            }
            j2 = (j2 << 8) | ((long) (bArr[iMax] & 255));
        }
    }

    public h(BigInteger bigInteger) {
        this.f89310a = bigInteger.toByteArray();
        this.b = 0;
    }

    public h(long j2) {
        this.f89310a = BigInteger.valueOf(j2).toByteArray();
        this.b = 0;
    }
}
