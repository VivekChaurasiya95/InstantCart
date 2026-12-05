package org.bouncycastle.math.ec.custom.sec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends org.bouncycastle.math.ec.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89607h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89608g;

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89607h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SecP128R1FieldElement");
            throw null;
        }
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            kotlinx.io.a.w();
            throw null;
        }
        int[] iArr = new int[4];
        for (int i2 = 0; i2 < 4; i2++) {
            iArr[i2] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        if ((iArr[3] >>> 1) >= 2147483646) {
            int[] iArr2 = b.f89593a;
            if (in.swiggy.android.notificationkit.processors.b.r(iArr, iArr2)) {
                long j2 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
                iArr[0] = (int) j2;
                long j3 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j2 >> 32);
                iArr[1] = (int) j3;
                long j4 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j3 >> 32);
                iArr[2] = (int) j4;
                iArr[3] = (int) (((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j4 >> 32));
            }
        }
        this.f89608g = iArr;
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m a(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[4];
        b.a(this.f89608g, ((c) mVar).f89608g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m b() {
        int[] iArr = new int[4];
        if (in.swiggy.android.orderdetails.utils.b.B(4, this.f89608g, iArr) != 0 || ((iArr[3] >>> 1) >= 2147483646 && in.swiggy.android.notificationkit.processors.b.r(iArr, b.f89593a))) {
            b.g(iArr);
        }
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m d(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[4];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89593a, ((c) mVar).f89608g, iArr);
        b.z(iArr, this.f89608g, iArr);
        return new c(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        int[] iArr = ((c) obj).f89608g;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (this.f89608g[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89607h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m g() {
        int[] iArr = new int[4];
        in.swiggy.android.feature.egregiouscart.d.p(b.f89593a, this.f89608g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return in.swiggy.android.notificationkit.processors.b.t(this.f89608g);
    }

    public final int hashCode() {
        return in.swiggy.android.widget.multisizemxn.item.n.w(4, this.f89608g) ^ f89607h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return in.swiggy.android.notificationkit.processors.b.u(this.f89608g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m j(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[4];
        b.z(this.f89608g, ((c) mVar).f89608g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m m() {
        int[] iArr;
        int[] iArr2 = new int[4];
        int[] iArr3 = b.f89593a;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89608g;
            if (i2 >= 4) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.notificationkit.processors.b.M(iArr3, iArr3, iArr2);
        } else {
            in.swiggy.android.notificationkit.processors.b.M(iArr3, iArr, iArr2);
        }
        return new c(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m n() {
        int[] iArr = this.f89608g;
        if (in.swiggy.android.notificationkit.processors.b.u(iArr) || in.swiggy.android.notificationkit.processors.b.t(iArr)) {
            return this;
        }
        int[] iArr2 = new int[4];
        b.a0(iArr, iArr2);
        b.z(iArr2, iArr, iArr2);
        int[] iArr3 = new int[4];
        b.h0(2, iArr2, iArr3);
        b.z(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[4];
        b.h0(4, iArr3, iArr4);
        b.z(iArr4, iArr3, iArr4);
        b.h0(2, iArr4, iArr3);
        b.z(iArr3, iArr2, iArr3);
        b.h0(10, iArr3, iArr2);
        b.z(iArr2, iArr3, iArr2);
        b.h0(10, iArr2, iArr4);
        b.z(iArr4, iArr3, iArr4);
        b.a0(iArr4, iArr3);
        b.z(iArr3, iArr, iArr3);
        b.h0(95, iArr3, iArr3);
        b.a0(iArr3, iArr4);
        for (int i2 = 3; i2 >= 0; i2--) {
            if (iArr[i2] != iArr4[i2]) {
                return null;
            }
        }
        return new c(iArr3);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m o() {
        int[] iArr = new int[4];
        b.a0(this.f89608g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final org.bouncycastle.math.ec.m r(org.bouncycastle.math.ec.m mVar) {
        int[] iArr = new int[4];
        b.p0(this.f89608g, ((c) mVar).f89608g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return (this.f89608g[0] & 1) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        byte[] bArr = new byte[16];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = this.f89608g[i2];
            if (i3 != 0) {
                kotlin.jvm.internal.u.B(i3, bArr, (3 - i2) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public c(int[] iArr) {
        this.f89608g = iArr;
    }
}
