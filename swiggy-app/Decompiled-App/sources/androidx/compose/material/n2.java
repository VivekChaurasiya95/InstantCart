package androidx.compose.material;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n2 implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f5779a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.layout.a2 f5780c;

    public n2(Function1 function1, float f2, androidx.compose.foundation.layout.a2 a2Var) {
        this.f5779a = function1;
        this.b = f2;
        this.f5780c = a2Var;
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
        int iIntValue3 = obj5 != null ? ((Number) function2.invoke(obj5, Integer.valueOf(in.swiggy.android.widget.list.expandable.cta.di.a.I(this.b, i3, i2)))).intValue() : 0;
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
                return m2.c(iIntValue, iIntValue2, iIntValue4, iIntValue3, obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(i3))).intValue() : 0, this.b, androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15), wVar.l0(), this.f5780c);
            }
        }
        androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
        androidx.work.impl.model.p.e();
        return 0;
    }

    public final int e(androidx.compose.ui.layout.w wVar, List list, int i2, Function2 function2) {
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
                return m2.d(iIntValue4, iIntValue3, iIntValue, iIntValue2, y0Var4 != null ? ((Number) function2.invoke(y0Var4, Integer.valueOf(i2))).intValue() : 0, this.b, androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15), wVar.l0(), this.f5780c);
            }
        }
        androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
        androidx.work.impl.model.p.e();
        return 0;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return c(wVar, list, i2, new e0(11));
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return e(wVar, list, i2, new e0(9));
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        Object obj;
        Object obj2;
        Object obj3;
        long jFloatToRawIntBits;
        List list2;
        String str;
        Object obj4;
        n2 n2Var = this;
        androidx.compose.foundation.layout.a2 a2Var = n2Var.f5780c;
        int iS = b1Var.S(a2Var.a());
        long jB = androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10);
        List list3 = list;
        int size = list3.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj), "Leading")) {
                break;
            }
            i2++;
        }
        androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) obj;
        androidx.compose.ui.layout.t1 t1VarR = y0Var != null ? y0Var.R(jB) : null;
        int i3 = t1VarR != null ? t1VarR.f7711a : 0;
        int size2 = list3.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i4);
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj2), "Trailing")) {
                break;
            }
            i4++;
        }
        androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) obj2;
        androidx.compose.ui.layout.t1 t1VarR2 = y0Var2 != null ? y0Var2.R(androidx.compose.ui.unit.c.i(-i3, 0, jB)) : null;
        int i5 = i3 + (t1VarR2 != null ? t1VarR2.f7711a : 0);
        int iS2 = b1Var.S(a2Var.c(b1Var.getLayoutDirection())) + b1Var.S(a2Var.b(b1Var.getLayoutDirection()));
        int i6 = -i5;
        int i7 = -iS;
        long jI = androidx.compose.ui.unit.c.i(in.swiggy.android.widget.list.expandable.cta.di.a.I(n2Var.b, i6 - iS2, -iS2), i7, jB);
        int size3 = list3.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i8);
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj3), "Label")) {
                break;
            }
            i8++;
        }
        androidx.compose.ui.layout.y0 y0Var3 = (androidx.compose.ui.layout.y0) obj3;
        androidx.compose.ui.layout.t1 t1VarR3 = y0Var3 != null ? y0Var3.R(jI) : null;
        if (t1VarR3 != null) {
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(t1VarR3.f7711a)) << 32) | (((long) Float.floatToRawIntBits(t1VarR3.b)) & 4294967295L);
        } else {
            jFloatToRawIntBits = 0;
        }
        n2Var.f5779a.invoke(new androidx.compose.ui.geometry.e(jFloatToRawIntBits));
        long jB2 = androidx.compose.ui.unit.b.b(androidx.compose.ui.unit.c.i(i6, i7 - Math.max((t1VarR3 != null ? t1VarR3.b : 0) / 2, b1Var.S(a2Var.d())), j2), 0, 0, 0, 0, 11);
        int size4 = list3.size();
        int i9 = 0;
        while (true) {
            String str2 = "Collection contains no element matching the predicate.";
            if (i9 >= size4) {
                androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
                androidx.work.impl.model.p.e();
                return null;
            }
            androidx.compose.ui.layout.y0 y0Var4 = (androidx.compose.ui.layout.y0) list.get(i9);
            if (Intrinsics.e(androidx.compose.ui.layout.f0.e(y0Var4), "TextField")) {
                androidx.compose.ui.layout.t1 t1VarR4 = y0Var4.R(jB2);
                long jB3 = androidx.compose.ui.unit.b.b(jB2, 0, 0, 0, 0, 14);
                List list4 = list;
                int size5 = list4.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size5) {
                        list2 = list4;
                        str = str2;
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i10);
                    list2 = list4;
                    str = str2;
                    if (Intrinsics.e(androidx.compose.ui.layout.f0.e((androidx.compose.ui.layout.y0) obj4), "Hint")) {
                        break;
                    }
                    i10++;
                    list4 = list2;
                    str2 = str;
                }
                androidx.compose.ui.layout.y0 y0Var5 = (androidx.compose.ui.layout.y0) obj4;
                androidx.compose.ui.layout.t1 t1VarR5 = y0Var5 != null ? y0Var5.R(jB3) : null;
                int i11 = t1VarR != null ? t1VarR.f7711a : 0;
                int i12 = t1VarR2 != null ? t1VarR2.f7711a : 0;
                androidx.compose.ui.layout.t1 t1Var = t1VarR2;
                int iD = m2.d(i11, i12, t1VarR4.f7711a, t1VarR3 != null ? t1VarR3.f7711a : 0, t1VarR5 != null ? t1VarR5.f7711a : 0, n2Var.b, j2, b1Var.l0(), n2Var.f5780c);
                int iC = m2.c(t1VarR != null ? t1VarR.b : 0, t1Var != null ? t1Var.b : 0, t1VarR4.b, t1VarR3 != null ? t1VarR3.b : 0, t1VarR5 != null ? t1VarR5.b : 0, n2Var.b, j2, b1Var.l0(), n2Var.f5780c);
                int size6 = list2.size();
                int i13 = 0;
                while (i13 < size6) {
                    androidx.compose.ui.layout.y0 y0Var6 = (androidx.compose.ui.layout.y0) list.get(i13);
                    if (Intrinsics.e(androidx.compose.ui.layout.f0.e(y0Var6), "border")) {
                        return b1Var.c0(iD, iC, kotlin.collections.p0.c(), new r4(iC, iD, t1VarR, t1Var, t1VarR4, t1VarR3, t1VarR5, y0Var6.R(androidx.compose.ui.unit.c.a(iD != Integer.MAX_VALUE ? iD : 0, iD, iC != Integer.MAX_VALUE ? iC : 0, iC)), n2Var, b1Var));
                    }
                    i13++;
                    t1VarR = t1VarR;
                    t1VarR3 = t1VarR3;
                    t1VarR5 = t1VarR5;
                    t1Var = t1Var;
                    n2Var = this;
                }
                androidx.compose.ui.util.a.c(str);
                androidx.work.impl.model.p.e();
                return null;
            }
            i9++;
            n2Var = this;
            t1VarR = t1VarR;
            t1VarR3 = t1VarR3;
        }
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return c(wVar, list, i2, new e0(8));
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return e(wVar, list, i2, new e0(10));
    }
}
