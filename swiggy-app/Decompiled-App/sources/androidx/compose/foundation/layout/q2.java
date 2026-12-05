package androidx.compose.foundation.layout;

import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class q2 extends i1 {
    public Function1 r;
    public y2 s;

    @Override // androidx.compose.foundation.layout.e1, androidx.compose.ui.p
    public final void S0() {
        View viewK = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.K(this);
        WeakHashMap weakHashMap = y2.v;
        y2 y2VarS = com.moengage.core.internal.utils.a.s(viewK);
        y2VarS.a(viewK);
        x2 x2Var = (x2) this.r.invoke(y2VarS);
        if (!Intrinsics.e(x2Var, this.q)) {
            this.q = x2Var;
            b1();
        }
        this.s = y2VarS;
        super.S0();
    }

    @Override // androidx.compose.foundation.layout.e1, androidx.compose.ui.p
    public final void T0() {
        View viewK = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.K(this);
        y2 y2Var = this.s;
        if (y2Var != null) {
            int i2 = y2Var.t - 1;
            y2Var.t = i2;
            if (i2 == 0) {
                WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                androidx.core.view.o0.m(viewK, null);
                androidx.core.view.x0.q(viewK, null);
                viewK.removeOnAttachStateChangeListener(y2Var.u);
            }
        }
        super.T0();
    }
}
