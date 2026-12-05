package in.swiggy.android.compose.search.result.veg;

import androidx.compose.foundation.g2;
import androidx.compose.material.g;
import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37179a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37180c;

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f37179a = i2;
        this.b = obj;
        this.f37180c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01ed  */
    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        int iFloatValue;
        Float fValueOf;
        Integer numValueOf;
        int i2 = this.f37179a;
        Object obj = this.b;
        Object obj2 = this.f37180c;
        switch (i2) {
            case 0:
                b1Var.getClass();
                list.getClass();
                y0 y0Var = (y0) CollectionsKt.W(1, list);
                t1 t1VarR = y0Var != null ? y0Var.R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15)) : null;
                if (t1VarR != null) {
                    f fVar = (f) obj;
                    if (fVar.f37194a) {
                        boolean z = fVar.f37198f;
                        iFloatValue = t1VarR.f7711a;
                        if (!z) {
                            iFloatValue = (int) (((Number) ((androidx.compose.animation.core.b) obj2).d()).floatValue() * (iFloatValue - b1Var.S(6.0f)));
                        }
                    } else {
                        iFloatValue = 0;
                    }
                } else {
                    iFloatValue = 0;
                }
                int i3 = androidx.compose.ui.unit.b.i(j2) - iFloatValue;
                int i4 = i3 < 0 ? 0 : i3;
                t1 t1VarR2 = ((y0) list.get(0)).R(androidx.compose.ui.unit.b.b(j2, i4, i4, 0, 0, 8));
                int iF = androidx.compose.ui.unit.c.f(Math.max(t1VarR2.b, t1VarR != null ? t1VarR.b : 0), j2);
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), iF, p0.c(), new g2(t1VarR2, iF, t1VarR));
            default:
                h1 h1Var = (h1) obj2;
                List list2 = (List) obj;
                b1Var.getClass();
                list.getClass();
                List list3 = list;
                ArrayList arrayList = new ArrayList(b0.q(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((y0) it.next()).R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10)));
                }
                Iterator it2 = list2.iterator();
                if (it2.hasNext()) {
                    float fAbs = Math.abs(((in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a) it2.next()).b);
                    while (it2.hasNext()) {
                        fAbs = Math.max(fAbs, Math.abs(((in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a) it2.next()).b));
                    }
                    fValueOf = Float.valueOf(fAbs);
                } else {
                    fValueOf = null;
                }
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    numValueOf = Integer.valueOf(((t1) it3.next()).f7711a);
                    while (it3.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((t1) it3.next()).f7711a);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                } else {
                    numValueOf = null;
                }
                int iIntValue = (numValueOf != null ? numValueOf.intValue() : 0) + ((int) (fFloatValue * 2.0f)) + 40;
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                int i5 = 0;
                int i6 = 0;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        a0.p();
                        throw null;
                    }
                    t1 t1Var = (t1) next;
                    in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a aVar = (in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a) list2.get(i6);
                    int i8 = t1Var.f7711a;
                    int i9 = t1Var.b;
                    double radians = Math.toRadians(aVar.f82489c);
                    int i10 = i5;
                    Iterator it5 = it4;
                    float fAbs2 = (float) ((((double) i8) * Math.abs(Math.sin(radians))) + (((double) i9) * Math.abs(Math.cos(radians))));
                    arrayList2.add(Integer.valueOf(i10));
                    i5 = i10 + ((int) fAbs2);
                    if (i6 < arrayList.size() - 1) {
                        i5 += 13;
                    }
                    it4 = it5;
                    i6 = i7;
                }
                int i11 = i5;
                ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                int i12 = 0;
                for (Object obj3 : arrayList2) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        a0.p();
                        throw null;
                    }
                    int iIntValue2 = ((Number) obj3).intValue();
                    arrayList3.add(Float.valueOf(i12 == list2.size() + (-1) ? i11 - iIntValue2 : ((Number) arrayList2.get(i13)).intValue() - iIntValue2));
                    i12 = i13;
                }
                if (!Intrinsics.e((List) h1Var.getValue(), arrayList3)) {
                    h1Var.setValue(arrayList3);
                }
                return b1Var.c0(iIntValue, i11, p0.c(), new g(arrayList, list2, iIntValue, arrayList2, 6));
        }
    }
}
