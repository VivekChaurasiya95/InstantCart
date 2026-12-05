package org.bouncycastle.math.ec.custom.djb;

import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import org.bouncycastle.math.ec.j;
import org.bouncycastle.math.ec.m;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f89575h = h.Y(c.f89574a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f89576i = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f89577g;

    public d(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f89575h) >= 0) {
            com.google.gson.internal.c.t("x value invalid for Curve25519FieldElement");
            throw null;
        }
        int[] iArrZ = h.z(bigInteger);
        while (true) {
            int[] iArr = c.f89574a;
            if (!h.G(iArrZ, iArr)) {
                this.f89577g = iArrZ;
                return;
            }
            h.W(iArr, iArrZ);
        }
    }

    @Override // org.bouncycastle.math.ec.m
    public final m a(m mVar) {
        int[] iArr = new int[8];
        h.i(this.f89577g, ((d) mVar).f89577g, iArr);
        if (h.G(iArr, c.f89574a)) {
            c.f(iArr);
        }
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m b() {
        int[] iArr = new int[8];
        in.swiggy.android.orderdetails.utils.b.B(8, this.f89577g, iArr);
        if (h.G(iArr, c.f89574a)) {
            c.f(iArr);
        }
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m d(m mVar) {
        int[] iArr = new int[8];
        in.swiggy.android.feature.egregiouscart.d.p(c.f89574a, ((d) mVar).f89577g, iArr);
        c.a(iArr, this.f89577g, iArr);
        return new d(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return h.x(this.f89577g, ((d) obj).f89577g);
        }
        return false;
    }

    @Override // org.bouncycastle.math.ec.m
    public final int f() {
        return f89575h.bitLength();
    }

    @Override // org.bouncycastle.math.ec.m
    public final m g() {
        int[] iArr = new int[8];
        in.swiggy.android.feature.egregiouscart.d.p(c.f89574a, this.f89577g, iArr);
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean h() {
        return h.J(this.f89577g);
    }

    public final int hashCode() {
        return n.w(8, this.f89577g) ^ f89575h.hashCode();
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean i() {
        return h.L(this.f89577g);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m j(m mVar) {
        int[] iArr = new int[8];
        c.a(this.f89577g, ((d) mVar).f89577g, iArr);
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m m() {
        int[] iArr = new int[8];
        int[] iArr2 = this.f89577g;
        int i2 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            i2 |= iArr2[i3];
        }
        int i4 = (((i2 >>> 1) | (i2 & 1)) - 1) >> 31;
        int[] iArr3 = c.f89574a;
        if (i4 != 0) {
            h.U(iArr3, iArr3, iArr);
        } else {
            h.U(iArr3, iArr2, iArr);
        }
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m n() {
        int[] iArr = this.f89577g;
        if (h.L(iArr) || h.J(iArr)) {
            return this;
        }
        int[] iArr2 = new int[8];
        c.d(iArr, iArr2);
        c.a(iArr2, iArr, iArr2);
        c.d(iArr2, iArr2);
        c.a(iArr2, iArr, iArr2);
        int[] iArr3 = new int[8];
        c.d(iArr2, iArr3);
        c.a(iArr3, iArr, iArr3);
        int[] iArr4 = new int[8];
        c.e(3, iArr3, iArr4);
        c.a(iArr4, iArr2, iArr4);
        c.e(4, iArr4, iArr2);
        c.a(iArr2, iArr3, iArr2);
        c.e(4, iArr2, iArr4);
        c.a(iArr4, iArr3, iArr4);
        c.e(15, iArr4, iArr3);
        c.a(iArr3, iArr4, iArr3);
        c.e(30, iArr3, iArr4);
        c.a(iArr4, iArr3, iArr4);
        c.e(60, iArr4, iArr3);
        c.a(iArr3, iArr4, iArr3);
        c.e(11, iArr3, iArr4);
        c.a(iArr4, iArr2, iArr4);
        c.e(120, iArr4, iArr2);
        c.a(iArr2, iArr3, iArr2);
        c.d(iArr2, iArr2);
        c.d(iArr2, iArr3);
        if (h.x(iArr, iArr3)) {
            return new d(iArr2);
        }
        c.a(iArr2, f89576i, iArr2);
        c.d(iArr2, iArr3);
        if (h.x(iArr, iArr3)) {
            return new d(iArr2);
        }
        return null;
    }

    @Override // org.bouncycastle.math.ec.m
    public final m o() {
        int[] iArr = new int[8];
        c.d(this.f89577g, iArr);
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final m r(m mVar) {
        int[] iArr = new int[8];
        c.g(this.f89577g, ((d) mVar).f89577g, iArr);
        return new d(iArr);
    }

    @Override // org.bouncycastle.math.ec.m
    public final boolean s() {
        return h.B(this.f89577g) == 1;
    }

    @Override // org.bouncycastle.math.ec.m
    public final BigInteger t() {
        return h.Y(this.f89577g);
    }

    public d(int[] iArr) {
        this.f89577g = iArr;
    }
}
