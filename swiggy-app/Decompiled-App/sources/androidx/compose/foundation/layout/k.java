package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f3586a = new f(1);
    public static final f b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f3587c = new d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f3588d = new d(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f3589e = new e(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f3590f = new e(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f3591g = new e(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f3592h = new e(1);

    public static final c2 a() {
        return new c2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public static c2 b(float f2, int i2) {
        int i3 = i2 & 1;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (i3 != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) == 0) {
            f3 = 20.0f;
        }
        return new c2(f2, f3, f2, f3);
    }

    public static c2 c(float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f5 = 0.0f;
        }
        return new c2(f2, f3, f4, f5);
    }

    public static final androidx.compose.ui.q d(androidx.compose.ui.q qVar, float f2, float f3, float f4, float f5) {
        return qVar.then(new y1(f2, f3, f4, f5, false, new androidx.activity.m0(f2, f3, f4, f5)));
    }

    public static final float g(a2 a2Var, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? a2Var.c(layoutDirection) : a2Var.b(layoutDirection);
    }

    public static final float h(a2 a2Var, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? a2Var.b(layoutDirection) : a2Var.c(layoutDirection);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    public static final androidx.compose.ui.layout.a1 i(e2 e2Var, int i2, int i3, int i4, int i5, int i6, androidx.compose.ui.layout.b1 b1Var, List list, androidx.compose.ui.layout.t1[] t1VarArr, int i7, int i8, int[] iArr, int i9) {
        int i10;
        int i11;
        float f2;
        boolean z;
        int iMax;
        int i12;
        int i13;
        int i14;
        int i15;
        List list2 = list;
        long j2 = i6;
        int i16 = i8 - i7;
        int[] iArr2 = new int[i16];
        int i17 = i7;
        int iMax2 = 0;
        int i18 = 0;
        boolean z2 = false;
        int i19 = 0;
        int iMin = 0;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (i17 < i8) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list2.get(i17);
            long j3 = j2;
            f2 f2VarC = n1.c(y0Var);
            float fD = n1.d(f2VarC);
            if (z2) {
                z2 = true;
            } else {
                k kVar = f2VarC != null ? f2VarC.f3568c : null;
                if (kVar != null ? kVar instanceof e0 : false) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f3 += fD;
                i18++;
                i13 = i17;
            } else {
                int i20 = i4 - i19;
                androidx.compose.ui.layout.t1 t1VarR = t1VarArr[i17];
                if (t1VarR == null) {
                    if (i4 == Integer.MAX_VALUE) {
                        i13 = i17;
                        i14 = i18;
                        i15 = Integer.MAX_VALUE;
                    } else {
                        i13 = i17;
                        i14 = i18;
                        i15 = i20 < 0 ? 0 : i20;
                    }
                    t1VarR = y0Var.R(e2Var.e(0, i15, i5, false));
                } else {
                    i13 = i17;
                    i14 = i18;
                }
                int iG = e2Var.g(t1VarR);
                int i21 = e2Var.i(t1VarR);
                iArr2[i13 - i7] = iG;
                int i22 = i20 - iG;
                if (i22 < 0) {
                    i22 = 0;
                }
                iMin = Math.min(i6, i22);
                i19 += iG + iMin;
                iMax2 = Math.max(iMax2, i21);
                t1VarArr[i13] = t1VarR;
                i18 = i14;
            }
            i17 = i13 + 1;
            j2 = j3;
        }
        long j4 = j2;
        int i23 = i18;
        boolean z3 = true;
        if (i23 == 0) {
            i19 -= iMin;
            i10 = 0;
        } else {
            long j5 = ((long) (i23 - 1)) * j4;
            long jRound = ((long) ((i4 != Integer.MAX_VALUE ? i4 : i2) - i19)) - j5;
            if (jRound < 0) {
                jRound = 0;
            }
            float f4 = jRound / f3;
            int i24 = i7;
            while (i24 < i8) {
                jRound -= (long) Math.round(n1.d(n1.c((androidx.compose.ui.layout.y0) list2.get(i24))) * f4);
                i24++;
                j5 = j5;
            }
            long j6 = j5;
            int i25 = i7;
            int i26 = 0;
            while (i25 < i8) {
                if (t1VarArr[i25] == null) {
                    androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list2.get(i25);
                    f2 f2VarC2 = n1.c(y0Var2);
                    float fD2 = n1.d(f2VarC2);
                    if (!(fD2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? z3 : false)) {
                        androidx.compose.foundation.layout.internal.a.b("All weights <= 0 should have placeables");
                    }
                    i11 = i25;
                    int iSignum = Long.signum(jRound);
                    f2 = f4;
                    jRound -= (long) iSignum;
                    int iMax3 = Math.max(0, Math.round(f2 * fD2) + iSignum);
                    z = z3;
                    androidx.compose.ui.layout.t1 t1VarR2 = y0Var2.R(e2Var.e((!(f2VarC2 != null ? f2VarC2.b : z3) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3, iMax3, i5, z));
                    int iG2 = e2Var.g(t1VarR2);
                    int i27 = e2Var.i(t1VarR2);
                    iArr2[i11 - i7] = iG2;
                    i26 += iG2;
                    int iMax4 = Math.max(iMax2, i27);
                    t1VarArr[i11] = t1VarR2;
                    iMax2 = iMax4;
                } else {
                    i11 = i25;
                    f2 = f4;
                    z = z3;
                }
                list2 = list;
                z3 = z;
                i25 = i11 + 1;
                f4 = f2;
            }
            i10 = (int) (((long) i26) + j6);
            int i28 = i4 - i19;
            if (i10 < 0) {
                i10 = 0;
            }
            if (i10 > i28) {
                i10 = i28;
            }
        }
        if (z2) {
            int iMax5 = 0;
            iMax = 0;
            for (int i29 = i7; i29 < i8; i29++) {
                androidx.compose.ui.layout.t1 t1Var = t1VarArr[i29];
                t1Var.getClass();
                Object objM = t1Var.m();
                f2 f2Var = objM instanceof f2 ? (f2) objM : null;
                k kVar2 = f2Var != null ? f2Var.f3568c : null;
                Integer numF = kVar2 != null ? kVar2.f(t1Var) : null;
                if (numF != null) {
                    int iIntValue = numF.intValue();
                    int i30 = e2Var.i(t1Var);
                    iMax5 = Math.max(iMax5, iIntValue != Integer.MIN_VALUE ? numF.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = i30;
                    }
                    iMax = Math.max(iMax, i30 - iIntValue);
                }
            }
            i12 = iMax5;
        } else {
            iMax = 0;
            i12 = 0;
        }
        int i31 = i19 + i10;
        int iMax6 = Math.max(i31 < 0 ? 0 : i31, i2);
        int iMax7 = Math.max(iMax2, Math.max(i3, iMax + i12));
        int[] iArr3 = new int[i16];
        e2Var.c(iMax6, iArr2, iArr3, b1Var);
        return e2Var.f(t1VarArr, b1Var, i12, iArr3, iMax6, iMax7, iArr, i9, i7, i8);
    }

    public static final androidx.compose.ui.q j(androidx.compose.ui.q qVar, a2 a2Var) {
        return qVar.then(new b2(a2Var, new androidx.activity.m0(a2Var)));
    }

    public static final androidx.compose.ui.q k(androidx.compose.ui.q qVar, float f2) {
        return qVar.then(new y1(f2, f2, f2, f2, true, new androidx.activity.m0(f2)));
    }

    public static final androidx.compose.ui.q l(androidx.compose.ui.q qVar, float f2, float f3) {
        return qVar.then(new y1(f2, f3, f2, f3, true, new androidx.activity.n0(26)));
    }

    public static androidx.compose.ui.q m(float f2, float f3, int i2, androidx.compose.ui.q qVar) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return l(qVar, f2, f3);
    }

    public static final androidx.compose.ui.q n(androidx.compose.ui.q qVar, float f2, float f3, float f4, float f5) {
        return qVar.then(new y1(f2, f3, f4, f5, true, new androidx.activity.n0(25)));
    }

    public static androidx.compose.ui.q o(androidx.compose.ui.q qVar, float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f5 = 0.0f;
        }
        return n(qVar, f2, f3, f4, f5);
    }

    public static void p(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public static void q(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = iArr.length == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : (i2 - i4) / iArr.length;
        float f2 = length / 2.0f;
        if (!z) {
            int length2 = iArr.length;
            int i6 = 0;
            while (i3 < length2) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7 + length;
                i3++;
                i6++;
            }
            return;
        }
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i8 = iArr[length3];
            iArr2[length3] = Math.round(f2);
            f2 += i8 + length;
        }
    }

    public static void r(int i2, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float fMax = (i2 - i4) / Math.max(iArr.length - 1, 1);
        float f2 = (z && iArr.length == 1) ? fMax : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                iArr2[length] = Math.round(f2);
                f2 += i6 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i7 = 0;
        while (i3 < length2) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f2);
            f2 += i8 + fMax;
            i3++;
            i7++;
        }
    }

    public static void s(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = (i2 - i4) / (iArr.length + 1);
        if (z) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    public abstract int e(int i2, int i3, LayoutDirection layoutDirection, androidx.compose.ui.layout.t1 t1Var, int i4);

    public Integer f(androidx.compose.ui.layout.t1 t1Var) {
        return null;
    }
}
