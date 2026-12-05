package com.google.common.collect;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends androidx.core.view.j1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f23086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23089f;

    public u0(int i2) {
        super(i2, 1);
        this.f23086c = null;
        this.f23087d = 0;
        this.f23088e = 0;
    }

    public static int m(int i2) {
        int iNumberOfLeadingZeros;
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i2 <= 0) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "x (", ") must be > 0"));
            return 0;
        }
        switch (com.google.common.math.b.f23110a[roundingMode.ordinal()]) {
            case 1:
                if (!((i2 > 0) & (((i2 + (-1)) & i2) == 0))) {
                    kotlinx.io.a.C("mode was UNNECESSARY, but rounding was necessary");
                    return 0;
                }
            case 2:
            case 3:
                iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i2);
                return iNumberOfLeadingZeros * 13;
            case 4:
            case 5:
                iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(i2 - 1);
                return iNumberOfLeadingZeros * 13;
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i2);
                iNumberOfLeadingZeros = ((~(~(((-1257966797) >>> iNumberOfLeadingZeros2) - i2))) >>> 31) + (31 - iNumberOfLeadingZeros2);
                return iNumberOfLeadingZeros * 13;
            default:
                kotlinx.io.a.a();
                return 0;
        }
    }

    public static Object[] n(Object[] objArr, int i2, int i3) {
        int i4;
        Object[] objArr2 = new Object[i2];
        int i5 = i2 - 1;
        for (int i6 = 0; i6 < i3; i6++) {
            Object obj = objArr[i6];
            Objects.requireNonNull(obj);
            int iJ0 = in.swiggy.android.feature.logout.a.j0(obj.hashCode());
            while (true) {
                i4 = iJ0 & i5;
                if (objArr2[i4] == null) {
                    break;
                }
                iJ0++;
            }
            objArr2[i4] = obj;
        }
        return objArr2;
    }

    @Override // androidx.core.view.j1
    public final androidx.core.view.j1 a(Object obj) {
        obj.getClass();
        if (this.f23086c != null) {
            return l(obj);
        }
        if (this.f9954a == 0) {
            b(obj);
            return this;
        }
        k(((Object[]) this.b).length);
        Object obj2 = ((Object[]) this.b)[0];
        this.f9954a--;
        return l(obj2).a(obj);
    }

    @Override // androidx.core.view.j1
    public final ImmutableSet c() {
        int i2 = this.f9954a;
        if (i2 == 0) {
            int i3 = ImmutableSet.b;
            return RegularImmutableSet.f23000i;
        }
        Object[] objArrCopyOf = (Object[]) this.b;
        if (i2 == 1) {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            int i4 = ImmutableSet.b;
            return new SingletonImmutableSet(obj);
        }
        if (i2 != objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i2);
        }
        int i5 = this.f23089f;
        Object[] objArr = this.f23086c;
        Objects.requireNonNull(objArr);
        return new RegularImmutableSet(i5, this.f23086c.length - 1, objArrCopyOf, objArr);
    }

    @Override // androidx.core.view.j1
    public final androidx.core.view.j1 d() {
        u0 u0Var = new u0(this);
        Object[] objArr = this.f23086c;
        u0Var.f23086c = objArr == null ? null : (Object[]) objArr.clone();
        u0Var.f23087d = this.f23087d;
        u0Var.f23088e = this.f23088e;
        u0Var.f23089f = this.f23089f;
        return u0Var;
    }

    @Override // androidx.core.view.j1
    public final androidx.core.view.j1 j() {
        if (this.f23086c != null) {
            int i2 = ImmutableSet.i(this.f9954a);
            if (i2 * 2 < this.f23086c.length) {
                this.f23086c = n((Object[]) this.b, i2, this.f9954a);
                this.f23087d = m(i2);
                this.f23088e = (int) (((double) i2) * 0.7d);
            }
            Object[] objArr = this.f23086c;
            int iM = m(objArr.length);
            int length = objArr.length - 1;
            int i3 = 0;
            int i4 = 0;
            while (i3 < objArr.length) {
                if (i3 != i4 || objArr[i3] != null) {
                    int i5 = i3 + iM;
                    for (int i6 = i5 - 1; i6 >= i4; i6--) {
                        if (objArr[i6 & length] == null) {
                            i4 = i5;
                            i3 = i6 + 1;
                        }
                    }
                    return new t0(this);
                }
                i4 = i3 + iM;
                if (objArr[(i4 - 1) & length] != null) {
                    i4 = i3 + 1;
                }
                i3 = i4;
            }
        }
        return this;
    }

    public final void k(int i2) {
        int length;
        Object[] objArr = this.f23086c;
        if (objArr == null) {
            length = ImmutableSet.i(i2);
            this.f23086c = new Object[length];
        } else {
            if (i2 <= this.f23088e || objArr.length >= 1073741824) {
                return;
            }
            length = objArr.length * 2;
            this.f23086c = n((Object[]) this.b, length, this.f9954a);
        }
        this.f23087d = m(length);
        this.f23088e = (int) (((double) length) * 0.7d);
    }

    public final androidx.core.view.j1 l(Object obj) {
        Objects.requireNonNull(this.f23086c);
        int iHashCode = obj.hashCode();
        int iJ0 = in.swiggy.android.feature.logout.a.j0(iHashCode);
        int length = this.f23086c.length - 1;
        for (int i2 = iJ0; i2 - iJ0 < this.f23087d; i2++) {
            int i3 = i2 & length;
            Object obj2 = this.f23086c[i3];
            if (obj2 == null) {
                b(obj);
                this.f23086c[i3] = obj;
                this.f23089f += iHashCode;
                k(this.f9954a);
                return this;
            }
            if (obj2.equals(obj)) {
                return this;
            }
        }
        t0 t0Var = new t0(this);
        t0Var.a(obj);
        return t0Var;
    }
}
