package in.swiggy.android.compose.search.result.actions;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.core.x;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f36554a = new x(11);

    public static final void a(final d dVar, final q qVar, m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        Float fValueOf = Float.valueOf(1.0f);
        dVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1567263360);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        final int i4 = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = t.p(fValueOf);
                i0Var.t0(objU3);
            }
            h1 h1Var3 = (h1) objU3;
            boolean z = dVar.f36555a;
            if (z != ((Boolean) h1Var2.getValue()).booleanValue()) {
                h1Var2.setValue(Boolean.valueOf(z));
                if (z && !((Boolean) h1Var.getValue()).booleanValue()) {
                    h1Var.setValue(Boolean.TRUE);
                    h1Var3.setValue(fValueOf);
                } else if (!z && ((Boolean) h1Var.getValue()).booleanValue()) {
                    h1Var3.setValue(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                }
            }
            float fFloatValue = ((Number) h1Var3.getValue()).floatValue();
            w1 w1VarI = androidx.compose.animation.core.c.i(260, 0, f36554a, 2);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new com.swiggy.android.dw.renderer.compose.view.e(h1Var3, h1Var, 3);
                i0Var.t0(objU4);
            }
            y2 y2VarB = androidx.compose.animation.core.e.b(fFloatValue, w1VarI, "Search cart error", (Function1) objU4, i0Var, 27696, 4);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                z2 z2Var = AndroidCompositionLocals_androidKt.b;
                Context context = (Context) i0Var.k(z2Var);
                boolean zG = i0Var.g(context);
                Object objU5 = i0Var.U();
                if (zG || objU5 == w0Var) {
                    objU5 = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Dark);
                    i0Var.t0(objU5);
                }
                j.a(z2Var.a((ContextThemeWrapper) objU5), g.d(1294003648, new b(in.swiggy.android.discovery.viewmodels.l.z(((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).smallestScreenWidthDp), qVar, y2VarB, dVar, 0), i0Var), i0Var, 56);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.compose.search.result.actions.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i4;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    c.a(dVar, qVar, mVar2, j.t(i2 | 1));
                                    break;
                                default:
                                    c.a(dVar, qVar, mVar2, j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.compose.search.result.actions.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            c.a(dVar, qVar, mVar2, j.t(i2 | 1));
                            break;
                        default:
                            c.a(dVar, qVar, mVar2, j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
