package in.swiggy.android.compose.search.result.overlays;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.animation.core.l1;
import androidx.compose.animation.core.n1;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.v1;
import androidx.compose.animation.core.w1;
import androidx.compose.animation.core.x1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes5.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f37108a = new androidx.compose.animation.core.x(17);
    public static final androidx.compose.animation.core.x b = new androidx.compose.animation.core.x(18);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f37109c = new androidx.compose.animation.core.x(19);

    public static final void a(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-263380883);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(qVar);
            boolean zD = i0Var.d(12.0f) | i0Var.d(8.0f);
            Object objU = i0Var.U();
            if (zD || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n0(i4);
                i0Var.t0(objU);
            }
            z0 z0Var = (z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.j0(qVar, fVar, i2, 3);
        }
    }

    public static final void b(String str, in.swiggy.android.dls.imageloading.c cVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(701618614);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(cVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            boolean zG = (i4 == 4) | i0Var.g(cVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zG2 = i0Var.g(h1Var) | i0Var.i(cVar) | (i4 == 4);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.i(20, cVar, str, h1Var);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.d(str, cVar, (Function1) objU2, i0Var);
            androidx.compose.ui.graphics.i iVar = (androidx.compose.ui.graphics.i) h1Var.getValue();
            if (iVar == null) {
                i0Var.j0(-1685023505);
                androidx.compose.foundation.layout.r.a(qVar, i0Var, 6);
                i0Var.s(false);
            } else {
                i0Var.j0(-1684978741);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.p.b(iVar, null, qVar, androidx.compose.ui.layout.o.b, new androidx.compose.ui.graphics.q(wVar.H(), 5), i0Var, 25008, 168);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m0(str, cVar, qVar, i2, 0);
        }
    }

    public static final void c(final r0 r0Var, Function1 function1, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        r0 r0Var2;
        androidx.compose.ui.q qVar2;
        final int i3;
        Function1 function2 = function1;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1512213170);
        int i4 = i2 | (i0Var2.i(r0Var) ? 4 : 2) | (i0Var2.i(function2) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | 3072;
        final int i5 = 0;
        if (i0Var2.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "next_query_prediction_layout");
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var2).Q1();
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarJ, jQ1, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            String str = r0Var.f37127a;
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            androidx.compose.ui.q qVarJ2 = com.swiggy.gandalf.widgets.v2.h.j(i0Var2, n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            boolean zI = i0Var2.i(r0Var);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i6 = i5;
                        r0 r0Var3 = r0Var;
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        switch (i6) {
                            case 0:
                                b0Var.getClass();
                                androidx.compose.ui.semantics.y.h(b0Var, r0Var3.f37127a);
                                break;
                            default:
                                b0Var.getClass();
                                androidx.compose.ui.semantics.y.h(b0Var, r0Var3.b);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU);
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU), "titleText"), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
            String str2 = r0Var.b;
            TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
            androidx.compose.ui.q qVarJ3 = com.swiggy.gandalf.widgets.v2.h.j(i0Var2, n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            boolean zI2 = i0Var2.i(r0Var);
            Object objU2 = i0Var2.U();
            if (zI2 || objU2 == w0Var) {
                i3 = 1;
                objU2 = new Function1() { // from class: in.swiggy.android.compose.search.result.overlays.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i6 = i3;
                        r0 r0Var3 = r0Var;
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                        switch (i6) {
                            case 0:
                                b0Var.getClass();
                                androidx.compose.ui.semantics.y.h(b0Var, r0Var3.f37127a);
                                break;
                            default:
                                b0Var.getClass();
                                androidx.compose.ui.semantics.y.h(b0Var, r0Var3.b);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU2);
            } else {
                i3 = 1;
            }
            com.facebook.internal.x.g(str2, textStyleV3, textColor2, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarJ3, (Function1) objU2), "subtitleText"), 1, null, 2, false, null, false, null, null, null, i0Var2, 14180784, 0, 7968);
            i0Var = i0Var2;
            androidx.compose.ui.q qVarJ4 = com.swiggy.gandalf.widgets.v2.h.j(i0Var, in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "flow_recycle_view"), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarJ4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 5);
            r0Var2 = r0Var;
            qVar2 = nVar;
            function2 = function1;
            a(qVarO2, androidx.compose.runtime.internal.g.d(1139479471, new androidx.compose.foundation.j(28, r0Var2, function0, function2), i0Var), i0Var, 48);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            r0Var2 = r0Var;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(r0Var2, function2, function0, qVar2, i2, 10);
        }
    }

    public static final void d(q0 q0Var, in.swiggy.android.dls.imageloading.c cVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        w0 w0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1449933702);
        int i3 = i2 | (i0Var2.g(q0Var) ? 4 : 2) | (i0Var2.i(cVar) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function0, i0Var2);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(nVar, 36.0f);
            long jZ0 = com.google.android.gms.dynamite.f.b0(i0Var2).z0();
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarG, 1.0f, jZ0, androidx.compose.foundation.shape.g.b(24.0f));
            boolean zG = i0Var2.g(h1VarW2) | i0Var2.i(view) | i0Var2.g(h1VarW);
            Object objU = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var2) {
                objU = new o0(view, h1VarW2, h1VarW);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarF, view, (PointerInputEventHandler) objU);
            boolean zG2 = ((i3 & 14) == 4) | i0Var2.g(h1VarW2) | i0Var2.g(h1VarW);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var2) {
                objU2 = new androidx.compose.foundation.i(19, q0Var, h1VarW, h1VarW2);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarA, (Function1) objU2);
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            androidx.compose.ui.q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var2, androidx.compose.foundation.layout.k.o(qVarA2, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = q0Var.f37125e;
            if (str == null) {
                i0Var2.j0(1287281480);
                i0Var2.s(false);
                w0Var = w0Var2;
            } else {
                i0Var2.j0(1287281481);
                w0Var = w0Var2;
                b(str, cVar, n2.o(androidx.compose.foundation.layout.k.o(nVar, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 20.0f), i0Var2, (i3 & 112) | 384);
                i0Var2.s(false);
            }
            String str2 = q0Var.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = new x(5);
                i0Var2.t0(objU3);
            }
            com.facebook.internal.x.g(str2, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU3), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 11, q0Var, cVar, function0, function1);
        }
    }

    public static final void e(final f fVar, final Function0 function0, final androidx.compose.ui.q qVar, final Function0 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function0 function2;
        y1 y1VarW;
        Function2 function3;
        Object objH;
        Object objH2;
        fVar.getClass();
        boolean z = fVar.f37032a;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1293344035);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function2 = function0;
            i3 |= i0Var.i(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zBooleanValue = ((Boolean) i0Var.k(u1.f8147a)).booleanValue();
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new androidx.compose.animation.core.n0(Boolean.valueOf(zBooleanValue && z));
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.n0 n0Var = (androidx.compose.animation.core.n0) objU;
            n0Var.x(Boolean.valueOf(z));
            q1 q1VarI = androidx.compose.animation.core.u1.i(n0Var, "Search back to top", i0Var, 48, 0);
            x1 x1Var = androidx.compose.animation.core.c.f2488i;
            boolean zG = q1VarI.g();
            v1 v1Var = q1VarI.f2630a;
            if (zG) {
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG2 = i0Var.g(q1VarI);
                objH = i0Var.U();
                if (zG2 || objH == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E = fVarD != null ? fVarD.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                    try {
                        Object objH3 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        i0Var.t0(objH3);
                        objH = objH3;
                    } catch (Throwable th) {
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        throw th;
                    }
                }
                i0Var.s(false);
            }
            boolean zBooleanValue2 = ((Boolean) objH).booleanValue();
            i0Var.j0(-701931091);
            float f2 = zBooleanValue2 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            Float fValueOf = Float.valueOf(f2);
            boolean zG3 = i0Var.g(q1VarI);
            Object objU2 = i0Var.U();
            if (zG3 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarI, 8));
                i0Var.t0(objU2);
            }
            boolean zBooleanValue3 = ((Boolean) ((y2) objU2).getValue()).booleanValue();
            i0Var.j0(-701931091);
            float f3 = zBooleanValue3 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            Float fValueOf2 = Float.valueOf(f3);
            boolean zG4 = i0Var.g(q1VarI);
            Object objU3 = i0Var.U();
            if (zG4 || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarI, 9));
                i0Var.t0(objU3);
            }
            ((l1) ((y2) objU3).getValue()).getClass();
            i0Var.j0(-177906254);
            w1 w1VarI = androidx.compose.animation.core.c.i(200, 0, androidx.compose.animation.core.a0.f2464d, 2);
            i0Var.s(false);
            n1 n1VarG = androidx.compose.animation.core.u1.g(q1VarI, fValueOf, fValueOf2, w1VarI, x1Var, i0Var, 196608);
            if (q1VarI.g()) {
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH2 = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG5 = i0Var.g(q1VarI);
                objH2 = i0Var.U();
                if (zG5 || objH2 == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD2 = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E2 = fVarD2 != null ? fVarD2.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG2 = androidx.compose.runtime.snapshots.q.g(fVarD2);
                    try {
                        Object objH4 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E2);
                        i0Var.t0(objH4);
                        objH2 = objH4;
                    } catch (Throwable th2) {
                        androidx.compose.runtime.snapshots.q.j(fVarD2, fVarG2, function1E2);
                        throw th2;
                    }
                }
                i0Var.s(false);
            }
            boolean zBooleanValue4 = ((Boolean) objH2).booleanValue();
            i0Var.j0(788425432);
            float f4 = zBooleanValue4 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f;
            i0Var.s(false);
            Float fValueOf3 = Float.valueOf(f4);
            boolean zG6 = i0Var.g(q1VarI);
            Object objU4 = i0Var.U();
            if (zG6 || objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarI, 10));
                i0Var.t0(objU4);
            }
            boolean zBooleanValue5 = ((Boolean) ((y2) objU4).getValue()).booleanValue();
            i0Var.j0(788425432);
            float f5 = zBooleanValue5 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f;
            i0Var.s(false);
            Float fValueOf4 = Float.valueOf(f5);
            boolean zG7 = i0Var.g(q1VarI);
            Object objU5 = i0Var.U();
            if (zG7 || objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarI, 11));
                i0Var.t0(objU5);
            }
            ((l1) ((y2) objU5).getValue()).getClass();
            i0Var.j0(1222277661);
            w1 w1VarI2 = androidx.compose.animation.core.c.i(200, 0, new androidx.compose.animation.core.s(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f), 2);
            i0Var.s(false);
            n1 n1VarG2 = androidx.compose.animation.core.u1.g(q1VarI, fValueOf3, fValueOf4, w1VarI2, x1Var, i0Var, 196608);
            if (((Boolean) ((w2) n0Var.f2599c).getValue()).booleanValue() || ((Boolean) ((w2) n0Var.f2600d).getValue()).booleanValue()) {
                com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(2015486994, new c(function0, function1, fVar, qVar, n1VarG, n1VarG2, 0), i0Var), i0Var, 54);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                final Function0 function4 = function2;
                function3 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                p0.e(fVar, function4, qVar, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                p0.e(fVar, function4, qVar, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function3;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function3 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            p0.e(fVar, function0, qVar, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            p0.e(fVar, function0, qVar, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }

    public static final void f(final r0 r0Var, final boolean z, final Function1 function1, final Function0 function0, final Function0 function2, final Function0 function3, final Function0 function4, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function1 function5;
        y1 y1VarW;
        Function2 function6;
        Object objH;
        function1.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1291366953);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(r0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function5 = function1;
            i3 |= i0Var.i(function5) ? 256 : 128;
        } else {
            function5 = function1;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.i(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 8388608 : 4194304;
        }
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean zBooleanValue = ((Boolean) i0Var.k(u1.f8147a)).booleanValue();
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new androidx.compose.animation.core.n0(Boolean.valueOf(zBooleanValue && z));
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.n0 n0Var = (androidx.compose.animation.core.n0) objU;
            h1 h1VarW = androidx.compose.runtime.t.w(function2, i0Var);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function3, i0Var);
            h1 h1VarW3 = androidx.compose.runtime.t.w(function0, i0Var);
            h1 h1VarW4 = androidx.compose.runtime.t.w(function4, i0Var);
            n0Var.x(Boolean.valueOf(z));
            h1 h1Var = n0Var.f2600d;
            h1 h1Var2 = n0Var.f2599c;
            q1 q1VarI = androidx.compose.animation.core.u1.i(n0Var, "Search next query prediction", i0Var, 48, 0);
            x1 x1Var = androidx.compose.animation.core.c.f2488i;
            boolean zG = q1VarI.g();
            v1 v1Var = q1VarI.f2630a;
            if (zG) {
                h1VarW3 = h1VarW3;
                i0Var.j0(1666827533);
                i0Var.s(false);
                objH = v1Var.h();
            } else {
                i0Var.j0(1666573488);
                boolean zG2 = i0Var.g(q1VarI);
                objH = i0Var.U();
                if (zG2 || objH == w0Var) {
                    androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                    Function1 function1E = fVarD != null ? fVarD.e() : null;
                    androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
                    try {
                        Object objH2 = v1Var.h();
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        i0Var.t0(objH2);
                        objH = objH2;
                    } catch (Throwable th) {
                        androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
                        throw th;
                    }
                }
                i0Var.s(false);
            }
            boolean zBooleanValue2 = ((Boolean) objH).booleanValue();
            i0Var.j0(1258221982);
            float f2 = zBooleanValue2 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            Float fValueOf = Float.valueOf(f2);
            boolean zG3 = i0Var.g(q1VarI);
            Object objU2 = i0Var.U();
            if (zG3 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarI, 12));
                i0Var.t0(objU2);
            }
            boolean zBooleanValue3 = ((Boolean) ((y2) objU2).getValue()).booleanValue();
            i0Var.j0(1258221982);
            float f3 = zBooleanValue3 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i0Var.s(false);
            Float fValueOf2 = Float.valueOf(f3);
            boolean zG4 = i0Var.g(q1VarI);
            Object objU3 = i0Var.U();
            if (zG4 || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new androidx.compose.animation.w(q1VarI, 13));
                i0Var.t0(objU3);
            }
            ((l1) ((y2) objU3).getValue()).getClass();
            i0Var.j0(-1267961095);
            w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, f37109c, 2);
            i0Var.s(false);
            n1 n1VarG = androidx.compose.animation.core.u1.g(q1VarI, fValueOf, fValueOf2, w1VarI, x1Var, i0Var, 196608);
            Boolean boolValueOf = Boolean.valueOf(n0Var.w());
            w2 w2Var = (w2) h1Var2;
            Object value = w2Var.getValue();
            w2 w2Var2 = (w2) h1Var;
            Object value2 = w2Var2.getValue();
            boolean zI = i0Var.i(n0Var) | i0Var.g(h1VarW) | i0Var.g(h1VarW2);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var) {
                objU4 = new SearchNextQueryPredictionKt$SearchNextQueryPredictionOverlay$4$1(n0Var, h1VarW, h1VarW2, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.h(boolValueOf, value, value2, (Function2) objU4, i0Var);
            if (((Boolean) w2Var.getValue()).booleanValue() || ((Boolean) w2Var2.getValue()).booleanValue()) {
                com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(2093069780, new l0(qVar, n1VarG, h1VarW4, h1VarW3, q1VarI, r0Var, function1, function4, 0), i0Var), i0Var, 54);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                final Function1 function7 = function5;
                function6 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.j0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = i4;
                        int i6 = i2;
                        switch (i5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                p0.f(r0Var, z, function7, function0, function2, function3, function4, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                p0.f(r0Var, z, function7, function0, function2, function3, function4, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function6;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function6 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    int i7 = i2;
                    switch (i6) {
                        case 0:
                            ((Integer) obj2).getClass();
                            p0.f(r0Var, z, function1, function0, function2, function3, function4, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            p0.f(r0Var, z, function1, function0, function2, function3, function4, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function6;
        }
    }

    public static final void g(Ref$BooleanRef ref$BooleanRef, h1 h1Var, Drawable drawable) {
        Bitmap bitmapS;
        if (ref$BooleanRef.f87424a) {
            return;
        }
        h1Var.setValue((drawable == null || (bitmapS = com.facebook.appevents.iap.t.S(drawable, 0, 0, 7)) == null) ? null : new androidx.compose.ui.graphics.i(bitmapS));
    }
}
