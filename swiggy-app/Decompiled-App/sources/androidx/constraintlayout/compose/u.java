package androidx.constraintlayout.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {
    public static void a(final e eVar, final f fVar, final float f2, int i2) {
        if ((i2 & 2) != 0) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        eVar.getClass();
        fVar.getClass();
        eVar.f8916a.add(new Function1<x, Unit>() { // from class: androidx.constraintlayout.compose.BaseHorizontalAnchorable$linkTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x xVar = (x) obj;
                xVar.getClass();
                e eVar2 = eVar;
                eVar2.getClass();
                androidx.constraintlayout.core.state.b bVarA = xVar.a(eVar2.f8917c);
                bVarA.getClass();
                Function2[] function2Arr = b.b[eVar2.b];
                f fVar2 = fVar;
                androidx.constraintlayout.core.state.b bVar = (androidx.constraintlayout.core.state.b) function2Arr[fVar2.b].invoke(bVarA, fVar2.f8918a);
                bVar.f(new androidx.compose.ui.unit.g(f2));
                bVar.g(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                return Unit.f87273a;
            }
        });
    }
}
