package in.swiggy.android.widget.menu.filter.badge.compose;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.x;
import androidx.compose.runtime.y1;
import in.swiggy.android.widget.grid.dish.first.compose.e0;
import in.swiggy.android.widget.instamart.item.component.l0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f75307a = new x(new l0(11));

    public static final void a(d0 d0Var, d0 d0Var2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1112742834);
        int i3 = (i0Var.g(d0Var) ? 4 : 2) | i2 | (i0Var.g(d0Var2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new MenuFilterScrollStateKt$SynchronizeMenuFilterScrollPosition$1$1(d0Var, d0Var2, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.i(d0Var, d0Var2, (Function2) objU, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(d0Var, d0Var2, i2, 18);
        }
    }

    public static final t b(i0 i0Var) {
        d0 d0VarA = g0.a(0, 0, i0Var, 3);
        d0 d0VarA2 = g0.a(0, 0, i0Var, 3);
        boolean zG = i0Var.g(d0VarA) | i0Var.g(d0VarA2);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new t(d0VarA, d0VarA2);
            i0Var.t0(objU);
        }
        t tVar = (t) objU;
        a(d0VarA, d0VarA2, i0Var, 0);
        a(d0VarA2, d0VarA, i0Var, 0);
        return tVar;
    }
}
