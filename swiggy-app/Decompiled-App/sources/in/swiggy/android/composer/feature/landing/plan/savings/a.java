package in.swiggy.android.composer.feature.landing.plan.savings;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.c;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.foundation.shape.f;
import androidx.compose.foundation.shape.g;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.restaurant.model.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final void a(t tVar, q qVar, Function0 function0, m mVar, int i2, int i3) {
        tVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1437421906);
        int i4 = i2 | (i0Var.i(tVar) ? 4 : 2);
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i6 = i4 | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            if (i5 != 0) {
                qVar = n.b;
            }
            Object[] objArr = new Object[0];
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.compose.search.screen.m(9);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) k.d(objArr, (Function0) objU, i0Var, 48);
            y2 y2VarC = e.c(((Number) h1Var.getValue()).intValue(), c.i(1000, 0, a0.f2462a, 2), null, i0Var, 0, 12);
            Unit unit = Unit.f87273a;
            boolean zG = i0Var.g(h1Var) | i0Var.i(tVar);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new SavingsCardKt$SavingsCard$1$1(tVar, h1Var, null);
                i0Var.t0(objU2);
            }
            j.g(i0Var, unit, (Function2) objU2);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            f fVarB = g.b(16.0f);
            q qVarG = f0.g(n2.w(n2.e(qVar, 1.0f), null, 3), "card_savings");
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.material.f0.c(androidx.compose.foundation.layout.k.k(qVarG, 16.0f), fVarB, 0L, null, b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-976976469, new in.swiggy.android.composer.feature.calendar.e(3, tVar, function0, y2VarC), i0Var), i0Var, 1769472, 28);
        } else {
            i0Var.c0();
        }
        q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(tVar, qVar2, function0, i2, i3, 7);
        }
    }
}
