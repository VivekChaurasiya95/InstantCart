package org.bouncycastle.math.ec.custom.gm;

import in.swiggy.android.feature.egregiouscart.d;
import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import org.bouncycastle.math.ec.j;
import org.bouncycastle.math.ec.m;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89582h = new BigInteger(1, org.bouncycastle.util.encoders.a.c("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f89583g;

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89582h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for SM2P256V1FieldElement");
            throw null;
        }
        int[] iArrZ = h.z(bigInteger);
        if ((iArrZ[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = b.f89581a;
            if (h.G(iArrZ, iArr)) {
                h.W(iArr, iArrZ);
            }
        }
        this.f89583g = iArrZ;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m a(m mVar) {
        int[] iArr = new int[8];
        b.a(this.f89583g, ((c) mVar).f89583g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m b() {
        int[] iArr = new int[8];
        if (in.swiggy.android.orderdetails.utils.b.B(8, this.f89583g, iArr) != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && h.G(iArr, b.f89581a))) {
            b.b(iArr);
        }
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m d(m mVar) {
        int[] iArr = new int[8];
        d.p(b.f89581a, ((c) mVar).f89583g, iArr);
        b.c(iArr, this.f89583g, iArr);
        return new c(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return h.x(this.f89583g, ((c) obj).f89583g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89582h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final m g() {
        int[] iArr = new int[8];
        d.p(b.f89581a, this.f89583g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return h.J(this.f89583g);
    }

    public final int hashCode() {
        return n.w(8, this.f89583g) ^ f89582h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return h.L(this.f89583g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m j(m mVar) {
        int[] iArr = new int[8];
        b.c(this.f89583g, ((c) mVar).f89583g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m m() {
        int[] iArr;
        int[] iArr2 = new int[8];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            iArr = this.f89583g;
            if (i2 >= 8) {
                break;
            }
            i3 |= iArr[i2];
            i2++;
        }
        int i4 = (((i3 >>> 1) | (i3 & 1)) - 1) >> 31;
        int[] iArr3 = b.f89581a;
        if (i4 != 0) {
            h.U(iArr3, iArr3, iArr2);
        } else {
            h.U(iArr3, iArr, iArr2);
        }
        return new c(iArr2);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m n() {
        int[] iArr = this.f89583g;
        if (h.L(iArr) || h.J(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        b.f(iArr, iArr2);
        b.c(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        b.g(2, iArr2, iArr3);
        b.c(iArr3, iArr2, iArr3);
        int[] iArr4 = new int[8];
        b.g(2, iArr3, iArr4);
        b.c(iArr4, iArr2, iArr4);
        b.g(6, iArr4, iArr2);
        b.c(iArr2, iArr4, iArr2);
        int[] iArr5 = new int[8];
        b.g(12, iArr2, iArr5);
        b.c(iArr5, iArr2, iArr5);
        b.g(6, iArr5, iArr2);
        b.c(iArr2, iArr4, iArr2);
        b.f(iArr2, iArr4);
        b.c(iArr4, iArr, iArr4);
        b.g(31, iArr4, iArr5);
        b.c(iArr5, iArr4, iArr2);
        b.g(32, iArr5, iArr5);
        b.c(iArr5, iArr2, iArr5);
        b.g(62, iArr5, iArr5);
        b.c(iArr5, iArr2, iArr5);
        b.g(4, iArr5, iArr5);
        b.c(iArr5, iArr3, iArr5);
        b.g(32, iArr5, iArr5);
        b.c(iArr5, iArr, iArr5);
        b.g(62, iArr5, iArr5);
        b.f(iArr5, iArr3);
        if (h.x(iArr, iArr3)) {
            return new c(iArr5);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m o() {
        int[] iArr = new int[8];
        b.f(this.f89583g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m r(m mVar) {
        int[] iArr = new int[8];
        b.h(this.f89583g, ((c) mVar).f89583g, iArr);
        return new c(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return h.B(this.f89583g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return h.Y(this.f89583g);
    }

    public c(int[] iArr) {
        this.f89583g = iArr;
    }
}
