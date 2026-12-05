package in.swiggy.android.compose.search.result.filters;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class z {
    public static final void a(List list, boolean z, boolean z2, coil3.compose.o oVar, Function1 function1, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.q qVar2;
        float fJ;
        list.getClass();
        function1.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1528316597);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? i0Var2.g(oVar) : i0Var2.i(oVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3 | 1572864;
        if (i0Var2.Z(i4 & 1, (599187 & i4) != 599186)) {
            h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var2);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function1, i0Var2);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "filter_suggestions_container");
            if (z2) {
                i0Var2.j0(-867955106);
                fJ = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_8dp);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-867870786);
                fJ = kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_0dp);
                i0Var2.s(false);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_6dp), true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.j0(-377135443);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                i0Var2.g0(-2038833156, bVar.f36676a);
                h1 h1Var = h1VarW2;
                androidx.compose.ui.n nVar2 = nVar;
                Iterator it2 = it;
                h1 h1Var2 = h1VarW;
                androidx.compose.ui.q qVarC = androidx.compose.ui.draw.n.c(n1.i(n2.g(androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_16dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 44.0f), IntrinsicSize.Max), oVar, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52);
                boolean zG = i0Var2.g(h1Var2) | i0Var2.g(h1Var) | i0Var2.g(bVar);
                Object objU = i0Var2.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.accounts.components.ui.header.m(21, bVar, h1Var2, h1Var);
                    i0Var2.t0(objU);
                }
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(in.swiggy.android.widget.compose.kit.e.c(qVarC, (Function0) objU), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_16dp), 14.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarL);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function3);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                androidx.compose.runtime.i0 i0Var3 = i0Var2;
                com.facebook.internal.x.g(bVar.f36677c.f36667c, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar2, "suggestion_title"), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                i0Var3.s(true);
                i0Var3.s(false);
                h1VarW = h1Var2;
                h1VarW2 = h1Var;
                nVar = nVar2;
                i0Var2 = i0Var3;
                it = it2;
            }
            androidx.compose.ui.n nVar3 = nVar;
            i0Var = i0Var2;
            i0Var.s(false);
            if (z) {
                i0Var.j0(1195141340);
                com.facebook.internal.x.g("No relevant matches found!", TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.COLOR_NEGATIVE, androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.dimen_22dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar3, 1.0f), "no_results_text")), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
            } else {
                i0Var.j0(1191010435);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigationevent.compose.e(list, z, z2, oVar, function1, function0, qVar2, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v19 */
    public static final void b(u uVar, Function0 function0, Function2 function2, n nVar, boolean z, Function0 function1, Function1 function3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        u uVar2;
        androidx.compose.runtime.i0 i0Var;
        Integer numValueOf;
        long jD;
        Function0 function4;
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar;
        h1 h1Var;
        androidx.compose.runtime.i0 i0Var2;
        boolean z2;
        ?? r11;
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2;
        androidx.compose.runtime.i0 i0Var3;
        function0.getClass();
        function2.getClass();
        function1.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(-250625342);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var4.g(uVar) : i0Var4.i(uVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var4.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var4.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? i0Var4.g(nVar) : i0Var4.i(nVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var4.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var4.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var4.i(function3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var4.g(qVar) ? 8388608 : 4194304;
        }
        if (i0Var4.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = uVar.f36837a;
            h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var4);
            int i4 = i3 >> 6;
            h1 h1VarW2 = androidx.compose.runtime.t.w(function2, i0Var4);
            int i5 = i3;
            int i6 = i5 & 14;
            boolean z3 = i6 == 4 || ((i5 & 8) != 0 && i0Var4.g(uVar));
            Object objU = i0Var4.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (z3 || objU == obj) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var4.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            y2 y2Var = (y2) i0Var4.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            boolean zG = i0Var4.g(y2Var) | i0Var4.g(h1VarW);
            Object objU2 = i0Var4.U();
            if (zG || objU2 == obj) {
                objU2 = new in.swiggy.android.compose.search.navigation.h0(2, h1VarW, y2Var);
                i0Var4.t0(objU2);
            }
            Function0 function5 = (Function0) objU2;
            Boolean bool = (Boolean) function5.invoke();
            boolean zBooleanValue = bool.booleanValue();
            boolean zH = i0Var4.h(zBooleanValue) | i0Var4.g(h1Var2);
            Object objU3 = i0Var4.U();
            if (zH || objU3 == obj) {
                objU3 = new SearchQuickFilterChipKt$SearchQuickFilterChip$1$1(zBooleanValue, h1Var2, null);
                i0Var4.t0(objU3);
            }
            androidx.compose.runtime.j.i(uVar, bool, (Function2) objU3, i0Var4);
            androidx.compose.ui.text.z0 z0VarE = in.swiggy.android.discovery.viewmodels.l.E(i0Var4);
            b1 b1VarF = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY1_NEUTRAL_MEDIUM, i0Var4);
            Iterator it = bVar3.n.iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf((int) (androidx.compose.ui.text.z0.a(z0VarE, ((in.swiggy.android.widget.discovery.facets.compose.kit.c) it.next()).b, b1VarF, 0, 0, 0L, null, 1020).f8701c >> 32));
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf((int) (androidx.compose.ui.text.z0.a(z0VarE, ((in.swiggy.android.widget.discovery.facets.compose.kit.c) it.next()).b, b1VarF, 0, 0, 0L, null, 1020).f8701c >> 32));
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h);
            float fJ = kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.dropdown_window_text_outer_space) + ((androidx.compose.ui.unit.g) kotlin.ranges.r.g(new androidx.compose.ui.unit.g(dVar.n0(iIntValue)), new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.dropdown_window_min_text_width)), new androidx.compose.ui.unit.g(kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.dropdown_window_max_text_width)))).f8729a;
            float fJ2 = kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.spacing_xxx_small);
            int iS = dVar.S(fJ2 / 2.0f);
            boolean zE = i0Var4.e(iS);
            Object objU4 = i0Var4.U();
            if (zE || objU4 == obj) {
                objU4 = new y(iS);
                i0Var4.t0(objU4);
            }
            y yVar = (y) objU4;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.filter_chip_corner_radius));
            androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(qVar, androidx.compose.animation.core.c.i(200, 0, null, 6), 2);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function6);
            } else {
                i0Var4.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, z0VarD, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function8);
            Integer numValueOf3 = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf3, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function11);
            float f2 = ((Boolean) h1Var2.getValue()).booleanValue() ? fJ - fJ2 : 0.0f;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.u(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.filter_chip_height)), "facet_item");
            i0Var4.j0(468356887);
            v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(v1Var);
            i0Var4.s(false);
            androidx.compose.ui.n nVar3 = nVar2;
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarJ2, wVar.Q1(), fVarB);
            float fJ3 = kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.filter_chip_stroke_width);
            if (bVar3.f70645f) {
                i0Var4.j0(870936611);
                i0Var4.j0(468356887);
                jD = com.airbnb.lottie.compose.a.D(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(v1Var), false);
            } else {
                i0Var4.j0(870937643);
                i0Var4.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(v1Var);
                i0Var4.s(false);
                long jX1 = wVar2.X1();
                i0Var4.s(false);
                jD = jX1;
            }
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD2, fJ3, jD, fVarB);
            boolean zG2 = (i6 == 4 || ((i5 & 8) != 0 && i0Var4.i(uVar))) | i0Var4.g(function5) | i0Var4.g(h1VarW2) | i0Var4.g(bVar3) | i0Var4.g(h1Var2);
            Object objU5 = i0Var4.U();
            if (zG2 || objU5 == obj) {
                Object vVar = new v(function5, uVar, bVar3, h1VarW2, h1Var2, 0);
                function4 = function5;
                uVar2 = uVar;
                bVar = bVar3;
                h1Var = h1Var2;
                i0Var4.t0(vVar);
                objU5 = vVar;
            } else {
                h1Var = h1Var2;
                bVar = bVar3;
                function4 = function5;
                uVar2 = uVar;
            }
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.filter_chip_horizontal_padding), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.k(qVarF, false, null, null, null, (Function0) objU5, 15));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var4, 48);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarM);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function6);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, function7);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var4, function9, i0Var4, function10);
            androidx.compose.runtime.j.r(i0Var4, qVarD3, function11);
            String str = bVar.r.f70661c;
            if (str == null) {
                i0Var4.j0(-1832450126);
                i0Var4.s(false);
                bVar2 = bVar;
                i0Var2 = i0Var4;
                z2 = true;
                r11 = 0;
            } else {
                i0Var4.j0(-1832450125);
                androidx.compose.ui.q qVarG = n2.g(n2.s(nVar3, 34.0f), 14.0f);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 = bVar;
                int iHashCode3 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarG);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function6);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, z0VarD2, function7);
                androidx.compose.runtime.j.r(i0Var4, kVarM3, function8);
                androidx.activity.a.u(iHashCode3, i0Var4, function9, i0Var4, function10);
                androidx.compose.runtime.j.r(i0Var4, qVarD4, function11);
                i0Var4.g0(-815183749, i0Var4.L(uVar2, str));
                in.swiggy.android.dls.imageloading.a aVar = uVar2.b;
                int iS2 = dVar.S(34.0f);
                int iS3 = dVar.S(14.0f);
                androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.w.f3660a.b(nVar3), "icon");
                nVar3 = nVar3;
                i0Var2 = i0Var4;
                in.swiggy.android.dls.compose.utils.f.a(str, aVar, iS3, iS2, qVarJ3, i0Var2, 0);
                z2 = true;
                r11 = 0;
                a1.x(i0Var2, false, true, false);
                bVar2 = bVar4;
            }
            String str2 = bVar2.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            h1 h1Var3 = h1Var;
            boolean z4 = z2;
            androidx.compose.runtime.i0 i0Var5 = i0Var2;
            com.facebook.internal.x.g(str2, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar3, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.android.dls.h.dimen_6dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), EntityTileTextContainer.TITLE), 0, null, 0, false, null, false, null, null, null, i0Var5, 432, 0, 8176);
            n1.a(i0Var5, n2.s(nVar3, kotlin.jvm.internal.m.j(i0Var5, in.swiggy.android.dls.h.dimen_8dp)));
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_down_12dp, i0Var5, r11), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var5), 5), i0Var5, 56, 60);
            i0Var5.s(z4);
            if (((Boolean) h1Var3.getValue()).booleanValue() && zBooleanValue) {
                i0Var5.j0(1231738168);
                androidx.compose.ui.window.v vVar2 = new androidx.compose.ui.window.v(30, z4, r11, r11);
                boolean zG3 = i0Var5.g(h1Var3);
                Object objU6 = i0Var5.U();
                if (zG3 || objU6 == obj) {
                    objU6 = new androidx.compose.foundation.lazy.o(15, h1Var3);
                    i0Var5.t0(objU6);
                }
                androidx.compose.ui.window.f.a(yVar, (Function0) objU6, vVar2, androidx.compose.runtime.internal.g.d(1641688739, new w(fJ, function4, uVar2, h1VarW2, h1Var3, bVar2), i0Var5), i0Var5, 3456, 0);
                i0Var3 = i0Var5;
            } else {
                androidx.compose.runtime.i0 i0Var6 = i0Var5;
                i0Var6.j0(1223246214);
                i0Var3 = i0Var6;
            }
            i0Var3.s(r11);
            if (z) {
                i0Var3.j0(1237454630);
                t.a(uVar2.f36838c, nVar, function4, function1, function3, i0Var3, (i4 & 112) | 64 | (i4 & 7168) | (57344 & i4));
            } else {
                i0Var3.j0(1223246214);
            }
            i0Var3.s(r11);
            i0Var3.s(z4);
            i0Var = i0Var3;
        } else {
            uVar2 = uVar;
            androidx.compose.runtime.i0 i0Var7 = i0Var4;
            i0Var7.c0();
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.b(uVar2, function0, function2, nVar, z, function1, function3, qVar, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    public static final void c(t0 t0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        ?? r4;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = t0Var.f36828a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1819894871);
        int i4 = (i0Var.g(t0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            int i5 = t0Var.f36829c;
            in.swiggy.android.dls.imageloading.a aVar = t0Var.f36836j;
            String str = t0Var.b;
            Boolean boolValueOf = Boolean.valueOf(z4);
            Boolean boolValueOf2 = Boolean.valueOf(t0Var.f36832f);
            int i6 = i4 & 14;
            boolean zI = (i6 == 4) | i0Var.i(bVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new SearchSmartFilterPMMKt$SearchSmartFilterPMM$1$1(t0Var, bVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(boolValueOf, boolValueOf2, (Function2) objU2, i0Var);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            boolean zG = i0Var.g(str) | i0Var.g(aVar);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU3);
            }
            h1 h1Var = (h1) objU3;
            boolean zG2 = (i6 == 4) | i0Var.g(h1Var);
            Object objU4 = i0Var.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.compose.search.result.l0(1, t0Var, h1Var);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.d(str, aVar, (Function1) objU4, i0Var);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar, "scroll_triggered_lottie_overlay");
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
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
            boolean z5 = t0Var.f36831e;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z5) {
                i0Var.j0(1455632102);
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.e(nVar, 1.0f), dVar.n0(t0Var.f36830d)), "pmm_background");
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                z = false;
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarJ2, wVar.Q1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
                i0Var.s(false);
                i3 = 1451315507;
            } else {
                i3 = 1451315507;
                z = false;
                i0Var.j0(1451315507);
                i0Var.s(false);
            }
            if (z4 || ((Number) bVar.d()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i0Var.j0(1456001560);
                androidx.compose.ui.q qVarJ3 = com.google.android.gms.ads.y.j(n2.f3607c, ((Number) bVar.d()).floatValue());
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                androidx.compose.ui.graphics.i iVar = (androidx.compose.ui.graphics.i) h1Var.getValue();
                if (iVar == null || i5 <= 0) {
                    z2 = false;
                    i0Var.j0(133137307);
                } else {
                    i0Var.j0(138283338);
                    androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), dVar.n0(i5));
                    Object objU5 = i0Var.U();
                    if (objU5 == w0Var) {
                        objU5 = new le(13);
                        i0Var.t0(objU5);
                    }
                    androidx.compose.foundation.p.b(iVar, null, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarG, (Function1) objU5), "scroll_triggered_facet_image"), androidx.compose.ui.layout.o.f7679a, null, i0Var, 24624, 232);
                    z2 = false;
                }
                i0Var.s(z2);
                z3 = true;
                i0Var.s(true);
                i0Var.s(z2);
            } else {
                i0Var.j0(i3);
                i0Var.s(z);
                z3 = true;
            }
            i0Var.s(z3);
            r4 = z3;
        } else {
            r4 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(t0Var, qVar, i2, r4);
        }
    }
}
