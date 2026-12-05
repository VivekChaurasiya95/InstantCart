package androidx.compose.foundation.text.contextmenu.internal;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import in.swiggy.android.mvvm.home.e1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.window.v f4632a = new androidx.compose.ui.window.v(30, true, false, false);

    public static final void a(androidx.compose.foundation.text.contextmenu.data.g gVar, androidx.compose.foundation.text.contextmenu.data.c cVar, androidx.compose.runtime.m mVar, int i2) {
        Context context;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1904307118);
        int i3 = (i0Var.g(gVar) ? 4 : 2) | i2 | (i0Var.i(cVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                i0Var.j0(-1009482584);
                context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                i0Var.s(false);
            } else {
                i0Var.j0(-1009433480);
                i0Var.s(false);
                context = null;
            }
            boolean zI = i0Var.i(cVar) | ((i3 & 14) == 4) | i0Var.i(context);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.i(6, cVar, context, gVar);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.contextmenu.l.b(null, null, (Function1) objU, i0Var, 0, 3);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m(gVar, cVar, i2);
        }
    }

    public static final void b(final int i2, final long j2, androidx.compose.runtime.m mVar, final int i3) {
        final int i4;
        int i5;
        y1 y1VarW;
        Function2 function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1240244237);
        if ((i3 & 6) == 0) {
            i4 = i2;
            i5 = i3 | (i0Var.e(i4) ? 4 : 2);
        } else {
            i4 = i2;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var.f(j2) ? 32 : 16;
        }
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = ((i5 & 14) == 4) | i0Var.g(context);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = Integer.valueOf(context.obtainStyledAttributes(new int[]{i4}).getResourceId(0, -1));
                i0Var.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            if (iIntValue == -1) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i6 = 1;
                function2 = new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = i6;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).intValue();
                        switch (i7) {
                            case 0:
                                o.b(i4, j2, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                                break;
                            default:
                                o.b(i4, j2, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var, 0);
                boolean z = (i5 & 112) == 32;
                Object objU2 = i0Var.U();
                if (z || objU2 == w0Var) {
                    objU2 = j2 == 16 ? null : new androidx.compose.ui.graphics.q(j2, 5);
                    i0Var.t0(objU2);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.n.c(n2.o(androidx.compose.ui.n.b, androidx.compose.foundation.contextmenu.h.a()), cVarA0, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (b0) objU2, 22), i0Var, 0);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i7 = 0;
            function2 = new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i7;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i8) {
                        case 0:
                            o.b(i2, j2, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                            break;
                        default:
                            o.b(i2, j2, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void c(androidx.compose.foundation.text.contextmenu.data.g gVar, androidx.compose.foundation.text.contextmenu.provider.e eVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2040393164);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(gVar) : i0Var.i(gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var.g(eVar) : i0Var.i(eVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        boolean z = false;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = (i3 & 112) == 32 || ((i3 & 64) != 0 && i0Var.g(eVar));
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new q(new e1(new d(i4, eVar, function0)));
                i0Var.t0(objU);
            }
            q qVar = (q) objU;
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && i0Var.i(gVar))) {
                z = true;
            }
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new androidx.activity.e(gVar, 12);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.window.f.a(qVar, (Function0) objU2, f4632a, androidx.compose.runtime.internal.g.d(1315155414, new m(eVar, gVar), i0Var), i0Var, 3456, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(gVar, eVar, function0, i2, 6);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1392105195);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.internal.x.i(qVar, androidx.compose.foundation.text.contextmenu.provider.g.f4681a, fVar, i0Var, ((i3 << 6) & 7168) | (i3 & 14) | 432);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(qVar, fVar, i2, 2, (byte) 0);
        }
    }
}
