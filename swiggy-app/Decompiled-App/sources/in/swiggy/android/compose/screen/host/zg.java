package in.swiggy.android.compose.screen.host;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f36017a = {in.swiggy.android.compose.landing.collection.a.restaurant_hide_ftue_cross, in.swiggy.android.compose.landing.collection.a.restaurant_hide_ftue_stars, in.swiggy.android.compose.landing.collection.a.restaurant_hide_ftue_profile};

    public static final void a(in.swiggy.android.widget.compose.kit.s1 s1Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1584558319);
        int i3 = 16;
        int i4 = (i0Var.i(s1Var) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zI = i0Var.i(view);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new RestaurantHideFtueDialogKt$RestaurantHideFtueDialog$1$1(view, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, view, (Function2) objU);
            boolean zI2 = i0Var.i(view) | ((i4 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                objU2 = new lc(14, view, function1);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            androidx.compose.ui.window.c.a(function0, new androidx.compose.ui.window.m(3, false, false), androidx.compose.runtime.internal.g.d(-1991829592, new yg(s1Var, function0, function1, i5), i0Var), i0Var, 432, 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(s1Var, function1, i2, i3);
        }
    }

    public static final void b(in.swiggy.android.widget.compose.kit.s1 s1Var, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2013851766);
        int i3 = i2 | (i0Var.i(s1Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
            long jB = androidx.compose.ui.graphics.i0.b(1375731712);
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.d(k0Var, jB, u0Var), function0);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6885h, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, wVar.Q1(), u0Var);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new r1(24);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.z2.k(in.swiggy.android.widget.compose.kit.e.c(qVarD2, (Function0) objU))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, 5);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
            com.facebook.internal.x.g(s1Var.f69961a, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var = i0Var;
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.g(nVar, 6.0f));
            i0Var.j0(1004433225);
            int i4 = 0;
            for (Object obj : s1Var.b) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                String str = (String) obj;
                if (i4 > 2) {
                    i4 = 2;
                }
                c(str, f36017a[i4], i0Var, 0);
                i4 = i5;
            }
            i0Var.s(false);
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.g(nVar, 17.0f));
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
            String str2 = s1Var.f69962c;
            in.swiggy.android.dls.compose.superbutton.y yVar = new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str2, str2, (in.swiggy.android.dls.compose.superbutton.i) null, function1, 1536);
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            Haptic haptic = Haptic.Weak;
            in.swiggy.android.instamart_widgets.di.b.i(yVar, qVarE, null, null, haptic, haptic, i0Var, 221232, 12);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ja(s1Var, function0, function1, i2, 5);
        }
    }

    public static final void c(String str, int i2, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(870650722);
        int i5 = i3 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16);
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 1, androidx.compose.foundation.layout.n2.e(nVar, 1.0f));
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(13.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.o(nVar, 48.0f), androidx.compose.foundation.shape.g.b(10.0f)), 1.0f, androidx.compose.ui.graphics.i0.b(637666828), androidx.compose.foundation.shape.g.b(10.0f));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarF);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, (i5 >> 3) & 14), null, androidx.compose.foundation.layout.n2.o(nVar, 24.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.s(true);
            com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, new androidx.compose.foundation.layout.r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, (i5 & 14) | 432, 0, 8176);
            i4 = 1;
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.b(str, i2, i3, i4);
        }
    }
}
