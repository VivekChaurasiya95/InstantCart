package org.jetbrains.compose.resources;

import android.content.Context;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final void a(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1587247798);
        if (!i0Var.Z(i2 & 1, i2 != 0)) {
            i0Var.c0();
        } else if (((Boolean) i0Var.k(u1.f8147a)).booleanValue()) {
            i0Var.j0(-1890697985);
            Context context = AndroidContextProvider.f90098a;
            AndroidContextProvider.f90098a = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.s(false);
        } else {
            i0Var.j0(-1890623988);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.dls.do_component_kit.offerwidget.v2.c(i2);
        }
    }

    public static final int b(int i2, int i3) {
        return (i2 >> i3) & 31;
    }
}
