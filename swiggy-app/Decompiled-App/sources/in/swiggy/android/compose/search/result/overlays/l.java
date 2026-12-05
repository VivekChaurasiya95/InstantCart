package in.swiggy.android.compose.search.result.overlays;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.b3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f37072a = new i(new AccelerateDecelerateInterpolator(), 2);
    public static final i b = new i(new DecelerateInterpolator(), 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f37073c = new j(new AccelerateInterpolator(), 0);

    /* JADX WARN: Code duplicated, block: B:47:0x022a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0277  */
    /* JADX WARN: Code duplicated, block: B:53:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x02d6 A[LOOP:0: B:57:0x02d0->B:59:0x02d6, LOOP_END] */
    public static final void a(m mVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar2, int i2) {
        w0 w0Var;
        Object objU;
        Object objU2;
        Iterator it;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(-1935045685);
        int i3 = i2 | (i0Var.i(mVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        int i4 = 18;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean zG = i0Var.g(mVar);
            Object objU3 = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU3 == w0Var2) {
                objU3 = defpackage.w.d(i0Var);
            }
            androidx.compose.ui.focus.r rVar = (androidx.compose.ui.focus.r) objU3;
            boolean zI = i0Var.i(mVar) | i0Var.g(rVar);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var2) {
                objU4 = new SearchCategoriesKt$CategoriesPopupContent$1$1(mVar, rVar, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var, mVar, (Function2) objU4);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.a(qVar, fVarB), "category_popup");
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(qVarJ, jQ1, u0Var), 1.0f, androidx.compose.ui.graphics.i0.b(mVar.f37084d), fVarB);
            Object objU5 = i0Var.U();
            if (objU5 == w0Var2) {
                objU5 = new le(i4);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF, false, (Function1) objU5);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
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
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = mVar.f37082a;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(new r1(1.0f, true), 16.0f, 16.0f, 16.0f, 14.0f);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var2) {
                objU6 = new le(19);
                i0Var.t0(objU6);
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarN, (Function1) objU6), EntityTileTextContainer.TITLE), 1, null, 2, true, null, false, null, null, null, i0Var, 14180784, 0, 7968);
            i0Var = i0Var;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_12dp, i0Var, 0);
            String str2 = mVar.b;
            androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(in.swiggy.android.dls.compose.theme.a.m0, 5);
            androidx.compose.ui.q qVarC = androidx.compose.ui.focus.t.c(n2.o(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 14.0f), rVar);
            boolean zI2 = i0Var.i(mVar);
            Object objU7 = i0Var.U();
            if (zI2) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU7 == w0Var) {
                }
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.k(qVarC, false, null, null, null, (Function0) objU7, 15), "close_button");
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new le(20);
                    i0Var.t0(objU);
                }
                androidx.compose.foundation.p.a(cVarA0, str2, androidx.compose.ui.semantics.r.b(qVarJ2, false, (Function1) objU), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var, 8, 56);
                i0Var.s(true);
                n1.a(i0Var, androidx.compose.foundation.p.d(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), 1.0f), "divider"), in.swiggy.android.dls.compose.theme.a.o0, u0Var));
                androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(f2.g(nVar, f2.f(i0Var), true), "recyclerView");
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new le(21);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarJ3, false, (Function1) objU2);
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarB2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                i0Var.j0(-165466737);
                it = mVar.f37083c.iterator();
                while (it.hasNext()) {
                    d((p) it.next(), mVar.f37085e, mVar.f37086f, i0Var, 0);
                }
                a1.x(i0Var, false, true, true);
            }
            objU7 = new in.swiggy.android.compose.cartcrouton.f(mVar, 9);
            i0Var.t0(objU7);
            androidx.compose.ui.q qVarJ4 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.p.k(qVarC, false, null, null, null, (Function0) objU7, 15), "close_button");
            objU = i0Var.U();
            if (objU == w0Var) {
                objU = new le(20);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.p.a(cVarA0, str2, androidx.compose.ui.semantics.r.b(qVarJ4, false, (Function1) objU), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var, 8, 56);
            i0Var.s(true);
            n1.a(i0Var, androidx.compose.foundation.p.d(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), 1.0f), "divider"), in.swiggy.android.dls.compose.theme.a.o0, u0Var));
            androidx.compose.ui.q qVarJ5 = in.swiggy.android.widget.compose.kit.e.j(f2.g(nVar, f2.f(i0Var), true), "recyclerView");
            objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new le(21);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarJ5, false, (Function1) objU2);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarB3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            i0Var.j0(-165466737);
            it = mVar.f37083c.iterator();
            while (it.hasNext()) {
                d((p) it.next(), mVar.f37085e, mVar.f37086f, i0Var, 0);
            }
            a1.x(i0Var, false, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.j0(mVar, qVar, i2, 2);
        }
    }

    public static final void b(m mVar, boolean z, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        Object searchCategoriesKt$SearchCategoriesPopup$1$1;
        boolean z2;
        boolean z3;
        boolean z4;
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(1790904433);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zG = i0Var.g(mVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            boolean zG2 = i0Var.g(mVar);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU2;
            int integer = ((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources().getInteger(R.integer.config_shortAnimTime);
            h1 h1VarW = androidx.compose.runtime.t.w(mVar, i0Var);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function1, i0Var);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = i0Var.i(mVar) | i0Var.i(bVar) | ((i3 & 112) == 32) | i0Var.i(bVar2) | i0Var.e(integer) | i0Var.g(h1VarW2);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                searchCategoriesKt$SearchCategoriesPopup$1$1 = new SearchCategoriesKt$SearchCategoriesPopup$1$1(mVar, z, bVar, bVar2, integer, h1VarW2, null);
                i0Var.t0(searchCategoriesKt$SearchCategoriesPopup$1$1);
            } else {
                searchCategoriesKt$SearchCategoriesPopup$1$1 = objU3;
            }
            androidx.compose.runtime.j.i(mVar, boolValueOf, (Function2) searchCategoriesKt$SearchCategoriesPopup$1$1, i0Var);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarThen = qVar.then(k0Var);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            if (mVar != null) {
                i0Var.j0(1253181306);
                WeakHashMap weakHashMap = y2.v;
                androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.c.j(k0Var, new r2(com.moengage.core.internal.utils.a.q(i0Var).f3697f, com.moengage.core.internal.utils.a.q(i0Var).f3696e));
                boolean zI2 = i0Var.i(bVar);
                Object objU4 = i0Var.U();
                if (zI2 || objU4 == w0Var) {
                    objU4 = new g(bVar, 0);
                    i0Var.t0(objU4);
                }
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.graphics.i0.h(qVarJ, (Function1) objU4), in.swiggy.android.dls.compose.theme.a.l0, u0Var);
                Object objU5 = i0Var.U();
                if (objU5 == w0Var) {
                    objU5 = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU5;
                boolean zG3 = i0Var.g(h1VarW);
                Object objU6 = i0Var.U();
                if (zG3 || objU6 == w0Var) {
                    objU6 = new androidx.compose.foundation.lazy.o(17, h1VarW);
                    i0Var.t0(objU6);
                }
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarD2, lVar, null, false, null, null, (Function0) objU6, 28);
                Object objU7 = i0Var.U();
                if (objU7 == w0Var) {
                    objU7 = new le(22);
                    i0Var.t0(objU7);
                }
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU7), "category_tint");
                z2 = false;
                androidx.compose.foundation.layout.r.a(qVarJ2, i0Var, 0);
            } else {
                z2 = false;
                i0Var.j0(1243046135);
            }
            i0Var.s(z2);
            if (mVar == null || !z) {
                z3 = false;
                i0Var.j0(1243046135);
            } else {
                i0Var.j0(1253842288);
                androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
                WeakHashMap weakHashMap2 = y2.v;
                androidx.compose.ui.q qVarO = z2.o(qVarE, com.moengage.core.internal.utils.a.q(i0Var).f3697f);
                boolean zI3 = i0Var.i(bVar);
                Object objU8 = i0Var.U();
                if (zI3 || objU8 == w0Var) {
                    objU8 = new g(bVar, 2);
                    i0Var.t0(objU8);
                }
                androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU8), in.swiggy.android.dls.compose.theme.a.l0, u0Var);
                Object objU9 = i0Var.U();
                if (objU9 == w0Var) {
                    objU9 = new le(23);
                    i0Var.t0(objU9);
                }
                z3 = false;
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarD3, (Function1) objU9), i0Var, 0);
            }
            i0Var.s(z3);
            if (mVar != null) {
                i0Var.j0(1254234562);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                int i4 = ((View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f)).getResources().getDisplayMetrics().widthPixels;
                float f2 = i4;
                float fN0 = dVar.n0((int) (0.86f * f2));
                boolean zE = i0Var.e(i4) | i0Var.g(dVar);
                Object objU10 = i0Var.U();
                if (zE || objU10 == w0Var) {
                    objU10 = new androidx.compose.ui.unit.k((((long) ((int) (f2 * 0.07f))) << 32) | (((long) dVar.S(64.0f)) & 4294967295L));
                    i0Var.t0(objU10);
                }
                com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-547882205, new h(mVar, ((androidx.compose.ui.unit.k) objU10).f8732a, fN0, bVar2, z, 0), i0Var), i0Var, 54);
                z4 = false;
            } else {
                z4 = false;
                i0Var.j0(1243046135);
            }
            i0Var.s(z4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(mVar, z, function1, qVar, i2, 4);
        }
    }

    public static final void c(o oVar, Function0 function0, String str, Function0 function1, androidx.compose.ui.q qVar, TextColor textColor, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        Object obj;
        TextColor textColor2;
        androidx.compose.ui.n nVar;
        TextColor textColor3;
        boolean z;
        boolean z2;
        oVar.getClass();
        function0.getClass();
        str.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(409832845);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(function1) ? 2048 : 1024;
        }
        int i4 = i3 | 221184;
        int i5 = 0;
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            TextColor textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zI = ((i4 & 112) == 32) | ((i4 & 7168) == 2048) | i0Var2.i(view);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new in.swiggy.android.accounts.components.ui.header.m(function1, view, function0, 25);
                i0Var2.t0(objU);
            }
            h1 h1VarW = androidx.compose.runtime.t.w((Function0) objU, i0Var2);
            boolean zG = i0Var2.g(h1VarW);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new k(i5, h1VarW);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(nVar2, view, (PointerInputEventHandler) objU2);
            boolean zG2 = ((i4 & 14) == 4) | ((i4 & 896) == 256) | i0Var2.g(h1VarW);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new androidx.compose.foundation.i(18, oVar, str, h1VarW);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarA, (Function1) objU3), "header_text");
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, fVar, i0Var2, 54);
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
            String str2 = oVar.b;
            boolean z3 = oVar.f37096d;
            if (str2 == null) {
                i0Var2.j0(-463218681);
                textColor3 = textColor4;
                com.facebook.internal.x.g(oVar.f37094a, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor3, null, 1, null, 2, true, null, false, null, null, null, i0Var2, ((i4 >> 9) & 896) | 14180400, 0, 7976);
                i0Var = i0Var2;
                i0Var.s(false);
                z2 = true;
                nVar = nVar2;
            } else {
                nVar = nVar2;
                i0Var2.j0(-462832204);
                textColor3 = textColor4;
                com.facebook.internal.x.g(oVar.f37095c, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor3, null, 1, null, 0, true, null, false, null, null, null, i0Var2, ((i4 >> 9) & 896) | 12607536, 0, 8040);
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function2);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA2, function3);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
                androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_BOLD, textColor3, null, 1, null, 2, true, null, false, null, null, null, i0Var2, 14180352, 0, 5928);
                i0Var = i0Var2;
                if (z3) {
                    x0.t(i0Var, -1505194493, nVar, 4.0f, i0Var);
                    long j2 = in.swiggy.android.dls.compose.theme.a.f44644a;
                    androidx.compose.ui.q qVarP = n2.p(nVar, 11.0f, 6.0f);
                    boolean zF = i0Var.f(j2);
                    Object objU4 = i0Var.U();
                    if (zF || objU4 == w0Var) {
                        objU4 = new androidx.compose.foundation.text.c(j2, 9);
                        i0Var.t0(objU4);
                    }
                    z = false;
                    f2.c(qVarP, (Function1) objU4, i0Var, 0);
                } else {
                    z = false;
                    i0Var.j0(-1512889623);
                }
                i0Var.s(z);
                z2 = true;
                i0Var.s(true);
                i0Var.s(z);
            }
            i0Var.s(z2);
            obj = nVar;
            textColor2 = textColor3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            obj = qVar;
            textColor2 = textColor;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(oVar, function0, str, function1, obj, textColor2, i2, 8);
        }
    }

    public static final void d(p pVar, int i2, in.swiggy.android.commonapp.search.compose.result.r rVar, androidx.compose.runtime.m mVar, int i3) {
        p pVar2;
        long jB;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-405408306);
        int i4 = i3 | (i0Var.i(pVar) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.i(rVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zI = ((i4 & 896) == 256) | i0Var.i(view) | i0Var.i(pVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new in.swiggy.android.accounts.components.ui.header.m(rVar, view, pVar, 24);
                i0Var.t0(objU);
            }
            h1 h1VarW = androidx.compose.runtime.t.w((Function0) objU, i0Var);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            boolean zG = i0Var.g(h1VarW);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new k(1, h1VarW);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.input.pointer.f0.b(qVarE, view, pVar, (PointerInputEventHandler) objU2);
            boolean zI2 = i0Var.i(pVar) | i0Var.g(h1VarW);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.compose.search.result.l0(2, pVar, h1VarW);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU3), "popup_layout");
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = pVar.f37104f;
            androidx.compose.ui.graphics.i iVar = pVar.f37106h;
            boolean z = pVar.f37101c;
            in.swiggy.android.dls.imageloading.a aVar = pVar.f37105g;
            boolean zG2 = i0Var.g(iVar);
            Object objU4 = i0Var.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new androidx.compose.ui.graphics.painter.a(iVar);
                i0Var.t0(objU4);
            }
            in.swiggy.android.dls.compose.imagecard.g.b(str, aVar, n2.o(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), "category_image"), 32.0f), (androidx.compose.ui.graphics.painter.a) objU4, null, 72.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 1798144, 16256);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(new r1(1.0f, true), 16.0f, 12.0f, 8.0f, 12.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            pVar2 = pVar;
            com.facebook.internal.x.g(pVar.f37100a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, EntityTileTextContainer.TITLE), 1, null, 2, true, null, false, null, null, null, i0Var, 14180784, 0, 7968);
            com.facebook.internal.x.g(pVar2.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "subtitle"), 1, null, 2, true, null, false, null, null, null, i0Var, 14180784, 0, 7968);
            i0Var = i0Var;
            i0Var.s(true);
            androidx.compose.ui.q qVarO = n2.o(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), "radio_button"), 32.0f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.dls.i.ic_dropdown_radio_selected : in.swiggy.android.dls.i.ic_dropdown_radio_unselected, i0Var, 0);
            if (z) {
                jB = pVar2.f37102d ? in.swiggy.android.dls.compose.theme.a.P0 : in.swiggy.android.dls.compose.theme.a.f44644a;
            } else {
                jB = androidx.compose.ui.graphics.i0.b(i2);
            }
            androidx.compose.foundation.p.a(cVarA0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jB, 5), i0Var, 56, 60);
            i0Var.s(true);
            i0Var.s(true);
            if (pVar2.f37103e) {
                i0Var.j0(-133577458);
            } else {
                i0Var.j0(-114704937);
                n1.a(i0Var, androidx.compose.foundation.p.d(in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h)), 1.0f), 1.0f), "divider"), in.swiggy.android.dls.compose.theme.a.r0, androidx.compose.ui.graphics.i0.b));
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            pVar2 = pVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(i2, i3, 26, pVar2, rVar);
        }
    }
}
