package in.swiggy.android.widget.menu.header.compose;

import android.content.res.Configuration;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import in.swiggy.android.widget.menu.header.compose.kit.n1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.compose.kit.e0 {
    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2001433957);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 131) != 130)) {
            n1 n1Var = (n1) c2Var;
            Configuration configuration = (Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a);
            String str = n1Var.f75585c;
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new MenuHeaderRenderer$Render$1$1(n1Var, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU);
            i0Var.g0(-767292822, i0Var.L(i0Var.L(Integer.valueOf(configuration.screenWidthDp), Integer.valueOf(configuration.screenHeightDp)), Integer.valueOf(configuration.orientation)));
            androidx.compose.runtime.j.a(in.swiggy.android.widget.menu.header.compose.kit.d.f75498a.a(n1Var.f75588f.Z), androidx.compose.runtime.internal.g.d(414212306, new in.swiggy.android.widget.grid.dish.first.compose.e0(20, n1Var, yVar), i0Var), i0Var, 56);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 23, this, c2Var, k0Var, yVar);
        }
    }
}
