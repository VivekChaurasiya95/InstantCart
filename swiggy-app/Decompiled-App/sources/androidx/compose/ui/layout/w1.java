package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class w1 extends androidx.compose.ui.node.d0 {
    public static final w1 b = new w1("Undefined intrinsics block and it is required");

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        int size = list.size();
        if (size == 0) {
            return b1Var.c0(androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.j(j2), kotlin.collections.p0.c(), RootMeasurePolicy$measure$1.b);
        }
        if (size == 1) {
            final t1 t1VarR = ((y0) list.get(0)).R(j2);
            return b1Var.c0(androidx.compose.ui.unit.c.g(t1VarR.f7711a, j2), androidx.compose.ui.unit.c.f(t1VarR.b, j2), kotlin.collections.p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    s1.m((s1) obj, t1VarR, 0, 0);
                    return Unit.f87273a;
                }
            });
        }
        final ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i2 = 0; i2 < size2; i2++) {
            t1 t1VarR2 = ((y0) list.get(i2)).R(j2);
            iMax = Math.max(t1VarR2.f7711a, iMax);
            iMax2 = Math.max(t1VarR2.b, iMax2);
            arrayList.add(t1VarR2);
        }
        return b1Var.c0(androidx.compose.ui.unit.c.g(iMax, j2), androidx.compose.ui.unit.c.f(iMax2, j2), kotlin.collections.p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1 s1Var = (s1) obj;
                ArrayList arrayList2 = arrayList;
                int size3 = arrayList2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    s1.m(s1Var, (t1) arrayList2.get(i3), 0, 0);
                }
                return Unit.f87273a;
            }
        });
    }
}
