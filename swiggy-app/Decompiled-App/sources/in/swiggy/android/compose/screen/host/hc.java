package in.swiggy.android.compose.screen.host;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f35015a = androidx.compose.ui.graphics.a0.c(0.45f, androidx.compose.ui.graphics.a0.f7009e, 14);
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    public static final void a(String str, boolean z, int i2, float f2, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        String str2;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.n nVar;
        ?? r0;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(828641010);
        int i4 = i3 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.e(i2) ? 256 : 128) | (i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function0) ? 16384 : 8192) | (i0Var2.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.menu.c.menu_fab_content_description);
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(36.0f, androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(in.swiggy.android.widget.compose.kit.e.j(qVar, "menu_ctegory_fab_item"), z ? 98.0f : 74.0f), z ? 64.0f : 74.0f), 4.0f, androidx.compose.foundation.shape.g.b(36.0f), false, 0L, 0L, 28), i0Var2, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(androidx.compose.foundation.p.d(qVarI, wVar.B(), androidx.compose.ui.graphics.i0.b), false, null, null, null, function0, 15);
            boolean zG = i0Var2.g(strA);
            Object objU = i0Var2.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new s3(strA, 8);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.semantics.r.b(qVarK, false, (Function1) objU), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
            if (z) {
                i0Var2.j0(1869940614);
                nVar = nVar2;
                r0 = 1;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.menu.a.ic_guiltfree_fab, i0Var2, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.menu.c.menu_fab_brand_icon_content_description), androidx.compose.foundation.layout.n2.p(nVar2, 67.0f, 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 392, 120);
                i0Var2.s(false);
            } else {
                nVar = nVar2;
                r0 = 1;
                i0Var2.j0(1870457167);
                b(f2, i2, (i4 >> 6) & 126, i0Var2);
                i0Var2.s(false);
            }
            androidx.compose.foundation.layout.n1.a(i0Var2, androidx.compose.foundation.layout.n2.g(nVar, 4.0f));
            str2 = str;
            String upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            com.facebook.internal.x.g(upperCase, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -2.0f, r0, nVar), 1, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            i0Var3.s(r0);
            i0Var3.s(r0);
            i0Var = i0Var3;
        } else {
            str2 = str;
            i0Var2.c0();
            i0Var = i0Var2;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new cc(str2, z, i2, f2, function0, qVar, i3);
        }
    }

    public static final void b(final float f2, final int i2, final int i3, androidx.compose.runtime.m mVar) {
        int i4;
        Object menuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1;
        com.airbnb.lottie.compose.f fVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1937057085);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.d(f2) ? 32 : 16;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            com.airbnb.lottie.j value = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_fab_lottie.lottie"), null, i0Var, 6, 62).getValue();
            com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var);
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(Float.valueOf(f2), i0Var);
            androidx.compose.ui.q qVarP = androidx.compose.foundation.layout.n2.p(androidx.compose.ui.n.b, 28.0f, 24.0f);
            if (value != null) {
                i0Var.j0(313441302);
                Integer numValueOf = Integer.valueOf(i2);
                boolean zG = i0Var.g(fVarB) | ((i4 & 14) == 4) | i0Var.i(value) | i0Var.g(h1VarW);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zG || objU == w0Var) {
                    fVar = fVarB;
                    menuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1 = new MenuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1(i2, fVar, value, h1VarW, null);
                    i0Var.t0(menuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1);
                } else {
                    menuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1 = objU;
                    fVar = fVarB;
                }
                androidx.compose.runtime.j.i(value, numValueOf, (Function2) menuFloatingCategoryFabKt$MenuFabCollapsedIcon$1$1, i0Var);
                boolean zG2 = i0Var.g(fVar);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new d(fVar, 5);
                    i0Var.t0(objU2);
                }
                com.airbnb.lottie.compose.c.c(value, (Function0) objU2, qVarP, false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 384, 0, 131064);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                i0Var.j0(314045833);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.compose.menu.a.ic_browse_menu_compose, i0Var, 0), null, qVarP, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.dc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    hc.b(f2, i2, iT, (androidx.compose.runtime.m) obj);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(wb wbVar, Function1 function1, androidx.compose.foundation.lazy.d0 d0Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.foundation.lazy.d0 d0Var2 = d0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-935323594);
        int i3 = i2 | (i0Var.i(wbVar) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.g(d0Var2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z = wbVar.b;
            androidx.compose.runtime.y2 y2VarA = androidx.compose.animation.core.e.a(z ? 4.0f : 0.0f, androidx.compose.animation.core.c.i(z ? 140 : 80, 0, null, 6), null, i0Var, 0, 12);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(20.0f, androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 324.0f, 1, androidx.compose.foundation.layout.n2.s(nVar, 296.0f)), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a, androidx.compose.foundation.shape.g.b(20.0f), false, 0L, 0L, 28), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarI, wVar.B(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.c2 c2Var = new androidx.compose.foundation.layout.c2(16.0f, 20.0f, 16.0f, 20.0f);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, new androidx.appcompat.app.c0(false));
            boolean zI = i0Var.i(wbVar) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new t7(12, wbVar, function1);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.lazy.s.a(qVarE, d0Var2, c2Var, hVar, null, null, false, null, (Function1) objU, i0Var, ((i3 >> 3) & 112) | 24966, 488);
            d0Var2 = d0Var2;
            f(d0Var2, androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 1, androidx.compose.foundation.layout.w.f3660a.b(nVar)), i0Var, (i3 >> 6) & 14);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ja(wbVar, function1, d0Var2, i2, 3);
        }
    }

    public static final void d(vb vbVar, boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        Function0 function1;
        boolean z2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1723176750);
        int i3 = i2 | (i0Var2.g(vbVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            boolean zI = ((i3 & 896) == 256) | i0Var2.i(view);
            Object objU = i0Var2.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new t8(4, view, function0);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(qVarE, false, null, null, null, (Function0) objU, 15), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(fVar2, fVar, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.j2.a(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 5);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                function1 = function2;
                i0Var2.l(function1);
            } else {
                function1 = function2;
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(fVar2, androidx.compose.ui.b.f6887j, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function7);
            String str = vbVar.b;
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
            }
            Function0 function8 = function1;
            com.facebook.internal.x.g(str, z ? TextStyleV2.SUBHEADING1_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_REGULAR, z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, new androidx.compose.foundation.layout.r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
            if (vbVar.f35805f) {
                com.swiggy.assure.v1.x0.t(i0Var2, 208402309, nVar, 8.0f, i0Var2);
                z2 = false;
                e(i0Var2, 0);
            } else {
                z2 = false;
                i0Var2.j0(189000246);
            }
            i0Var2.s(z2);
            i0Var2.s(true);
            i0Var2.s(true);
            androidx.compose.foundation.layout.n1.a(i0Var2, androidx.compose.foundation.layout.n2.s(nVar, 16.0f));
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.u(20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 5);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function8);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function4);
            androidx.activity.a.u(iHashCode4, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function7);
            com.facebook.internal.x.g(String.valueOf(vbVar.f35802c), z ? TextStyleV2.SUBHEADING1_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_REGULAR, z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8104);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(vbVar, z, function0, i2, 4);
        }
    }

    public static final void e(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1764709307);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.n.b, androidx.compose.foundation.shape.g.b(4.0f));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarA, androidx.compose.ui.graphics.a0.c(0.3f, wVar.Q1(), 14), androidx.compose.ui.graphics.i0.b), 4.0f, 2.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g("NEW", TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597878, 0, 8104);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 25);
        }
    }

    public static final void f(androidx.compose.foundation.lazy.d0 d0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-784013414);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(d0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).v0(24.0f);
            androidx.compose.runtime.y2 y2VarB = androidx.compose.animation.core.e.b(d0Var.f3764j.a() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.animation.core.c.i(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, 0, null, 6), "menuFabScrollbarAlpha", null, i0Var, 3120, 20);
            boolean zD = i0Var.d(fV0) | ((i3 & 14) == 4) | i0Var.g(y2VarB);
            Object objU = i0Var.U();
            int i4 = 3;
            if (zD || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.gestures.q1(d0Var, fV0, y2VarB, i4);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.f2.c(qVar, (Function1) objU, i0Var, (i3 >> 3) & 14);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(d0Var, qVar, i2, 21);
        }
    }

    public static final void g(final wb wbVar, final Function0 function0, final Function0 function1, final Function1 function2, final androidx.compose.ui.q qVar, final androidx.compose.runtime.y2 y2Var, final float f2, final Function2 function3, androidx.compose.runtime.m mVar, final int i2) {
        Function0 function4;
        Function1 function5;
        androidx.compose.runtime.y2 y2Var2;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.y1 y1VarW;
        Function2 function6;
        wbVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        y2Var.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(168885670);
        int i3 = i2 | (i0Var2.i(wbVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192) | (i0Var2.g(y2Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.d(f2) ? 1048576 : 524288) | (i0Var2.i(function3) ? 8388608 : 4194304);
        if (i0Var2.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            if (wbVar.f35840a) {
                function4 = function0;
                View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(0, 0, i0Var2, 3);
                float fJ = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.spacing_large);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function7 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function7);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                boolean z = (i3 & 29360128) == 8388608;
                Object objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z || objU == w0Var) {
                    objU = new ka(4, function3);
                    i0Var2.t0(objU);
                }
                androidx.compose.ui.q qVarG = in.swiggy.android.widget.compose.kit.e.g(true, (Function1) objU, i0Var2, 6);
                String str = wbVar.f35841c;
                boolean z2 = wbVar.f35845g;
                int i4 = wbVar.f35843e;
                float f3 = wbVar.f35844f;
                boolean zI = i0Var2.i(view) | ((i3 & 112) == 32);
                Object objU2 = i0Var2.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new t8(5, view, function4);
                    i0Var2.t0(objU2);
                }
                Function0 function8 = (Function0) objU2;
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6886i;
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.z2.k(wVar.a(qVarG, gVar)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ, f2, 3);
                int i5 = i3 & 458752;
                boolean z3 = i5 == 131072;
                Object objU3 = i0Var2.U();
                if (z3 || objU3 == w0Var) {
                    objU3 = new h5(y2Var, 3);
                    i0Var2.t0(objU3);
                }
                a(str, z2, i4, f3, function8, androidx.compose.foundation.layout.n1.f(qVarO, (Function1) objU3), i0Var2, 0);
                y2Var2 = y2Var;
                androidx.compose.animation.o.d(wbVar.b, androidx.compose.foundation.layout.n2.f3607c, androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(280, 0, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(280, 0, null, 6), 2), null, androidx.compose.runtime.internal.g.d(857043972, new c(function3, view, function1), i0Var2), i0Var2, 200112, 16);
                boolean z4 = wbVar.b;
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.z2.k(wVar.a(androidx.compose.ui.n.b, gVar)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ, f2, 3);
                boolean z5 = i5 == 131072;
                Object objU4 = i0Var2.U();
                if (z5 || objU4 == w0Var) {
                    objU4 = new h5(y2Var2, 4);
                    i0Var2.t0(objU4);
                }
                function5 = function2;
                i0Var = i0Var2;
                androidx.compose.animation.o.d(z4, androidx.compose.foundation.layout.n1.f(qVarO2, (Function1) objU4), androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(140, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 1.0f)).a(androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(140, 0, null, 6), 2)), androidx.compose.animation.c0.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 1.0f), androidx.compose.animation.core.c.i(220, 0, null, 6)).a(androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(220, 0, null, 6), 2)), null, androidx.compose.runtime.internal.g.d(641013691, new c(wbVar, function5, d0VarA, 2), i0Var2), i0Var, 196608, 16);
                i0Var.s(true);
            } else {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i6 = 0;
                function6 = new Function2(wbVar, function0, function1, function2, qVar, y2Var, f2, function3, i2, i6) { // from class: in.swiggy.android.compose.screen.host.bc

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f34693a;
                    public final /* synthetic */ wb b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Function0 f34694c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ Function0 f34695d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function1 f34696e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.q f34697f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.runtime.y2 f34698g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ float f34699h;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    public final /* synthetic */ Function2 f34700i;

                    {
                        this.f34693a = i6;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f34693a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(1);
                                hc.g(this.b, this.f34694c, this.f34695d, this.f34696e, this.f34697f, this.f34698g, this.f34699h, this.f34700i, (androidx.compose.runtime.m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(1);
                                hc.g(this.b, this.f34694c, this.f34695d, this.f34696e, this.f34697f, this.f34698g, this.f34699h, this.f34700i, (androidx.compose.runtime.m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function6;
        }
        function4 = function0;
        function5 = function2;
        y2Var2 = y2Var;
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i7 = 1;
            final Function1 function9 = function5;
            final Function0 function10 = function4;
            final androidx.compose.runtime.y2 y2Var3 = y2Var2;
            function6 = new Function2(wbVar, function10, function1, function9, qVar, y2Var3, f2, function3, i2, i7) { // from class: in.swiggy.android.compose.screen.host.bc

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f34693a;
                public final /* synthetic */ wb b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f34694c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f34695d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f34696e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f34697f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.y2 f34698g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ float f34699h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function2 f34700i;

                {
                    this.f34693a = i7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f34693a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            hc.g(this.b, this.f34694c, this.f34695d, this.f34696e, this.f34697f, this.f34698g, this.f34699h, this.f34700i, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            hc.g(this.b, this.f34694c, this.f34695d, this.f34696e, this.f34697f, this.f34698g, this.f34699h, this.f34700i, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function6;
        }
    }
}
