package in.swiggy.android.nux.loginsignup.phonenumber;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final void a(k kVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        kVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-34663190);
        int i3 = (i0Var.i(kVar) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) kVar.f60788g).a(), null, 29), androidx.compose.runtime.internal.g.d(-540116395, new l(kVar), i0Var), i0Var, 48);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m(kVar, qVar, i2);
        }
    }
}
