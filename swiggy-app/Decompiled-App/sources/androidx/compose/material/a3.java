package androidx.compose.material;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a3 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5426a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f5427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f5429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f5430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.x2 f5432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f5433i;

    public /* synthetic */ a3(int i2, Function2 function2, androidx.compose.runtime.internal.f fVar, Function2 function3, h2 h2Var, Function2 function4, androidx.compose.runtime.internal.f fVar2, i3 i3Var) {
        this.b = i2;
        this.f5427c = function2;
        this.f5428d = fVar;
        this.f5429e = function3;
        this.f5432h = h2Var;
        this.f5430f = function4;
        this.f5431g = fVar2;
        this.f5433i = i3Var;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0287  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i2;
        Object obj4;
        ArrayList arrayList;
        f1 f1Var;
        Object obj5;
        Integer numValueOf;
        int iIntValue;
        Object obj6;
        Object obj7;
        int i3;
        int iS;
        int iS2;
        int i4 = this.f5426a;
        int i5 = 1;
        Object obj8 = this.f5433i;
        androidx.compose.runtime.internal.f fVar = this.f5431g;
        androidx.compose.foundation.layout.x2 x2Var = this.f5432h;
        switch (i4) {
            case 0:
                g3 g3Var = (g3) obj8;
                androidx.compose.ui.layout.b2 b2Var = (androidx.compose.ui.layout.b2) obj;
                androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj2;
                float f2 = h3.b;
                int i6 = androidx.compose.ui.unit.b.i(bVar.f8722a);
                final int iH = androidx.compose.ui.unit.b.h(bVar.f8722a);
                long jB = androidx.compose.ui.unit.b.b(bVar.f8722a, 0, 0, 0, 0, 10);
                List listN = b2Var.n(ScaffoldLayoutContent.TopBar, this.f5427c);
                final ArrayList arrayList2 = new ArrayList(listN.size());
                int size = listN.size();
                for (int i7 = 0; i7 < size; i7++) {
                    arrayList2.add(((androidx.compose.ui.layout.y0) listN.get(i7)).R(jB));
                }
                if (arrayList2.isEmpty()) {
                    i2 = 1;
                    obj3 = null;
                } else {
                    obj3 = arrayList2.get(0);
                    int i8 = ((androidx.compose.ui.layout.t1) obj3).b;
                    int size2 = arrayList2.size() - 1;
                    if (1 <= size2) {
                        int i9 = 1;
                        while (true) {
                            Object obj9 = arrayList2.get(i9);
                            i2 = i5;
                            int i10 = ((androidx.compose.ui.layout.t1) obj9).b;
                            if (i8 < i10) {
                                i8 = i10;
                                obj3 = obj9;
                            }
                            if (i9 != size2) {
                                i9++;
                                i5 = i2;
                            }
                        }
                    } else {
                        i2 = 1;
                    }
                }
                androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj3;
                final int i11 = t1Var != null ? t1Var.b : 0;
                List listN2 = b2Var.n(ScaffoldLayoutContent.Snackbar, this.f5428d);
                ArrayList arrayList3 = new ArrayList(listN2.size());
                int i12 = 0;
                for (int size3 = listN2.size(); i12 < size3; size3 = size3) {
                    arrayList3.add(((androidx.compose.ui.layout.y0) listN2.get(i12)).R(androidx.compose.ui.unit.c.i((-x2Var.d(b2Var, b2Var.getLayoutDirection())) - x2Var.b(b2Var, b2Var.getLayoutDirection()), -x2Var.c(b2Var), jB)));
                    i12++;
                    listN2 = listN2;
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                    obj4 = null;
                } else {
                    obj4 = arrayList3.get(0);
                    int i13 = ((androidx.compose.ui.layout.t1) obj4).b;
                    int size4 = arrayList3.size() - 1;
                    if (i2 <= size4) {
                        int i14 = 1;
                        while (true) {
                            Object obj10 = arrayList3.get(i14);
                            arrayList = arrayList3;
                            int i15 = ((androidx.compose.ui.layout.t1) obj10).b;
                            if (i13 < i15) {
                                i13 = i15;
                                obj4 = obj10;
                            }
                            if (i14 != size4) {
                                i14++;
                                arrayList3 = arrayList;
                            }
                        }
                    } else {
                        arrayList = arrayList3;
                    }
                }
                androidx.compose.ui.layout.t1 t1Var2 = (androidx.compose.ui.layout.t1) obj4;
                int i16 = t1Var2 != null ? t1Var2.b : 0;
                List listN3 = b2Var.n(ScaffoldLayoutContent.Fab, this.f5429e);
                final ArrayList arrayList4 = new ArrayList(listN3.size());
                int size5 = listN3.size();
                int i17 = 0;
                while (i17 < size5) {
                    arrayList4.add(((androidx.compose.ui.layout.y0) listN3.get(i17)).R(androidx.compose.ui.unit.c.i((-x2Var.d(b2Var, b2Var.getLayoutDirection())) - x2Var.b(b2Var, b2Var.getLayoutDirection()), -x2Var.c(b2Var), jB)));
                    i17++;
                    i16 = i16;
                    listN3 = listN3;
                }
                int i18 = i16;
                if (arrayList4.isEmpty()) {
                    f1Var = null;
                } else {
                    if (arrayList4.isEmpty()) {
                        obj6 = null;
                    } else {
                        obj6 = arrayList4.get(0);
                        int i19 = ((androidx.compose.ui.layout.t1) obj6).f7711a;
                        int size6 = arrayList4.size() - 1;
                        if (1 <= size6) {
                            int i20 = 1;
                            while (true) {
                                Object obj11 = arrayList4.get(i20);
                                Object obj12 = obj6;
                                int i21 = ((androidx.compose.ui.layout.t1) obj11).f7711a;
                                if (i19 < i21) {
                                    i19 = i21;
                                    obj6 = obj11;
                                } else {
                                    obj6 = obj12;
                                }
                                if (i20 != size6) {
                                    i20++;
                                }
                            }
                        }
                    }
                    androidx.compose.ui.layout.t1 t1Var3 = (androidx.compose.ui.layout.t1) obj6;
                    int i22 = t1Var3 != null ? t1Var3.f7711a : 0;
                    if (arrayList4.isEmpty()) {
                        i3 = i22;
                        obj7 = null;
                    } else {
                        obj7 = arrayList4.get(0);
                        int i23 = ((androidx.compose.ui.layout.t1) obj7).b;
                        int size7 = arrayList4.size() - 1;
                        if (1 <= size7) {
                            int i24 = 1;
                            while (true) {
                                Object obj13 = arrayList4.get(i24);
                                i3 = i22;
                                int i25 = ((androidx.compose.ui.layout.t1) obj13).b;
                                if (i23 < i25) {
                                    i23 = i25;
                                    obj7 = obj13;
                                }
                                if (i24 != size7) {
                                    i24++;
                                    i22 = i3;
                                }
                            }
                        } else {
                            i3 = i22;
                        }
                    }
                    androidx.compose.ui.layout.t1 t1Var4 = (androidx.compose.ui.layout.t1) obj7;
                    int i26 = t1Var4 != null ? t1Var4.b : 0;
                    if (i3 == 0 || i26 == 0) {
                        f1Var = null;
                    } else {
                        int i27 = this.b;
                        if (i27 == 0) {
                            if (b2Var.getLayoutDirection() == LayoutDirection.Ltr) {
                                iS = b2Var.S(f2);
                            } else {
                                iS2 = b2Var.S(f2);
                                iS = (i6 - iS2) - i3;
                            }
                        } else if (i27 != 2) {
                            iS = (i6 - i3) / 2;
                        } else if (b2Var.getLayoutDirection() == LayoutDirection.Ltr) {
                            iS2 = b2Var.S(f2);
                            iS = (i6 - iS2) - i3;
                        } else {
                            iS = b2Var.S(f2);
                        }
                        f1Var = new f1(iS, i26, 0);
                    }
                }
                List listN4 = b2Var.n(ScaffoldLayoutContent.BottomBar, new androidx.compose.runtime.internal.f(new d(f1Var, this.f5430f), true, -502652347));
                final ArrayList arrayList5 = new ArrayList(listN4.size());
                int size8 = listN4.size();
                for (int i28 = 0; i28 < size8; i28++) {
                    arrayList5.add(((androidx.compose.ui.layout.y0) listN4.get(i28)).R(jB));
                }
                if (arrayList5.isEmpty()) {
                    obj5 = null;
                } else {
                    obj5 = arrayList5.get(0);
                    int i29 = ((androidx.compose.ui.layout.t1) obj5).b;
                    int size9 = arrayList5.size() - 1;
                    if (1 <= size9) {
                        int i30 = 1;
                        while (true) {
                            Object obj14 = arrayList5.get(i30);
                            Object obj15 = obj5;
                            int i31 = ((androidx.compose.ui.layout.t1) obj14).b;
                            if (i29 < i31) {
                                i29 = i31;
                                obj5 = obj14;
                            } else {
                                obj5 = obj15;
                            }
                            if (i30 != size9) {
                                i30++;
                            }
                        }
                    }
                }
                androidx.compose.ui.layout.t1 t1Var5 = (androidx.compose.ui.layout.t1) obj5;
                Integer numValueOf2 = t1Var5 != null ? Integer.valueOf(t1Var5.b) : null;
                if (f1Var != null) {
                    int i32 = f1Var.f5574c;
                    numValueOf = Integer.valueOf(numValueOf2 == null ? x2Var.c(b2Var) + b2Var.S(f2) + i32 : b2Var.S(f2) + numValueOf2.intValue() + i32);
                } else {
                    numValueOf = null;
                }
                if (i18 != 0) {
                    iIntValue = i18 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : x2Var.c(b2Var));
                } else {
                    iIntValue = 0;
                }
                androidx.compose.foundation.layout.j1 j1Var = new androidx.compose.foundation.layout.j1(x2Var, b2Var);
                final Integer num = numValueOf2;
                ((androidx.compose.runtime.w2) g3Var.f5609a).setValue(new androidx.compose.foundation.layout.c2(androidx.compose.foundation.layout.k.h(j1Var, b2Var.getLayoutDirection()), arrayList2.isEmpty() ? j1Var.d() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.foundation.layout.k.g(j1Var, b2Var.getLayoutDirection()), (arrayList5.isEmpty() || numValueOf2 == null) ? j1Var.a() : b2Var.n0(numValueOf2.intValue())));
                int i33 = iH - i11;
                List listN5 = b2Var.n(ScaffoldLayoutContent.MainContent, new androidx.compose.runtime.internal.f(new d(5, fVar, g3Var), true, -574531306));
                final ArrayList arrayList6 = new ArrayList(listN5.size());
                int size10 = listN5.size();
                int i34 = 0;
                while (i34 < size10) {
                    long j2 = jB;
                    arrayList6.add(((androidx.compose.ui.layout.y0) listN5.get(i34)).R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, i33, 7)));
                    i34++;
                    jB = j2;
                }
                final ArrayList arrayList7 = arrayList;
                final Integer num2 = numValueOf;
                final f1 f1Var2 = f1Var;
                final int i35 = iIntValue;
                return b2Var.c0(i6, iH, kotlin.collections.p0.c(), new Function1() { // from class: androidx.compose.material.c3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj16) {
                        int i36;
                        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj16;
                        ArrayList arrayList8 = arrayList6;
                        int size11 = arrayList8.size();
                        for (int i37 = 0; i37 < size11; i37++) {
                            s1Var.f((androidx.compose.ui.layout.t1) arrayList8.get(i37), 0, i11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                        ArrayList arrayList9 = arrayList2;
                        int size12 = arrayList9.size();
                        for (int i38 = 0; i38 < size12; i38++) {
                            s1Var.f((androidx.compose.ui.layout.t1) arrayList9.get(i38), 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                        ArrayList arrayList10 = arrayList7;
                        int size13 = arrayList10.size();
                        int i39 = 0;
                        while (true) {
                            i36 = iH;
                            if (i39 >= size13) {
                                break;
                            }
                            s1Var.f((androidx.compose.ui.layout.t1) arrayList10.get(i39), 0, i36 - i35, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            i39++;
                        }
                        ArrayList arrayList11 = arrayList5;
                        int size14 = arrayList11.size();
                        for (int i40 = 0; i40 < size14; i40++) {
                            androidx.compose.ui.layout.t1 t1Var6 = (androidx.compose.ui.layout.t1) arrayList11.get(i40);
                            Integer num3 = num;
                            s1Var.f(t1Var6, 0, i36 - (num3 != null ? num3.intValue() : 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                        ArrayList arrayList12 = arrayList4;
                        int size15 = arrayList12.size();
                        for (int i41 = 0; i41 < size15; i41++) {
                            androidx.compose.ui.layout.t1 t1Var7 = (androidx.compose.ui.layout.t1) arrayList12.get(i41);
                            f1 f1Var3 = f1Var2;
                            int i42 = f1Var3 != null ? f1Var3.b : 0;
                            Integer num4 = num2;
                            s1Var.f(t1Var7, i42, i36 - (num4 != null ? num4.intValue() : 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                        return Unit.f87273a;
                    }
                });
            default:
                h2 h2Var = (h2) x2Var;
                i3 i3Var = (i3) obj8;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    h3.c(this.b, this.f5427c, this.f5428d, androidx.compose.runtime.internal.g.d(545329543, new d(3, fVar, i3Var), i0Var), this.f5429e, h2Var, this.f5430f, i0Var, 24576);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a3(Function2 function2, androidx.compose.runtime.internal.f fVar, Function2 function3, int i2, androidx.compose.foundation.layout.x2 x2Var, g3 g3Var, Function2 function4, androidx.compose.runtime.internal.f fVar2) {
        this.f5427c = function2;
        this.f5428d = fVar;
        this.f5429e = function3;
        this.b = i2;
        this.f5432h = x2Var;
        this.f5433i = g3Var;
        this.f5430f = function4;
        this.f5431g = fVar2;
    }
}
