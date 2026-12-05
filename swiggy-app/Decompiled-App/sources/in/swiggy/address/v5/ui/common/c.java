package in.swiggy.address.v5.ui.common;

import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.d;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final void a(List list, q qVar, int i2, TextStyleV2 textStyleV2, TextColor textColor, m mVar, int i3) {
        q qVar2;
        int i4;
        TextStyleV2 textStyleV3;
        list.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1628717947);
        int i5 = i3 | (i0Var.i(list) ? 4 : 2);
        int i6 = 0;
        if (i0Var.Z(i5 & 1, (i5 & 9363) != 9362)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = j.p(0);
                i0Var.t0(objU);
            }
            g1 g1Var = (g1) objU;
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(list);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                i4 = i2;
                objU2 = new VerticalFlipTextKt$VerticalFlipText$1$1(i4, list, g1Var, null);
                i0Var.t0(objU2);
            } else {
                i4 = i2;
            }
            j.g(i0Var, unit, (Function2) objU2);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6881d, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            qVar2 = qVar;
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar2);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, f.f7797g);
            j.r(i0Var, kVarM, f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            j.q(i0Var, f.f7801k);
            j.r(i0Var, qVarD, f.f7794d);
            Integer numValueOf = Integer.valueOf(((s2) g1Var).i());
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new com.mixpanel.android.sessionreplay.models.a(21);
                i0Var.t0(objU3);
            }
            textStyleV3 = textStyleV2;
            androidx.compose.animation.f.b(numValueOf, null, (Function1) objU3, null, "Flip Animation", null, androidx.compose.runtime.internal.g.d(243846869, new b(i6, list, textStyleV3, textColor), i0Var), i0Var, 1597824, 42);
            i0Var.s(true);
        } else {
            qVar2 = qVar;
            i4 = i2;
            textStyleV3 = textStyleV2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(list, qVar2, i4, textStyleV3, textColor, i3);
        }
    }
}
