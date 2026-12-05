package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h5 implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5639a;
    public final androidx.compose.foundation.layout.a2 b;

    public h5(float f2, androidx.compose.foundation.layout.a2 a2Var) {
        this.f5639a = f2;
        this.b = a2Var;
    }

    public static int e(int i2, List list, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        List list2 = list;
        int size = list2.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj5 = list.get(i3);
            if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj5), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj5, Integer.valueOf(i2))).intValue();
                int size2 = list2.size();
                int i4 = 0;
                while (true) {
                    obj = null;
                    if (i4 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i4);
                    if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj2), "Label")) {
                        break;
                    }
                    i4++;
                }
                androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) obj2;
                int iIntValue2 = y0Var != null ? ((Number) function2.invoke(y0Var, Integer.valueOf(i2))).intValue() : 0;
                int size3 = list2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i5);
                    if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj3), "Trailing")) {
                        break;
                    }
                    i5++;
                }
                androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) obj3;
                int iIntValue3 = y0Var2 != null ? ((Number) function2.invoke(y0Var2, Integer.valueOf(i2))).intValue() : 0;
                int size4 = list2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i6);
                    if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj4), "Leading")) {
                        break;
                    }
                    i6++;
                }
                androidx.compose.ui.layout.y0 y0Var3 = (androidx.compose.ui.layout.y0) obj4;
                int iIntValue4 = y0Var3 != null ? ((Number) function2.invoke(y0Var3, Integer.valueOf(i2))).intValue() : 0;
                int size5 = list2.size();
                for (int i7 = 0; i7 < size5; i7++) {
                    Object obj6 = list.get(i7);
                    if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj6), "Hint")) {
                        obj = obj6;
                        break;
                    }
                }
                androidx.compose.ui.layout.y0 y0Var4 = (androidx.compose.ui.layout.y0) obj;
                return androidx.compose.ui.unit.c.g(Math.max(iIntValue, Math.max(iIntValue2, y0Var4 != null ? ((Number) function2.invoke(y0Var4, Integer.valueOf(i2))).intValue() : 0)) + iIntValue4 + iIntValue3, androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15));
            }
        }
        androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
        androidx.work.impl.model.p.e();
        return 0;
    }

    public final int c(androidx.compose.ui.layout.w wVar, List list, int i2, Function2 function2) {
        Object obj;
        Object obj2;
        int i3;
        int iIntValue;
        Object obj3;
        int iIntValue2;
        Object obj4;
        List list2 = list;
        int size = list2.size();
        int i4 = 0;
        while (true) {
            obj = null;
            if (i4 >= size) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj2), "Leading")) {
                break;
            }
            i4++;
        }
        androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) obj2;
        if (y0Var != null) {
            int iO = y0Var.O(Integer.MAX_VALUE);
            if (i2 == Integer.MAX_VALUE) {
                i3 = i2;
            } else {
                i3 = i2 - iO;
                if (i3 < 0) {
                    i3 = 0;
                }
            }
            iIntValue = ((Number) function2.invoke(y0Var, Integer.valueOf(i2))).intValue();
        } else {
            i3 = i2;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i5);
            if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj3), "Trailing")) {
                break;
            }
            i5++;
        }
        androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) obj3;
        if (y0Var2 != null) {
            int iO2 = y0Var2.O(Integer.MAX_VALUE);
            if (i3 != Integer.MAX_VALUE && (i3 = i3 - iO2) < 0) {
                i3 = 0;
            }
            iIntValue2 = ((Number) function2.invoke(y0Var2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i6);
            if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj4), "Label")) {
                break;
            }
            i6++;
        }
        Object obj5 = (androidx.compose.ui.layout.y0) obj4;
        int iIntValue3 = obj5 != null ? ((Number) function2.invoke(obj5, Integer.valueOf(i3))).intValue() : 0;
        int size4 = list2.size();
        for (int i7 = 0; i7 < size4; i7++) {
            Object obj6 = list.get(i7);
            if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj6), "TextField")) {
                int iIntValue4 = ((Number) function2.invoke(obj6, Integer.valueOf(i3))).intValue();
                int size5 = list2.size();
                for (int i8 = 0; i8 < size5; i8++) {
                    Object obj7 = list.get(i8);
                    if (Intrinsics.e(l.o((androidx.compose.ui.layout.y0) obj7), "Hint")) {
                        obj = obj7;
                        break;
                    }
                }
                Object obj8 = (androidx.compose.ui.layout.y0) obj;
                return f0.q(iIntValue4, iIntValue3 > 0, iIntValue3, iIntValue, iIntValue2, obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(i3))).intValue() : 0, androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15), wVar.l0(), this.b);
            }
        }
        androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
        androidx.work.impl.model.p.e();
        return 0;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return c(wVar, list, i2, new e0(14));
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return e(i2, list, new e0(12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.layout.t1] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.compose.ui.layout.t1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.ui.layout.t1] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [androidx.compose.ui.layout.t1] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.layout.t1] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(final androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        Object obj;
        androidx.compose.ui.layout.a1 a1Var;
        Object obj2;
        int i2;
        ?? R;
        int i3;
        Object obj3;
        int iG0;
        Object obj4;
        final h5 h5Var = this;
        List list2 = list;
        androidx.compose.foundation.layout.a2 a2Var = h5Var.b;
        final int iS = b1Var.S(a2Var.d());
        int iS2 = b1Var.S(a2Var.a());
        final int iS3 = b1Var.S(2.0f);
        long jB = androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10);
        List list3 = list2;
        int size = list3.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i4);
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj), "Leading")) {
                break;
            }
            i4++;
        }
        androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) obj;
        final androidx.compose.ui.layout.t1 t1VarR = y0Var != null ? y0Var.R(jB) : null;
        int i5 = t1VarR != null ? t1VarR.f7711a : 0;
        int size2 = list3.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                a1Var = null;
                obj2 = null;
                break;
            }
            obj2 = list2.get(i6);
            a1Var = null;
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) obj2;
        if (y0Var2 != null) {
            i2 = 0;
            R = y0Var2.R(androidx.compose.ui.unit.c.i(-i5, 0, jB));
        } else {
            i2 = 0;
            R = a1Var;
        }
        int i7 = -iS2;
        int i8 = -((R != 0 ? R.f7711a : i2) + i5);
        long jI = androidx.compose.ui.unit.c.i(i8, i7, jB);
        int size3 = list3.size();
        int i9 = i2;
        while (true) {
            if (i9 >= size3) {
                i3 = iS2;
                obj3 = a1Var;
                break;
            }
            obj3 = list2.get(i9);
            i3 = iS2;
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj3), "Label")) {
                break;
            }
            i9++;
            iS2 = i3;
        }
        androidx.compose.ui.layout.y0 y0Var3 = (androidx.compose.ui.layout.y0) obj3;
        final ?? R2 = y0Var3 != null ? y0Var3.R(jI) : a1Var;
        if (R2 != 0) {
            iG0 = R2.g0(androidx.compose.ui.layout.b.b);
            if (iG0 == Integer.MIN_VALUE) {
                iG0 = R2.b;
            }
        } else {
            iG0 = 0;
        }
        final int iMax = Math.max(iG0, iS);
        int i10 = iG0;
        long jI2 = androidx.compose.ui.unit.c.i(i8, R2 != 0 ? (i7 - iS3) - iMax : (-iS) - i3, androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 11));
        int size4 = list3.size();
        int i11 = 0;
        ?? r3 = R;
        while (i11 < size4) {
            androidx.compose.ui.layout.y0 y0Var4 = (androidx.compose.ui.layout.y0) list2.get(i11);
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e(y0Var4), "TextField")) {
                final androidx.compose.ui.layout.t1 t1VarR2 = y0Var4.R(jI2);
                long jB2 = androidx.compose.ui.unit.b.b(jI2, 0, 0, 0, 0, 14);
                int size5 = list2.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size5) {
                        obj4 = a1Var;
                        break;
                    }
                    obj4 = list2.get(i12);
                    if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj4), "Hint")) {
                        break;
                    }
                    i12++;
                    list2 = list;
                }
                androidx.compose.ui.layout.y0 y0Var5 = (androidx.compose.ui.layout.y0) obj4;
                final ?? R3 = y0Var5 != null ? y0Var5.R(jB2) : a1Var;
                final int iG = androidx.compose.ui.unit.c.g(Math.max(t1VarR2.f7711a, Math.max(R2 != 0 ? R2.f7711a : 0, R3 != 0 ? R3.f7711a : 0)) + (t1VarR != null ? t1VarR.f7711a : 0) + (r3 != 0 ? r3.f7711a : 0), j2);
                final int iQ = f0.q(t1VarR2.b, R2 != 0, iMax, t1VarR != null ? t1VarR.b : 0, r3 != 0 ? r3.b : 0, R3 != 0 ? R3.b : 0, j2, b1Var.l0(), h5Var.b);
                final int i13 = i10;
                final ?? r9 = r3;
                return b1Var.c0(iG, iQ, kotlin.collections.p0.c(), new Function1() { // from class: androidx.compose.material.g5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj5;
                        androidx.compose.ui.layout.t1 t1Var = R2;
                        int i14 = iG;
                        int i15 = iQ;
                        androidx.compose.ui.layout.t1 t1Var2 = t1VarR2;
                        androidx.compose.ui.layout.t1 t1Var3 = R3;
                        androidx.compose.ui.layout.t1 t1Var4 = t1VarR;
                        androidx.compose.ui.layout.t1 t1Var5 = r9;
                        h5 h5Var2 = h5Var;
                        androidx.compose.ui.layout.b1 b1Var2 = b1Var;
                        if (t1Var != null) {
                            int i16 = iS - i13;
                            if (i16 < 0) {
                                i16 = 0;
                            }
                            int i17 = iMax + iS3;
                            float f2 = h5Var2.f5639a;
                            float fL0 = b1Var2.l0();
                            if (t1Var4 != null) {
                                androidx.compose.ui.layout.s1.k(s1Var, t1Var4, 0, Math.round(((i15 - t1Var4.b) / 2.0f) * 1.0f));
                            }
                            if (t1Var5 != null) {
                                androidx.compose.ui.layout.s1.k(s1Var, t1Var5, i14 - t1Var5.f7711a, Math.round(((i15 - t1Var5.b) / 2.0f) * 1.0f));
                            }
                            int iB = kotlin.math.c.b(16.0f * fL0);
                            androidx.compose.ui.layout.s1.k(s1Var, t1Var, t1Var4 != null ? t1Var4.f7711a : 0, iB - kotlin.math.c.b((iB - i16) * f2));
                            androidx.compose.ui.layout.s1.k(s1Var, t1Var2, t1Var4 != null ? t1Var4.f7711a : 0, i17);
                            if (t1Var3 != null) {
                                androidx.compose.ui.layout.s1.k(s1Var, t1Var3, t1Var4 != null ? t1Var4.f7711a : 0, i17);
                            }
                        } else {
                            int iB2 = kotlin.math.c.b(h5Var2.b.d() * b1Var2.l0());
                            if (t1Var4 != null) {
                                androidx.compose.ui.layout.s1.k(s1Var, t1Var4, 0, Math.round(((i15 - t1Var4.b) / 2.0f) * 1.0f));
                            }
                            if (t1Var5 != null) {
                                androidx.compose.ui.layout.s1.k(s1Var, t1Var5, i14 - t1Var5.f7711a, Math.round(((i15 - t1Var5.b) / 2.0f) * 1.0f));
                            }
                            androidx.compose.ui.layout.s1.k(s1Var, t1Var2, t1Var4 != null ? t1Var4.f7711a : 0, iB2);
                            if (t1Var3 != null) {
                                androidx.compose.ui.layout.s1.k(s1Var, t1Var3, t1Var4 != null ? t1Var4.f7711a : 0, iB2);
                            }
                        }
                        return Unit.f87273a;
                    }
                });
            }
            i11++;
            i10 = i10;
            r3 = r3;
            h5Var = this;
            list2 = list;
        }
        androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
        androidx.work.impl.model.p.e();
        return a1Var;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return c(wVar, list, i2, new e0(13));
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return e(i2, list, new e0(15));
    }
}
