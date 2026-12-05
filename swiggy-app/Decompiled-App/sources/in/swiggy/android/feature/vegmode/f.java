package in.swiggy.android.feature.vegmode;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {
    public static final void a(m mVar, androidx.compose.runtime.m mVar2, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar2;
        i0Var2.l0(-72180645);
        int i3 = i2 | (i0Var2.g(mVar) ? 4 : 2);
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = mVar.f50604a;
            str.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var2, 958);
            Float fValueOf = Float.valueOf(((Number) fVarA.getValue()).floatValue());
            boolean zG = i0Var2.g(fVarA) | ((i3 & 14) == 4);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new DismissalTransitionKt$DismissalTransition$1$1(mVar, fVarA, null);
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var2, fValueOf, (Function2) objU);
            com.airbnb.lottie.j value = lVarG.getValue();
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.f3607c, a0.f7014j, androidx.compose.ui.graphics.i0.b);
            boolean zG2 = i0Var2.g(fVarA);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.search.cart.b(fVarA, 2);
                i0Var2.t0(objU2);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(value, (Function0) objU2, qVarD, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, false, false, null, null, false, i0Var, 384, 48, 129016);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.c(mVar, i2, 14);
        }
    }
}
