package in.swiggy.android.widget.rating.item.compose;

import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.q;
import in.swiggy.address.formV2.ui.e0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f76568a = i0.c(4292796126L);

    public static final void a(q qVar, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-335101511);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            q qVarG = n2.g(n2.e(qVar, 1.0f), 2.0f);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(9);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 21);
        }
    }
}
