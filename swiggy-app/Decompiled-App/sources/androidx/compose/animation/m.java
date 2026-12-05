package androidx.compose.animation;

import androidx.compose.runtime.w2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f2808a;
    public boolean b;

    public m(q qVar) {
        this.f2808a = qVar;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int iB = ((androidx.compose.ui.layout.y0) list.get(0)).b(i2);
        int i3 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iB2 = ((androidx.compose.ui.layout.y0) list.get(i3)).b(i2);
                if (iB2 > iB) {
                    iB = iB2;
                }
                if (i3 == size) {
                    break;
                }
                i3++;
            }
        }
        return iB;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int iO = ((androidx.compose.ui.layout.y0) list.get(0)).O(i2);
        int i3 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iO2 = ((androidx.compose.ui.layout.y0) list.get(i3)).O(i2);
                if (iO2 > iO) {
                    iO = iO2;
                }
                if (i3 == size) {
                    break;
                }
                i3++;
            }
        }
        return iO;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        final ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.layout.t1 t1VarR = ((androidx.compose.ui.layout.y0) list.get(i2)).R(j2);
            iMax = Math.max(iMax, t1VarR.f7711a);
            iMax2 = Math.max(iMax2, t1VarR.b);
            arrayList.add(t1VarR);
        }
        boolean zM = b1Var.M();
        q qVar = this.f2808a;
        if (zM) {
            this.b = true;
            ((w2) qVar.b).setValue(new androidx.compose.ui.unit.m((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.b) {
            ((w2) qVar.b).setValue(new androidx.compose.ui.unit.m((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return b1Var.c0(iMax, iMax2, kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.AnimatedEnterExitMeasurePolicy$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                ArrayList arrayList2 = arrayList;
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    s1Var.f((androidx.compose.ui.layout.t1) arrayList2.get(i3), 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int iY = ((androidx.compose.ui.layout.y0) list.get(0)).y(i2);
        int i3 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iY2 = ((androidx.compose.ui.layout.y0) list.get(i3)).y(i2);
                if (iY2 > iY) {
                    iY = iY2;
                }
                if (i3 == size) {
                    break;
                }
                i3++;
            }
        }
        return iY;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int iH = ((androidx.compose.ui.layout.y0) list.get(0)).H(i2);
        int i3 = 1;
        int size = list.size() - 1;
        if (1 <= size) {
            while (true) {
                int iH2 = ((androidx.compose.ui.layout.y0) list.get(i3)).H(i2);
                if (iH2 > iH) {
                    iH = iH2;
                }
                if (i3 == size) {
                    break;
                }
                i3++;
            }
        }
        return iH;
    }
}
