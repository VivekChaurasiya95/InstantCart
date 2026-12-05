package in.swiggy.address.v5.utils;

import androidx.compose.foundation.contextmenu.f;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final void a(LifecycleOwner lifecycleOwner, Function2 function2, m mVar, int i2) {
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(352576549);
        int i3 = i2 | 2 | (i0Var.i(function2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                lifecycleOwner = (LifecycleOwner) i0Var.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            } else {
                i0Var.c0();
            }
            int i4 = i3 & (-15);
            i0Var.t();
            boolean zI = i0Var.i(lifecycleOwner) | ((i4 & 112) == 32);
            Object objU = i0Var.U();
            if (zI || objU == l.f6605a) {
                objU = new p0(5, lifecycleOwner, function2);
                i0Var.t0(objU);
            }
            j.e(lifecycleOwner, (Function1) objU, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(lifecycleOwner, function2, i2, 19);
        }
    }
}
