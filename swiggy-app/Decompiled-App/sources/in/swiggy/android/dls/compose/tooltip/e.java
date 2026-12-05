package in.swiggy.android.dls.compose.tooltip;

import android.view.View;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.window.v;
import androidx.work.impl.model.p;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    public static final void a(q qVar, c0 c0Var, i iVar, m mVar, int i2, int i3) {
        int i4;
        int i5;
        iVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-669379338);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var.g(qVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i5 = i4 | 48;
        } else {
            i5 = i4 | (i0Var.i(c0Var) ? 32 : 16);
        }
        int i8 = i5 | (i0Var.g(iVar) ? 256 : 128);
        if ((i8 & 147) == 146 && i0Var.I()) {
            i0Var.c0();
        } else {
            if (i6 != 0) {
                qVar = n.b;
            }
            if (i7 != 0) {
                c0Var = null;
            }
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(new androidx.compose.ui.unit.k(0L));
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            i0Var.s(false);
            i0Var.j0(5004770);
            int i9 = i8 & 896;
            int i10 = 1;
            boolean z = i9 == 256;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new DlsTooltipKt$DlsTooltip$1$1(iVar, null);
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            androidx.compose.runtime.j.g(i0Var, iVar, (Function2) objU2);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            i0Var.j0(-1633490746);
            boolean zG = (i9 == 256) | i0Var.g(c0Var);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                objU3 = new c(iVar, c0Var, h1Var);
                i0Var.t0(objU3);
            }
            c cVar = (c) objU3;
            i0Var.s(false);
            v vVar = new v(9);
            i0Var.j0(5004770);
            boolean z2 = i9 == 256;
            Object objU4 = i0Var.U();
            if (z2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.dataencryption.c(iVar, 19);
                i0Var.t0(objU4);
            }
            i0Var.s(false);
            androidx.compose.ui.window.f.a(cVar, (Function0) objU4, vVar, androidx.compose.runtime.internal.g.d(-237272296, new b(qVar, iVar, view, i10), i0Var), i0Var, 3456, 0);
        }
        q qVar2 = qVar;
        c0 c0Var2 = c0Var;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(qVar2, c0Var2, iVar, i2, i3, 12);
        }
    }

    public static final int b(androidx.compose.ui.geometry.c cVar, int i2, ArrowPosition arrowPosition) {
        float f2 = cVar.f6994c;
        float f3 = cVar.f6993a;
        int i3 = d.b[arrowPosition.ordinal()];
        if (i3 == 1) {
            return (int) f3;
        }
        if (i3 == 2) {
            return (int) (f2 - i2);
        }
        if (i3 == 3) {
            return (int) androidx.camera.camera2.internal.l.a(f2 - f3, i2, 2.0f, f3);
        }
        p.j();
        return 0;
    }

    public static final int c(androidx.compose.ui.geometry.c cVar, int i2, ArrowPosition arrowPosition) {
        float f2 = cVar.f6995d;
        float f3 = cVar.b;
        int i3 = d.b[arrowPosition.ordinal()];
        if (i3 == 1) {
            return (int) f3;
        }
        if (i3 == 2) {
            return (int) (f2 - i2);
        }
        if (i3 == 3) {
            return (int) androidx.camera.camera2.internal.l.a(f2 - f3, i2, 2.0f, f3);
        }
        p.j();
        return 0;
    }
}
