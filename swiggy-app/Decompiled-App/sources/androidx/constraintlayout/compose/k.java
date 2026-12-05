package androidx.constraintlayout.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k {
    public static final void a(x xVar, List list) {
        xVar.getClass();
        list.getClass();
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            y0 y0Var = (y0) list.get(i2);
            Object objE = f0.e(y0Var);
            if (objE == null) {
                y0Var.m();
                objE = new r();
            }
            androidx.constraintlayout.core.state.b bVarA = xVar.a(objE);
            if (bVarA != null) {
                bVarA.K = y0Var;
                androidx.constraintlayout.core.widgets.e eVar = bVarA.L;
                if (eVar != null) {
                    eVar.h0 = y0Var;
                }
            }
            y0Var.m();
            if (i3 > size) {
                return;
            } else {
                i2 = i3;
            }
        }
    }

    public static void b(final e eVar, final g gVar, int i2) {
        final float f2 = (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 16.0f;
        eVar.getClass();
        gVar.getClass();
        eVar.f8916a.add(new Function1<x, Unit>() { // from class: androidx.constraintlayout.compose.BaseVerticalAnchorable$linkTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x xVar = (x) obj;
                xVar.getClass();
                LayoutDirection layoutDirection = xVar.f8958h;
                if (layoutDirection == null) {
                    Intrinsics.l("layoutDirection");
                    throw null;
                }
                kotlin.jvm.functions.c[][] cVarArr = b.f8905a;
                e eVar2 = eVar;
                int i3 = eVar2.b;
                if (i3 < 0) {
                    i3 = layoutDirection == LayoutDirection.Ltr ? i3 + 2 : (-i3) - 1;
                }
                g gVar2 = gVar;
                int i4 = gVar2.b;
                if (i4 < 0) {
                    i4 = layoutDirection == LayoutDirection.Ltr ? i4 + 2 : (-i4) - 1;
                }
                androidx.constraintlayout.core.state.b bVarA = xVar.a(eVar2.f8917c);
                bVarA.getClass();
                kotlin.jvm.functions.c cVar = b.f8905a[i3][i4];
                Object obj2 = gVar2.f8919a;
                LayoutDirection layoutDirection2 = xVar.f8958h;
                if (layoutDirection2 == null) {
                    Intrinsics.l("layoutDirection");
                    throw null;
                }
                androidx.constraintlayout.core.state.b bVar = (androidx.constraintlayout.core.state.b) cVar.invoke(bVarA, obj2, layoutDirection2);
                bVar.f(new androidx.compose.ui.unit.g(f2));
                bVar.g(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                return Unit.f87273a;
            }
        });
    }

    public static final Pair c(n nVar, final h1 h1Var, w wVar, androidx.compose.runtime.m mVar) {
        nVar.getClass();
        h1Var.getClass();
        wVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.k0(-441911663);
        i0Var.k0(-3687241);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new p(nVar);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        final p pVar = (p) objU;
        i0Var.k0(-3686930);
        boolean zG = i0Var.g(257);
        Object objU2 = i0Var.U();
        if (zG || objU2 == w0Var) {
            objU2 = new Pair(new i(wVar, pVar, h1Var), new Function0<Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$rememberConstraintLayoutMeasurePolicy$1$onHelpersChanged$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    h1 h1Var2 = h1Var;
                    h1Var2.setValue(Boolean.valueOf(!((Boolean) h1Var2.getValue()).booleanValue()));
                    pVar.f8935d = true;
                    return Unit.f87273a;
                }
            });
            i0Var.t0(objU2);
        }
        i0Var.s(false);
        Pair pair = (Pair) objU2;
        i0Var.s(false);
        return pair;
    }
}
