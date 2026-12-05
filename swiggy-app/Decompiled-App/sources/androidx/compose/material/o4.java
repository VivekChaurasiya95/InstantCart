package androidx.compose.material;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5803a;
    public final /* synthetic */ androidx.compose.runtime.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5805d;

    public /* synthetic */ o4(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.internal.f fVar3, int i2) {
        this.f5803a = i2;
        this.b = fVar;
        this.f5804c = fVar2;
        this.f5805d = fVar3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        int i2 = this.f5803a;
        int i3 = 1;
        androidx.compose.runtime.internal.f fVar = this.b;
        int i4 = 0;
        switch (i2) {
            case 0:
                final androidx.compose.ui.layout.b2 b2Var = (androidx.compose.ui.layout.b2) obj;
                final androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj2;
                final int i5 = androidx.compose.ui.unit.b.i(bVar.f8722a);
                List listN = b2Var.n(TabSlots.Tabs, fVar);
                int size = listN.size();
                final int i6 = i5 / size;
                final ArrayList arrayList = new ArrayList(listN.size());
                int size2 = listN.size();
                int i7 = 0;
                while (i7 < size2) {
                    arrayList.add(((androidx.compose.ui.layout.y0) listN.get(i7)).R(androidx.compose.ui.unit.b.b(bVar.f8722a, i6, i6, 0, 0, 12)));
                    i7++;
                    i3 = i3;
                }
                int i8 = i3;
                if (arrayList.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList.get(0);
                    int i9 = ((androidx.compose.ui.layout.t1) obj3).b;
                    int size3 = arrayList.size() - 1;
                    if (i8 <= size3) {
                        Object obj4 = obj3;
                        int i10 = i8;
                        int i11 = i9;
                        while (true) {
                            Object obj5 = arrayList.get(i10);
                            int i12 = ((androidx.compose.ui.layout.t1) obj5).b;
                            if (i11 < i12) {
                                obj4 = obj5;
                                i11 = i12;
                            }
                            if (i10 != size3) {
                                i10++;
                            } else {
                                obj3 = obj4;
                            }
                        }
                    }
                }
                androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj3;
                int i13 = t1Var != null ? t1Var.b : 0;
                final ArrayList arrayList2 = new ArrayList(size);
                while (i4 < size) {
                    arrayList2.add(new k4(b2Var.n0(i6) * i4, b2Var.n0(i6)));
                    i4++;
                }
                final androidx.compose.runtime.internal.f fVar2 = this.f5804c;
                final androidx.compose.runtime.internal.f fVar3 = this.f5805d;
                final int i14 = i13;
                return b2Var.c0(i5, i14, kotlin.collections.p0.c(), new Function1() { // from class: androidx.compose.material.q4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i15;
                        androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj6;
                        ArrayList arrayList3 = arrayList;
                        int size4 = arrayList3.size();
                        for (int i16 = 0; i16 < size4; i16++) {
                            androidx.compose.ui.layout.s1.k(s1Var, (androidx.compose.ui.layout.t1) arrayList3.get(i16), i6 * i16, 0);
                        }
                        TabSlots tabSlots = TabSlots.Divider;
                        androidx.compose.ui.layout.b2 b2Var2 = b2Var;
                        List listN2 = b2Var2.n(tabSlots, fVar2);
                        int size5 = listN2.size();
                        int i17 = 0;
                        while (true) {
                            i15 = i14;
                            if (i17 >= size5) {
                                break;
                            }
                            androidx.compose.ui.layout.t1 t1VarR = ((androidx.compose.ui.layout.y0) listN2.get(i17)).R(androidx.compose.ui.unit.b.b(bVar.f8722a, 0, 0, 0, 0, 11));
                            androidx.compose.ui.layout.s1.k(s1Var, t1VarR, 0, i15 - t1VarR.b);
                            i17++;
                        }
                        List listN3 = b2Var2.n(TabSlots.Indicator, new androidx.compose.runtime.internal.f(new s4(fVar3, arrayList2, 0), true, -220665376));
                        int size6 = listN3.size();
                        for (int i18 = 0; i18 < size6; i18++) {
                            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) listN3.get(i18);
                            int i19 = i5;
                            if (!((i19 >= 0) & (i15 >= 0))) {
                                androidx.compose.ui.unit.j.a("width and height must be >= 0");
                            }
                            androidx.compose.ui.layout.s1.k(s1Var, y0Var.R(androidx.compose.ui.unit.c.h(i19, i19, i15, i15)), 0, 0);
                        }
                        return Unit.f87273a;
                    }
                });
            default:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f);
                    boolean zG = i0Var.g(fVar);
                    androidx.compose.runtime.internal.f fVar4 = this.f5804c;
                    boolean zG2 = zG | i0Var.g(fVar4);
                    androidx.compose.runtime.internal.f fVar5 = this.f5805d;
                    boolean zG3 = zG2 | i0Var.g(fVar5);
                    Object objU = i0Var.U();
                    if (zG3 || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new o4(fVar, fVar4, fVar5, i4);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.layout.f0.b(qVarE, (Function2) objU, i0Var, 6, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
        }
    }
}
