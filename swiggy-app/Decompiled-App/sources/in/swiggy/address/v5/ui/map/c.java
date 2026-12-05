package in.swiggy.address.v5.ui.map;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.t1;
import androidx.navigation.p0;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.compose.theme.z;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f29153a = new androidx.compose.runtime.internal.f(new androidx.compose.animation.graphics.res.e(1), false, 994945375);
    public static final float b = 2.5945f;

    public static final void a(boolean z, in.swiggy.android.dls.compose.superbutton.f fVar, boolean z2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-834795250);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (i0Var.g(fVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i4 |= i0Var.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            String str = z ? "tower " : "";
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (z2) {
                f2 = 1.0f;
            }
            y2 y2VarB = androidx.compose.animation.core.e.b(f2, null, "button_shadow_alpha", null, i0Var, 3072, 22);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(n2.e(nVar, 1.0f), 2.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            z2 z2Var = s.f37745a;
            ((ThemeType) i0Var.k(z2Var)).getClass();
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            ((ThemeType) i0Var.k(z2Var)).getClass();
            y yVar = new y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, fVar, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, defpackage.w.D("Confirm ", str, "& proceed"), (String) null, hVar, function0, 1280);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarL2 = in.swiggy.android.menu.header.s.l(androidx.compose.foundation.layout.k.k(nVar, 16.0f), "confirm_and_proceed_button");
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new com.mixpanel.android.sessionreplay.models.a(27);
                i0Var.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(yVar, h2.g(androidx.compose.ui.semantics.r.b(qVarL2, false, (Function1) objU), "confirm_and_proceed_button"), null, null, null, null, i0Var, 0, 60);
            i0Var = i0Var;
            if (((Number) y2VarB.getValue()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i0Var.j0(-1631390140);
                androidx.compose.ui.q qVarG = n2.g(n2.e(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -4.0f, 1, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.b)), 1.0f), 4.0f);
                a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(a0.f7014j, i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM, new a0(wVar.l1())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
                boolean zG = i0Var.g(y2VarB);
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    objU2 = new defpackage.r(y2VarB, 3);
                    i0Var.t0(objU2);
                }
                z3 = false;
                r.a(androidx.compose.ui.graphics.i0.h(qVarC, (Function1) objU2), i0Var, 0);
            } else {
                z3 = false;
                i0Var.j0(-1650229894);
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.header.a(z, fVar, z2, function0, i2);
        }
    }

    public static final void b(float f2, androidx.compose.ui.q qVar, float f3, androidx.compose.ui.graphics.z0 z0Var, androidx.compose.runtime.m mVar, int i2, int i3) {
        float f4;
        int i4;
        androidx.compose.ui.graphics.z0 z0Var2;
        float f5;
        androidx.compose.ui.graphics.z0 z0VarB;
        float f6;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-659759366);
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 = i2 | 384;
            f4 = f3;
        } else if ((i2 & 384) == 0) {
            f4 = f3;
            i4 = (i0Var.d(f4) ? 256 : 128) | i2;
        } else {
            f4 = f3;
            i4 = i2;
        }
        int i6 = i4 | 1024;
        if (i0Var.Z(i6 & 1, (i6 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                float f7 = i5 != 0 ? 16.0f : f4;
                i0Var.j0(49132942);
                x xVar = (x) i0Var.k(in.swiggy.android.dls.compose.theme.y.f44895a);
                i0Var.s(false);
                xVar.getClass();
                z0VarB = androidx.compose.foundation.shape.g.b(8.0f);
                f6 = f7;
            } else {
                i0Var.c0();
                f6 = f4;
                z0VarB = z0Var;
            }
            i0Var.t();
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(qVar, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f), f2);
            qVarG.getClass();
            z0VarB.getClass();
            r.a(androidx.compose.ui.j.a(qVarG, t1.a(), new v(z0VarB, 10)), i0Var, 0);
            z0Var2 = z0VarB;
            f5 = f6;
        } else {
            i0Var.c0();
            z0Var2 = z0Var;
            f5 = f4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(f2, qVar, f5, z0Var2, i2, i3);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, in.swiggy.address.v5.ui.k kVar, in.swiggy.address.v5.actionHandler.a aVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        float f2;
        androidx.compose.ui.graphics.z0 z0VarB;
        long jA;
        qVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-607143476);
        int i3 = (i0Var2.g(qVar) ? 4 : 2) | i2 | (i0Var2.i(kVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(aVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.ui.q qVarK = androidx.compose.ui.n.b;
            if (z) {
                qVarK = androidx.compose.foundation.layout.z2.k(qVarK);
            }
            androidx.compose.ui.q qVar2 = qVarK;
            if (z) {
                i0Var2.j0(650681262);
                i0Var2.s(false);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                i0Var2.j0(650682226);
                i0Var2.j0(281608028);
                z zVar = (z) i0Var2.k(in.swiggy.android.dls.compose.theme.a0.f44656a);
                i0Var2.s(false);
                zVar.getClass();
                i0Var2.s(false);
                f2 = 9.0f;
            }
            float f3 = f2;
            if (z) {
                i0Var2.j0(650683578);
                i0Var2.s(false);
                z0VarB = androidx.compose.ui.graphics.i0.b;
            } else {
                i0Var2.j0(650684250);
                i0Var2.j0(1043118094);
                d0 d0Var = (d0) i0Var2.k(e0.f44707a);
                i0Var2.s(false);
                d0Var.getClass();
                z0VarB = androidx.compose.foundation.shape.g.b(16.0f);
                i0Var2.s(false);
            }
            androidx.compose.ui.graphics.z0 z0Var = z0VarB;
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(s.f37745a));
            if (zF) {
                i0Var2.j0(650691933);
                i0Var2.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(650692849);
                i0Var2.s(false);
                jA = a0.f7009e;
            }
            i0Var = i0Var2;
            u.b(qVar, z0Var, jA, 0L, null, f3, androidx.compose.runtime.internal.g.d(-1972773360, new androidx.compose.material.x(qVar2, kVar, zF, aVar, z), i0Var2), i0Var, (i4 & 14) | 1572864, 24);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(qVar, kVar, aVar, z, i2, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    public static final void d(in.swiggy.address.v5.ui.k kVar, in.swiggy.address.v5.actionHandler.a aVar, boolean z, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        ?? r5;
        androidx.compose.ui.n nVar;
        i0 i0Var2;
        boolean z3;
        androidx.compose.foundation.lazy.d0 d0Var;
        Object obj;
        i0 i0Var3;
        Object obj2;
        h1 h1Var;
        h1 h1Var2;
        i0 i0Var4;
        Object obj3;
        Object obj4;
        Object obj5;
        i0 i0Var5 = (i0) mVar;
        i0Var5.l0(-1873480786);
        int i3 = 4;
        int i4 = i2 | (i0Var5.i(kVar) ? 4 : 2) | (i0Var5.i(aVar) ? 32 : 16) | (i0Var5.h(z2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var5.Z(i4 & 1, (i4 & 1043) != 1042)) {
            androidx.compose.foundation.lazy.d0 d0VarA = g0.a(0, 0, i0Var5, 3);
            List list = kVar.f29063g;
            boolean z4 = kVar.f29060d;
            in.swiggy.address.ui.map.data.c cVar = kVar.f29064h;
            h1 h1VarW = t.w(list, i0Var5);
            h1 h1VarW2 = t.w(cVar != null ? cVar.f28924a : null, i0Var5);
            h1 h1VarW3 = t.w(aVar, i0Var5);
            Object objU = i0Var5.U();
            Object obj6 = androidx.compose.runtime.l.f6605a;
            Object obj7 = objU;
            if (objU == obj6) {
                Object objP = t.p(Boolean.FALSE);
                i0Var5.t0(objP);
                obj7 = objP;
            }
            h1 h1Var3 = (h1) obj7;
            Object objU2 = i0Var5.U();
            Object obj8 = objU2;
            if (objU2 == obj6) {
                Object objP2 = t.p(null);
                i0Var5.t0(objP2);
                obj8 = objP2;
            }
            h1 h1Var4 = (h1) obj8;
            Object objU3 = i0Var5.U();
            Object obj9 = objU3;
            if (objU3 == obj6) {
                Object objH = t.h(new androidx.compose.foundation.lazy.e(d0VarA, i3));
                i0Var5.t0(objH);
                obj9 = objH;
            }
            y2 y2Var = (y2) obj9;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var5, 0);
            int iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM = i0Var5.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var5, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD, function5);
            com.google.android.gms.dynamite.f.p0(i0Var5).getClass();
            androidx.compose.ui.q qVarH = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)));
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var5, 0);
            int iHashCode2 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, qVarH);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var5, function4, i0Var5, function1);
            androidx.compose.runtime.j.r(i0Var5, qVarD2, function5);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(11.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var5, 54);
            int iHashCode3 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var5.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var5, qVarO);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var5, function4, i0Var5, function1);
            androidx.compose.runtime.j.r(i0Var5, qVarD3, function5);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_pin_24dp), "Location Icon", null, z2 ? IconColor.COLOR_PRIMARY : IconColor.SPECIAL_BUTTON_TEXT, false, i0Var5, 48, 20);
            com.facebook.internal.x.g(kVar.f29058a, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(nVar2)), 1, null, 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8096);
            i0 i0Var6 = i0Var5;
            i0Var6.s(true);
            if (z4) {
                i0Var6.j0(-1764802432);
                b(36.0f, n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 54, 12);
                r5 = 0;
                i0Var6.s(false);
                nVar = nVar2;
                i0Var2 = i0Var6;
            } else {
                r5 = 0;
                i0Var6.j0(-1764609581);
                nVar = nVar2;
                com.facebook.internal.x.g(kVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, com.swiggy.gandalf.widgets.v2.h.j(i0Var6, com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(nVar2)), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), 2, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8096);
                i0 i0Var7 = i0Var6;
                i0Var7.s(false);
                i0Var2 = i0Var7;
            }
            i0Var2.s(true);
            n.a(kVar.f29061e, i0Var2, r5);
            if (kVar.f29062f.f29054a) {
                i0Var2.j0(1406625534);
                if (list.isEmpty()) {
                    d0Var = d0VarA;
                    obj = obj6;
                    i0Var2.j0(1395116970);
                    i0Var4 = i0Var2;
                } else {
                    i0Var2.j0(1406678575);
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(nVar, r5, new androidx.compose.foundation.lazy.grid.o(8));
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.o(qVarB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 128.0f);
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(8.0f, true, new c0((boolean) r5));
                    com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                    c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7);
                    boolean zI = i0Var2.i(kVar) | i0Var2.i(aVar);
                    Object objU4 = i0Var2.U();
                    if (zI) {
                        obj4 = obj6;
                    } else {
                        obj4 = obj6;
                        obj5 = objU4;
                        if (objU4 == obj4) {
                        }
                        Function1 function6 = (Function1) obj5;
                        i0 i0Var8 = i0Var2;
                        obj = obj4;
                        androidx.compose.foundation.lazy.s.a(qVarG, d0VarA, c2VarC, hVar, null, null, false, null, function6, i0Var8, 0, 488);
                        d0Var = d0VarA;
                        i0Var4 = i0Var8;
                    }
                    Object p0Var = new p0(4, kVar, aVar);
                    i0Var2.t0(p0Var);
                    obj5 = p0Var;
                    Function1 function7 = (Function1) obj5;
                    i0 i0Var9 = i0Var2;
                    obj = obj4;
                    androidx.compose.foundation.lazy.s.a(qVarG, d0VarA, c2VarC, hVar, null, null, false, null, function7, i0Var9, 0, 488);
                    d0Var = d0VarA;
                    i0Var4 = i0Var9;
                }
                i0Var4.s(r5);
                in.swiggy.android.dls.compose.superbutton.f fVar = z4 ? in.swiggy.android.dls.compose.superbutton.d.f44487a : in.swiggy.android.dls.compose.superbutton.e.f44492a;
                boolean z5 = cVar != null ? 1 : r5;
                boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
                boolean zI2 = i0Var4.i(aVar);
                Object objU5 = i0Var4.U();
                if (zI2 || objU5 == obj) {
                    z3 = true;
                    Object dVar2 = new d(aVar, true ? 1 : 0);
                    i0Var4.t0(dVar2);
                    obj3 = dVar2;
                } else {
                    z3 = true;
                    obj3 = objU5;
                }
                a(z5, fVar, zBooleanValue, (Function0) obj3, i0Var4, 0);
                i0Var3 = i0Var4;
            } else {
                z3 = true;
                d0Var = d0VarA;
                obj = obj6;
                i0Var2.j0(1395116970);
                i0Var3 = i0Var2;
            }
            i0Var3.s(r5);
            i0Var3.s(z3);
            String str = cVar != null ? cVar.f28924a : null;
            boolean zG = i0Var3.g(d0Var) | i0Var3.i(kVar);
            Object objU6 = i0Var3.U();
            if (zG || objU6 == obj) {
                obj2 = obj;
                Object mapInfoCardKt$MapInfoCardContent$2$1 = new MapInfoCardKt$MapInfoCardContent$2$1(kVar, d0Var, h1Var3, h1Var4, null);
                h1Var = h1Var3;
                h1Var2 = h1Var4;
                i0Var3.t0(mapInfoCardKt$MapInfoCardContent$2$1);
                objU6 = mapInfoCardKt$MapInfoCardContent$2$1;
            } else {
                obj2 = obj;
                h1Var = h1Var3;
                h1Var2 = h1Var4;
            }
            androidx.compose.runtime.j.i(str, list, (Function2) objU6, i0Var3);
            boolean zG2 = i0Var3.g(d0Var) | i0Var3.g(h1VarW) | i0Var3.g(r3) | i0Var3.g(r4);
            Object objU7 = i0Var3.U();
            if (zG2 || objU7 == obj2) {
                Object mapInfoCardKt$MapInfoCardContent$3$1 = new MapInfoCardKt$MapInfoCardContent$3$1(d0Var, h1Var, h1Var2, h1VarW, h1VarW2, h1VarW3, null);
                i0Var3.t0(mapInfoCardKt$MapInfoCardContent$3$1);
                objU7 = mapInfoCardKt$MapInfoCardContent$3$1;
            }
            androidx.compose.runtime.j.g(i0Var3, d0Var, (Function2) objU7);
            i0Var = i0Var3;
        } else {
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.d0(kVar, aVar, z, z2, i2);
        }
    }

    public static final void e(int i2, androidx.compose.runtime.m mVar, boolean z) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1206330381);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1, nVar);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), eVar, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_pin_24dp), "Location Icon", null, z ? IconColor.COLOR_PRIMARY : IconColor.SPECIAL_BUTTON_TEXT, false, i0Var, 48, 20);
            i0Var = i0Var;
            b(24.0f, n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 438, 8);
            i0Var.s(true);
            b(24.0f, n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 54, 12);
            i0Var.s(true);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.address.searchLocation.ui.addressComponent.e(8);
                i0Var.t0(objU);
            }
            a(false, in.swiggy.android.dls.compose.superbutton.d.f44487a, false, (Function0) objU, i0Var, 3462);
            i4 = 1;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.d(z, i2, i4);
        }
    }

    public static final void f(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, boolean z) {
        long jS0;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1951169344);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        int i4 = i3 | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            if (z) {
                i0Var.j0(-1826964295);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jS0 = wVar.S0();
                i0Var.s(false);
            } else {
                i0Var.j0(-1826963125);
                i0Var.s(false);
                jS0 = a0.f7014j;
            }
            long jC = z ? a0.f7014j : a0.c(0.15f, androidx.compose.ui.graphics.i0.c(4278322700L), 14);
            TextColor textColor = z ? TextColor.TEXT_COLOR_BUTTON_SECONDARY : TextColor.TEXT_COLOR_OVERLAY_SMALL_HEADING;
            androidx.compose.ui.q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(qVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarJ, androidx.compose.foundation.shape.g.b(12.0f)), jS0, androidx.compose.ui.graphics.i0.b);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD, 1.0f, jC, androidx.compose.foundation.shape.g.b(12.0f));
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarF, 16.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(str, z ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY2_NEUTRAL_MEDIUM, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i4 >> 3) & 14, 0, 8184);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(z, str, qVar, i2);
        }
    }
}
