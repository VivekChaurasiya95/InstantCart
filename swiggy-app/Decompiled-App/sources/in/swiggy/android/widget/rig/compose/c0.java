package in.swiggy.android.widget.rig.compose;

import android.view.View;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rig.compose.kit.RigBaseMarkerType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailNestedImpressionPolicy;
import in.swiggy.android.widget.rig.compose.kit.l1;
import in.swiggy.android.widget.rig.compose.kit.m1;
import in.swiggy.android.widget.rig.compose.kit.o1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c0 {
    public static final void a(int i2, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(293874271);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.ad_label_20dp, i0Var, 0), null, n2.o(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.discovery.facets.compose.e(i2, i3, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    public static final void b(in.swiggy.android.widget.rig.compose.kit.w wVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        int iIntValue;
        int i4;
        Object rigOptimisedRendererKt$OptimisedDishRail$1$1;
        androidx.compose.ui.focus.j jVar;
        androidx.compose.foundation.lazy.d0 d0Var;
        boolean z;
        androidx.compose.ui.q qVarG;
        in.swiggy.android.widget.rig.compose.kit.w wVar2 = wVar;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1884161434);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(wVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(k0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function0) ? 256 : 128;
        }
        int i5 = i3;
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            int size = wVar2.f77834g.size();
            Integer num = wVar2.f77837j;
            if (num == null) {
                iIntValue = 0;
            } else {
                int iIntValue2 = num.intValue();
                if (iIntValue2 < 0 || iIntValue2 >= size) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(iIntValue, 0, i0Var2, 2);
            androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) i0Var2.k(androidx.compose.ui.platform.i1.f8067i);
            y2 y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            Object[] objArr = {d0VarA, Integer.valueOf(size), wVar2.f77830c, y2Var};
            int i6 = i5 & 14;
            boolean zG = i0Var2.g(d0VarA) | i0Var2.e(size) | i0Var2.g(y2Var) | (i6 == 4);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                i4 = size;
                jVar = jVar2;
                rigOptimisedRendererKt$OptimisedDishRail$1$1 = new RigOptimisedRendererKt$OptimisedDishRail$1$1(d0VarA, i4, y2Var, wVar, null);
                d0Var = d0VarA;
                wVar2 = wVar;
                i0Var2.t0(rigOptimisedRendererKt$OptimisedDishRail$1$1);
            } else {
                i4 = size;
                rigOptimisedRendererKt$OptimisedDishRail$1$1 = objU;
                jVar = jVar2;
                d0Var = d0VarA;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) rigOptimisedRendererKt$OptimisedDishRail$1$1, i0Var2);
            c2 c2VarC = androidx.compose.foundation.layout.k.c(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.q qVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            Integer num2 = wVar2.f77836i;
            if (num2 != null) {
                Integer num3 = num2.intValue() > 0 ? num2 : null;
                if (num3 != null && (qVarG = n2.g(qVar, num3.intValue())) != null) {
                    qVar = qVarG;
                }
            }
            androidx.compose.ui.q qVarThen = qVarE.then(qVar);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var2.i(jVar);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                z = true;
                objU2 = new m(jVar, 1);
                i0Var2.t0(objU2);
            } else {
                z = true;
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.input.pointer.f0.a(qVarThen, unit, (PointerInputEventHandler) objU2), "rig_horizontal_recycler");
            boolean zE = i0Var2.e(i4);
            Object objU3 = i0Var2.U();
            if (zE || objU3 == w0Var) {
                objU3 = new in.swiggy.android.cappingsdk.data.dao.b(i4, 13);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarJ, false, (Function1) objU3);
            boolean z2 = (i6 == 4 ? z : false) | ((i5 & 896) == 256 ? z : false) | ((i5 & 112) == 32 ? z : false);
            Object objU4 = i0Var2.U();
            if (z2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.dish.compose.factory.j(16, wVar2, function0, k0Var);
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            androidx.compose.foundation.lazy.s.c(qVarB, d0Var, c2VarC, null, null, null, false, null, (Function1) objU4, i0Var, 0, 504);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(wVar2, k0Var, function0, i2, 26);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    public static final void c(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, int i2) {
        ?? r3;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        int i3;
        boolean z2;
        float f2;
        androidx.compose.ui.n nVar;
        boolean z3;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(-642904614);
        int i4 = (i0Var4.g(qVar) ? 4 : 2) | i2 | (i0Var4.g(qVar2) ? 32 : 16);
        if (i0Var4.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVar2, 16.0f, 20.0f, 24.0f, qVar.p == null ? 16.0f : 8.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
            int i5 = i4 & 14;
            o(qVar, i0Var4, i5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var4, 48);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, nVar2);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
            if (qVar.f77774e) {
                i0Var4.j0(259780300);
                a(3, i0Var4, 6);
                z = false;
            } else {
                z = false;
                i0Var4.j0(242837870);
            }
            i0Var4.s(z);
            m(qVar, androidx.compose.foundation.layout.k.o(new r1(1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var4, i5);
            if (qVar.f77775f) {
                i0Var4.j0(260104498);
                in.swiggy.android.dls.icon.compose.b bVar = androidx.camera.core.impl.utils.p.f1632f;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_20dp);
                    androidx.camera.core.impl.utils.p.f1632f = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                i3 = i5;
                f2 = 24.0f;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, n2.o(nVar2, 20.0f), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var4, 3504, 16);
                z2 = false;
            } else {
                i3 = i5;
                z2 = false;
                f2 = 24.0f;
                i0Var4.j0(242837870);
            }
            i0Var4.s(z2);
            i0Var4.s(true);
            d(qVar, i0Var4, i3);
            in.swiggy.android.widget.rig.compose.kit.e eVar = qVar.o;
            if (eVar == null) {
                i0Var4.j0(414609573);
                i0Var4.s(z2);
                nVar = nVar2;
            } else {
                i0Var4.j0(414609574);
                nVar = nVar2;
                in.swiggy.android.dls.compose.utils.f.a(eVar.f77680a, eVar.b, ((androidx.compose.ui.unit.d) i0Var4.k(androidx.compose.ui.platform.i1.f8066h)).S(f2), -1, n2.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), f2), i0Var4, 27648);
                i0Var4.s(false);
            }
            i(qVar, i0Var4, i3 | 48);
            if (qVar.p == null) {
                i0Var4.j0(415175913);
                in.swiggy.android.widget.rig.compose.kit.s sVar = qVar.r;
                if (sVar == null) {
                    i0Var4.j0(415193644);
                    i0Var3 = i0Var4;
                } else {
                    i0Var4.j0(415193645);
                    g(sVar, TextStyleV2.BODY3_NEUTRAL_REGULAR, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var4, 432, 0);
                    i0Var3 = i0Var4;
                }
                boolean z4 = false;
                i0Var3.s(false);
                in.swiggy.android.widget.rig.compose.kit.t tVar = qVar.s;
                if (tVar == null) {
                    i0Var3.j0(415450448);
                } else {
                    i0Var3.j0(415450449);
                    h(tVar, TextStyleV2.BODY3_NEUTRAL_REGULAR, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var3, 432);
                    z4 = false;
                }
                i0Var3.s(z4);
                z3 = z4;
                i0Var2 = i0Var3;
            } else {
                z3 = false;
                i0Var4.j0(396990290);
                i0Var2 = i0Var4;
            }
            i0Var2.s(z3);
            i0Var2.s(true);
            r3 = z3;
            i0Var = i0Var2;
        } else {
            r3 = 0;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(qVar, qVar2, i2, r3);
        }
    }

    public static final void d(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        char c2;
        int i4;
        in.swiggy.android.dls.icon.compose.b bVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1993231901);
        int i5 = i2 | (i0Var.g(qVar) ? 4 : 2);
        if (i0Var.Z(i5 & 1, (i5 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            qVar.getClass();
            int i6 = qVar.D;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            y0.j(qVar.y, qVar.x, androidx.compose.foundation.layout.k.o(nVar2, qVar.E, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar.F, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), i0Var, 0);
            String str = qVar.f77777h;
            TextStyleV2 textStyleV2 = qVar.z;
            TextColor textColor = qVar.A;
            float f2 = i6;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            float f3 = f2;
            int i7 = i5 & 14;
            boolean z = i7 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new v(qVar, 1);
                i0Var.t0(objU);
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            String str2 = qVar.f77781l;
            if (str2 == null) {
                i0Var.j0(524404618);
                i0Var.s(false);
                nVar = nVar2;
                i4 = i7;
            } else {
                i0Var.j0(524404619);
                k(qVar, i0Var, i7);
                TextStyleV2 textStyleV3 = qVar.z;
                TextColor textColor2 = qVar.B;
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                nVar = nVar2;
                f3 = f3;
                boolean z2 = i7 == 4;
                Object objU2 = i0Var.U();
                if (z2 || objU2 == w0Var) {
                    c2 = 2;
                    objU2 = new v(qVar, 2);
                    i0Var.t0(objU2);
                } else {
                    c2 = 2;
                }
                i4 = i7;
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.ui.semantics.r.b(qVarO3, false, (Function1) objU2), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
                i0Var.s(false);
            }
            String str3 = qVar.f77782m;
            if (str3 == null) {
                i0Var.j0(524964385);
            } else {
                i0Var.j0(524964386);
                k(qVar, i0Var, i4);
                com.facebook.internal.x.g(str3, qVar.z, qVar.A, androidx.compose.foundation.layout.k.o(new r1(1.0f, false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
            }
            i0Var.s(false);
            RigBaseSlaIcon rigBaseSlaIcon = qVar.n;
            if (rigBaseSlaIcon == null) {
                i0Var.j0(525445629);
            } else {
                i0Var.j0(525445630);
                int i8 = b0.b[rigBaseSlaIcon.ordinal()];
                if (i8 == 1) {
                    bVar = com.google.android.gms.ads.y.b;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_bolt_16dp);
                        com.google.android.gms.ads.y.b = bVar;
                    }
                } else {
                    if (i8 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    bVar = androidx.camera.core.impl.utils.executor.i.f1566d;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_one_blck_express_16dp);
                        androidx.camera.core.impl.utils.executor.i.f1566d = bVar;
                    }
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 2.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 16.0f), qVar.C, false, i0Var, 432, 16);
            }
            i0Var.s(false);
            i3 = 1;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(qVar, i2, i3);
        }
    }

    public static final void e(int i2, androidx.compose.runtime.m mVar, String str, boolean z) {
        String str2 = str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-798924164);
        int i3 = i2 | (i0Var.g(str2) ? 4 : 2) | (i0Var.h(z) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "marker_details"), 16.0f, 14.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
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
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.widget.restaurant.commons.d.star_high_rated : in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp, i0Var, 0);
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 440, 56);
            i0Var = i0Var;
            str2 = str;
            com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, textColor, androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true), 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 432, 0, 8176);
            i0Var.s(true);
            n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slateAlpha05), androidx.compose.ui.graphics.i0.b));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.d0(i2, 5, str2, z);
        }
    }

    public static final void f(l1 l1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVarC;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1561520896);
        int i3 = i2 | (i0Var.g(l1Var) ? 4 : 2) | (i0Var.g(k0Var) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.compose.kit.h0 h0Var = l1Var.b;
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = l1Var.b;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean zG = i0Var.g(h0Var2);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.compose.kit.y(new s(l1Var, 0), null, null, 14);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) objU;
            o1 o1Var = l1Var.f77748c;
            boolean z = o1Var instanceof m1;
            androidx.compose.ui.q qVarA = androidx.compose.ui.n.b;
            if (z) {
                qVarC = n2.c(qVarA, 1.0f);
            } else {
                if (!(o1Var instanceof in.swiggy.android.widget.rig.compose.kit.n1)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                qVarC = qVarA;
            }
            if (l1Var.f77749d == RigThumbnailNestedImpressionPolicy.FORWARD) {
                qVarA = in.swiggy.android.widget.compose.kit.d0.a(h0Var2, null, l1Var.f77747a, 5);
            }
            androidx.compose.ui.q qVarThen = qVarC.then(qVarA);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            ((in.swiggy.android.widget.compose.factory.a) function0.invoke()).b((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue()).a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var, yVar, i0Var, i3 & 112);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t(l1Var, k0Var, function0, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x0102  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void g(in.swiggy.android.widget.rig.compose.kit.s sVar, TextStyleV2 textStyleV2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.q qVar2;
        boolean z;
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        Function0 function0;
        int i4;
        int i5;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1865556893);
        int i6 = (i0Var.g(sVar) ? 4 : 2) | i2;
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                qVar2 = qVar;
                i6 |= i0Var.g(qVar2) ? 256 : 128;
            }
            if ((i6 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i6 & 1, z)) {
                nVar = androidx.compose.ui.n.b;
                if (i7 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar3);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i4 = b0.f77433c[sVar.b.ordinal()];
                if (i4 != 1) {
                    i5 = in.swiggy.android.widget.restaurant.commons.d.offer_tag;
                } else {
                    if (i4 == 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i5 = in.swiggy.dls.componentkit.f.dls_ck_flash_deal;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i5, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                com.facebook.internal.x.g(sVar.f77799a, textStyleV2, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
                i0Var = i0Var;
                i0Var.s(true);
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new androidx.compose.foundation.lazy.layout.y0(sVar, textStyleV2, qVar3, i2, i3, 20);
            }
        }
        i6 |= 384;
        qVar2 = qVar;
        if ((i6 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i6 & 1, z)) {
            nVar = androidx.compose.ui.n.b;
            if (i7 != 0) {
                qVar3 = nVar;
            } else {
                qVar3 = qVar2;
            }
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar3);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i4 = b0.f77433c[sVar.b.ordinal()];
            if (i4 != 1) {
                i5 = in.swiggy.android.widget.restaurant.commons.d.offer_tag;
            } else {
                if (i4 == 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i5 = in.swiggy.dls.componentkit.f.dls_ck_flash_deal;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i5, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            com.facebook.internal.x.g(sVar.f77799a, textStyleV2, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.layout.y0(sVar, textStyleV2, qVar3, i2, i3, 20);
        }
    }

    public static final void h(in.swiggy.android.widget.rig.compose.kit.t tVar, TextStyleV2 textStyleV2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(906000649);
        int i3 = (i0Var.g(tVar) ? 4 : 2) | i2;
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z2 = tVar.f77806a == RigBaseOneType.ONE_BLACK;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            float f2 = 1.0f;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(z2 ? in.swiggy.android.dls.i.dls_ck_one_blck_star : in.swiggy.android.widget.restaurant.commons.d.ic_one_round_logo, i0Var, 0), null, n2.o(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, z2 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), z2 ? 14.0f : 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            String str = tVar.b;
            if (str == null) {
                i0Var.j0(-1133999248);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(-1133999247);
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(new r1(1.0f, true), z2 ? 5.0f : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                if (textStyleV2 != TextStyleV2.BODY3_NEUTRAL_REGULAR) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 1, qVarO);
                z = true;
                com.facebook.internal.x.g(str, textStyleV2, textColor, qVarH, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(tVar, textStyleV2, qVar, i2, 25);
        }
    }

    public static final void i(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1799414908);
        int i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            String str = qVar.p;
            if (str == null) {
                i0Var.j0(-882565986);
                i0Var.s(false);
                i3 = 0;
            } else {
                i0Var.j0(-882565985);
                i3 = 0;
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, qVar.q, androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8176);
                i0Var.s(false);
            }
        } else {
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(qVar, i2, i3);
        }
    }

    public static final void j(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.ui.n nVar;
        boolean z;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(1124147506);
        int i3 = (i0Var3.g(qVar) ? 4 : 2) | i2 | (i0Var3.g(qVar2) ? 32 : 16);
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVar2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function5);
            in.swiggy.android.widget.rig.compose.kit.e eVar = qVar.o;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (eVar == null) {
                i0Var3.j0(576796948);
                i0Var3.s(false);
                nVar = nVar2;
                i0Var2 = i0Var3;
                z = true;
            } else {
                i0Var3.j0(576796949);
                int iS = ((androidx.compose.ui.unit.d) i0Var3.k(androidx.compose.ui.platform.i1.f8066h)).S(10.0f);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
                androidx.compose.ui.q qVarG = n2.g(n2.s(nVar2, 20.0f), 14.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function1);
                androidx.compose.runtime.j.r(i0Var3, qVarD2, function5);
                i0Var2 = i0Var3;
                nVar = nVar2;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.restaurant.commons.d.external_rating_gadient_bg, i0Var3, 0), null, androidx.compose.foundation.layout.w.f3660a.b(nVar2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
                in.swiggy.android.dls.compose.utils.f.a(eVar.f77680a, eVar.b, iS, iS, n2.o(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 10.0f), i0Var2, 24576);
                i0Var2.s(true);
                i0Var2.s(false);
                z = true;
            }
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            com.facebook.internal.x.g(qVar.f77780k, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var4, 3504, 0, 8176);
            i0Var = i0Var4;
            i0Var.s(z);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(qVar, qVar2, i2, 5);
        }
    }

    public static final void k(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-449509057);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.subtitle_text_separator), qVar.z, qVar.A, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 4.0f, qVar.D, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(qVar, i2, 3);
        }
    }

    public static final void l(in.swiggy.android.widget.rig.compose.kit.q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1075594451);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(androidx.compose.ui.n.b, 1.0f), "restaurant_details");
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(27, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarJ, lVar, null, false, null, null, (Function0) objU2, 28);
            int i4 = b0.f77432a[qVar.f77771a.ordinal()];
            if (i4 == 1) {
                i0Var.j0(1440870780);
                c(qVar, qVarI, i0Var, i3 & 14);
                i0Var.s(false);
            } else {
                if (i4 != 2) {
                    throw defpackage.w.y(1440868128, i0Var, false);
                }
                i0Var.j0(1440874136);
                q(qVar, qVarI, i0Var, i3 & 14);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(qVar, function0, i2, 4);
        }
    }

    public static final void m(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1693582732);
        int i3 = (i0Var2.g(qVar) ? 4 : 2) | i2 | (i0Var2.g(qVar2) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = qVar.b;
            TextStyleV2 textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new v(qVar, 0);
                i0Var2.t0(objU);
            }
            i0Var = i0Var2;
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVar2, false, (Function1) objU), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(qVar, qVar2, i2, 3);
        }
    }

    public static final void n(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-457839666);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(12) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "menu_items_title"), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 432, 0, 8184);
            n1.a(i0Var, n2.s(nVar, 11.0f));
            androidx.compose.ui.q qVarG = n2.g(new r1(1.0f, true), 1.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i3 = 0;
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.m1(), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            n1.a(i0Var, androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar2.Q1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
            i0Var.s(true);
        } else {
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new w(str, i2, i3);
        }
    }

    public static final void o(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1244691237);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.widget.rig.compose.kit.e eVar = qVar.f77773d;
            if (eVar == null) {
                i0Var.j0(-2143872147);
            } else {
                i0Var.j0(-2143872146);
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(qVar.a());
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), qVar.a());
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
                in.swiggy.android.dls.compose.utils.f.a(eVar.f77680a, eVar.b, iS, -1, n2.g(nVar, qVar.a()), i0Var, 3072);
                i0Var.s(true);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u(qVar, i2, 2);
        }
    }

    public static final void p(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(138407739);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(qVar2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarE = n2.e(qVar2, 1.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(wVar.b(nVar), androidx.compose.foundation.shape.g.b(48.0f));
            Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            Pair pair = new Pair(fValueOf, new androidx.compose.ui.graphics.a0(wVar2.r0()));
            Float fValueOf2 = Float.valueOf(0.8f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            Pair pair2 = new Pair(fValueOf2, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar3.Q1(), 14)));
            Float fValueOf3 = Float.valueOf(1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            n1.a(i0Var, androidx.compose.foundation.p.c(qVarA, com.moengage.pushbase.a.A(new Pair[]{pair, pair2, new Pair(fValueOf3, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar4.Q1(), 14)))}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 6.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 4);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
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
            in.swiggy.android.widget.rig.compose.kit.s sVar = qVar.r;
            if (sVar == null) {
                i0Var.j0(-513552363);
                z = false;
            } else {
                z = false;
                i0Var.j0(-513552362);
                g(sVar, TextStyleV2.BODY2_NEUTRAL_MEDIUM, null, i0Var, 48, 4);
            }
            i0Var.s(z);
            in.swiggy.android.widget.rig.compose.kit.t tVar = qVar.s;
            if (tVar == null) {
                i0Var.j0(-513350460);
                i0Var.s(z);
            } else {
                i0Var.j0(-513350459);
                h(tVar, TextStyleV2.BODY2_NEUTRAL_MEDIUM, androidx.compose.foundation.layout.k.o(new r1(1.0f, true), qVar.r == null ? 0.0f : 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), i0Var, 48);
                i0Var.s(false);
            }
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(qVar, qVar2, i2, 2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [in.swiggy.android.widget.rig.compose.RigOptimisedRendererKt$OptimisedV1Header$lambda$0$$inlined$ConstraintLayout$2, kotlin.jvm.internal.Lambda] */
    public static final void q(final in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1660380020);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(qVar2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVar2, 16.0f, 20.0f, 16.0f, 8.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            o(qVar, i0Var, i3 & 14);
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            i0Var.k0(-270267499);
            i0Var.k0(-3687241);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new androidx.constraintlayout.compose.w();
                i0Var.t0(objU);
            }
            i0Var.s(false);
            final androidx.constraintlayout.compose.w wVar = (androidx.constraintlayout.compose.w) objU;
            i0Var.k0(-3687241);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new androidx.constraintlayout.compose.n();
                i0Var.t0(objU2);
            }
            i0Var.s(false);
            final androidx.constraintlayout.compose.n nVar = (androidx.constraintlayout.compose.n) objU2;
            i0Var.k0(-3687241);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU3);
            }
            i0Var.s(false);
            Pair pairC = androidx.constraintlayout.compose.k.c(nVar, (androidx.compose.runtime.h1) objU3, wVar, i0Var);
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) pairC.f87263a;
            final Function0 function1 = (Function0) pairC.b;
            androidx.compose.ui.layout.i0.a(androidx.compose.ui.semantics.r.b(qVarE, false, new Function1<androidx.compose.ui.semantics.b0, Unit>() { // from class: in.swiggy.android.widget.rig.compose.RigOptimisedRendererKt$OptimisedV1Header$lambda$0$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                    b0Var.getClass();
                    androidx.constraintlayout.compose.y.a(b0Var, wVar);
                    return Unit.f87273a;
                }
            }), androidx.compose.runtime.internal.g.b(i0Var, -819893854, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: in.swiggy.android.widget.rig.compose.RigOptimisedRendererKt$OptimisedV1Header$lambda$0$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Code duplicated, block: B:10:0x0041  */
                /* JADX WARN: Code duplicated, block: B:13:0x0074  */
                /* JADX WARN: Code duplicated, block: B:16:0x0086  */
                /* JADX WARN: Code duplicated, block: B:19:0x00ba  */
                /* JADX WARN: Code duplicated, block: B:20:0x00be  */
                /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                /* JADX WARN: Code duplicated, block: B:28:0x0113  */
                /* JADX WARN: Code duplicated, block: B:34:0x0134  */
                /* JADX WARN: Code duplicated, block: B:38:0x0153  */
                /* JADX WARN: Code duplicated, block: B:41:0x016a  */
                /* JADX WARN: Code duplicated, block: B:42:0x0182  */
                /* JADX WARN: Code duplicated, block: B:45:0x0198  */
                /* JADX WARN: Code duplicated, block: B:49:0x01ed  */
                /* JADX WARN: Code duplicated, block: B:51:0x01f7  */
                /* JADX WARN: Code duplicated, block: B:54:0x0218  */
                /* JADX WARN: Code duplicated, block: B:63:0x0257  */
                /* JADX WARN: Code duplicated, block: B:65:0x0276 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:66:0x0278  */
                /* JADX WARN: Code duplicated, block: B:70:0x0296  */
                /* JADX WARN: Code duplicated, block: B:8:0x0023  */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.constraintlayout.compose.n nVar2;
                    int i4;
                    androidx.compose.runtime.i0 i0Var2;
                    in.swiggy.android.mvvm.home.e1 e1Var;
                    androidx.constraintlayout.compose.d dVarC;
                    androidx.constraintlayout.compose.d dVarC2;
                    androidx.constraintlayout.compose.d dVarC3;
                    androidx.constraintlayout.compose.d dVarC4;
                    androidx.constraintlayout.compose.d dVarC5;
                    androidx.constraintlayout.compose.d dVarC6;
                    androidx.constraintlayout.compose.d dVarC7;
                    in.swiggy.android.widget.rig.compose.kit.q qVar3;
                    boolean z;
                    androidx.compose.runtime.w0 w0Var2;
                    boolean zG;
                    Object objU4;
                    int i5;
                    boolean zG2;
                    Object objU5;
                    boolean zG3;
                    Object objU6;
                    boolean z2;
                    String str;
                    boolean zG4;
                    Object objU7;
                    androidx.constraintlayout.compose.d dVar;
                    androidx.compose.runtime.w0 w0Var3;
                    androidx.constraintlayout.compose.d dVar2;
                    androidx.constraintlayout.compose.d dVar3;
                    in.swiggy.android.widget.rig.compose.kit.q qVar4;
                    androidx.compose.runtime.i0 i0Var3;
                    String str2;
                    boolean zG5;
                    Object objU8;
                    boolean zG6;
                    Object objU9;
                    boolean zG7;
                    Object objU10;
                    Function0 function2;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    if (((((Number) obj2).intValue() & 11) ^ 2) == 0) {
                        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var4.I()) {
                            i0Var4.c0();
                        } else {
                            nVar2 = nVar;
                            i4 = nVar2.b;
                            nVar2.f8920a.clear();
                            nVar2.f8922d = nVar2.f8921c;
                            nVar2.b = 0;
                            nVar2.f8931f = 0;
                            i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            i0Var2.j0(2030736568);
                            e1Var = nVar2.f8930e;
                            if (e1Var == null) {
                                e1Var = new in.swiggy.android.mvvm.home.e1(nVar2);
                                nVar2.f8930e = e1Var;
                            }
                            androidx.constraintlayout.compose.n nVar3 = (androidx.constraintlayout.compose.n) e1Var.f57568a;
                            dVarC = nVar3.c();
                            dVarC2 = nVar3.c();
                            dVarC3 = nVar3.c();
                            dVarC4 = nVar3.c();
                            dVarC5 = nVar3.c();
                            dVarC6 = nVar3.c();
                            dVarC7 = nVar3.c();
                            qVar3 = qVar;
                            z = qVar3.f77774e;
                            w0Var2 = androidx.compose.runtime.l.f6605a;
                            if (z) {
                                i0Var2.j0(2030892435);
                                zG7 = i0Var2.g(dVarC2);
                                objU10 = i0Var2.U();
                                if (zG7 || objU10 == w0Var2) {
                                    objU10 = new y(dVarC2, 0);
                                    i0Var2.t0(objU10);
                                }
                                androidx.compose.ui.q qVarB = androidx.constraintlayout.compose.n.b(dVarC, (Function1) objU10);
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                int iHashCode2 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarB);
                                androidx.compose.ui.node.g.N0.getClass();
                                function2 = androidx.compose.ui.node.f.b;
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function2);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                                c0.a(1, i0Var2, 6);
                                i0Var2.s(true);
                                i0Var2.s(false);
                            } else {
                                i0Var2.j0(2011539755);
                                i0Var2.s(false);
                            }
                            zG = i0Var2.g(qVar3) | i0Var2.g(dVarC) | i0Var2.g(dVarC4);
                            objU4 = i0Var2.U();
                            if (!zG || objU4 == w0Var2) {
                                i5 = 0;
                                objU4 = new z(qVar3, dVarC, dVarC4, 0);
                                i0Var2.t0(objU4);
                            } else {
                                i5 = 0;
                            }
                            c0.m(qVar3, androidx.constraintlayout.compose.n.b(dVarC2, (Function1) objU4), i0Var2, i5);
                            zG2 = i0Var2.g(dVarC2);
                            objU5 = i0Var2.U();
                            if (zG2 || objU5 == w0Var2) {
                                objU5 = new y(dVarC2, 1);
                                i0Var2.t0(objU5);
                            }
                            c0.r(qVar3, androidx.constraintlayout.compose.n.b(dVarC3, (Function1) objU5), i0Var2, 0);
                            zG3 = i0Var2.g(dVarC3);
                            objU6 = i0Var2.U();
                            if (zG3 || objU6 == w0Var2) {
                                objU6 = new y(dVarC3, 2);
                                i0Var2.t0(objU6);
                            }
                            androidx.compose.ui.q qVarB2 = androidx.constraintlayout.compose.n.b(dVarC4, (Function1) objU6);
                            z2 = false;
                            c0.j(qVar3, qVarB2, i0Var2, 0);
                            str = qVar3.f77781l;
                            if (str == null) {
                                i0Var2.j0(2032248715);
                                i0Var2.s(false);
                                i0Var3 = i0Var2;
                                dVar = dVarC2;
                                dVar3 = dVarC5;
                                qVar4 = qVar3;
                                w0Var3 = w0Var2;
                                dVar2 = dVarC7;
                            } else {
                                i0Var2.j0(2032248716);
                                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                                zG4 = i0Var2.g(dVarC2);
                                objU7 = i0Var2.U();
                                if (zG4 || objU7 == w0Var2) {
                                    objU7 = new y(dVarC2, 3);
                                    i0Var2.t0(objU7);
                                }
                                dVar = dVarC2;
                                w0Var3 = w0Var2;
                                dVar2 = dVarC7;
                                dVar3 = dVarC5;
                                qVar4 = qVar3;
                                com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.constraintlayout.compose.n.b(dVarC5, (Function1) objU7), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                                i0Var3 = i0Var2;
                                z2 = false;
                                i0Var3.s(false);
                            }
                            str2 = qVar4.p;
                            if (str2 == null) {
                                i0Var3.j0(2032715513);
                            } else {
                                i0Var3.j0(2032715514);
                                TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                TextColor textColor2 = qVar4.q;
                                zG5 = i0Var3.g(qVar4) | i0Var3.g(dVar3) | i0Var3.g(dVar);
                                objU8 = i0Var3.U();
                                if (zG5 || objU8 == w0Var3) {
                                    objU8 = new z(qVar4, dVar3, dVar, 1);
                                    i0Var3.t0(objU8);
                                }
                                androidx.compose.runtime.i0 i0Var5 = i0Var3;
                                com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.constraintlayout.compose.n.b(r28, (Function1) objU8), 0, null, 0, false, null, false, null, null, null, i0Var5, 48, 0, 8176);
                                i0Var3 = i0Var5;
                                z2 = false;
                            }
                            i0Var3.s(z2);
                            if (qVar4.r == null || qVar4.s != null) {
                                i0Var3.j0(2033497520);
                                zG6 = i0Var3.g(qVar4) | i0Var3.g(r28) | i0Var3.g(dVar3) | i0Var3.g(dVar);
                                objU9 = i0Var3.U();
                                if (zG6 || objU9 == w0Var3) {
                                    objU9 = new a0(qVar4, dVarC6, dVar3, dVar);
                                    i0Var3.t0(objU9);
                                }
                                z2 = false;
                                c0.p(qVar4, androidx.constraintlayout.compose.n.b(dVar2, (Function1) objU9), i0Var3, 0);
                            } else {
                                i0Var3.j0(2011539755);
                            }
                            i0Var3.s(z2);
                            i0Var3.s(z2);
                            if (nVar2.b != i4) {
                                function1.invoke();
                            }
                        }
                    } else {
                        nVar2 = nVar;
                        i4 = nVar2.b;
                        nVar2.f8920a.clear();
                        nVar2.f8922d = nVar2.f8921c;
                        nVar2.b = 0;
                        nVar2.f8931f = 0;
                        i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        i0Var2.j0(2030736568);
                        e1Var = nVar2.f8930e;
                        if (e1Var == null) {
                            e1Var = new in.swiggy.android.mvvm.home.e1(nVar2);
                            nVar2.f8930e = e1Var;
                        }
                        androidx.constraintlayout.compose.n nVar4 = (androidx.constraintlayout.compose.n) e1Var.f57568a;
                        dVarC = nVar4.c();
                        dVarC2 = nVar4.c();
                        dVarC3 = nVar4.c();
                        dVarC4 = nVar4.c();
                        dVarC5 = nVar4.c();
                        dVarC6 = nVar4.c();
                        dVarC7 = nVar4.c();
                        qVar3 = qVar;
                        z = qVar3.f77774e;
                        w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (z) {
                            i0Var2.j0(2030892435);
                            zG7 = i0Var2.g(dVarC2);
                            objU10 = i0Var2.U();
                            if (zG7) {
                                objU10 = new y(dVarC2, 0);
                                i0Var2.t0(objU10);
                            } else {
                                objU10 = new y(dVarC2, 0);
                                i0Var2.t0(objU10);
                            }
                            androidx.compose.ui.q qVarB3 = androidx.constraintlayout.compose.n.b(dVarC, (Function1) objU10);
                            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode3 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarB3);
                            androidx.compose.ui.node.g.N0.getClass();
                            function2 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function2);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD2, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                            c0.a(1, i0Var2, 6);
                            i0Var2.s(true);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(2011539755);
                            i0Var2.s(false);
                        }
                        zG = i0Var2.g(qVar3) | i0Var2.g(dVarC) | i0Var2.g(dVarC4);
                        objU4 = i0Var2.U();
                        if (zG) {
                            i5 = 0;
                            objU4 = new z(qVar3, dVarC, dVarC4, 0);
                            i0Var2.t0(objU4);
                        } else {
                            i5 = 0;
                            objU4 = new z(qVar3, dVarC, dVarC4, 0);
                            i0Var2.t0(objU4);
                        }
                        c0.m(qVar3, androidx.constraintlayout.compose.n.b(dVarC2, (Function1) objU4), i0Var2, i5);
                        zG2 = i0Var2.g(dVarC2);
                        objU5 = i0Var2.U();
                        if (zG2) {
                            objU5 = new y(dVarC2, 1);
                            i0Var2.t0(objU5);
                        } else {
                            objU5 = new y(dVarC2, 1);
                            i0Var2.t0(objU5);
                        }
                        c0.r(qVar3, androidx.constraintlayout.compose.n.b(dVarC3, (Function1) objU5), i0Var2, 0);
                        zG3 = i0Var2.g(dVarC3);
                        objU6 = i0Var2.U();
                        if (zG3) {
                            objU6 = new y(dVarC3, 2);
                            i0Var2.t0(objU6);
                        } else {
                            objU6 = new y(dVarC3, 2);
                            i0Var2.t0(objU6);
                        }
                        androidx.compose.ui.q qVarB4 = androidx.constraintlayout.compose.n.b(dVarC4, (Function1) objU6);
                        z2 = false;
                        c0.j(qVar3, qVarB4, i0Var2, 0);
                        str = qVar3.f77781l;
                        if (str == null) {
                            i0Var2.j0(2032248715);
                            i0Var2.s(false);
                            i0Var3 = i0Var2;
                            dVar = dVarC2;
                            dVar3 = dVarC5;
                            qVar4 = qVar3;
                            w0Var3 = w0Var2;
                            dVar2 = dVarC7;
                        } else {
                            i0Var2.j0(2032248716);
                            TextStyleV2 textStyleV4 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            TextColor textColor3 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                            zG4 = i0Var2.g(dVarC2);
                            objU7 = i0Var2.U();
                            if (zG4) {
                                objU7 = new y(dVarC2, 3);
                                i0Var2.t0(objU7);
                            } else {
                                objU7 = new y(dVarC2, 3);
                                i0Var2.t0(objU7);
                            }
                            dVar = dVarC2;
                            w0Var3 = w0Var2;
                            dVar2 = dVarC7;
                            dVar3 = dVarC5;
                            qVar4 = qVar3;
                            com.facebook.internal.x.g(str, textStyleV4, textColor3, androidx.constraintlayout.compose.n.b(dVarC5, (Function1) objU7), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                            i0Var3 = i0Var2;
                            z2 = false;
                            i0Var3.s(false);
                        }
                        str2 = qVar4.p;
                        if (str2 == null) {
                            i0Var3.j0(2032715513);
                        } else {
                            i0Var3.j0(2032715514);
                            TextStyleV2 textStyleV5 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                            TextColor textColor4 = qVar4.q;
                            zG5 = i0Var3.g(qVar4) | i0Var3.g(dVar3) | i0Var3.g(dVar);
                            objU8 = i0Var3.U();
                            if (zG5) {
                                objU8 = new z(qVar4, dVar3, dVar, 1);
                                i0Var3.t0(objU8);
                            } else {
                                objU8 = new z(qVar4, dVar3, dVar, 1);
                                i0Var3.t0(objU8);
                            }
                            androidx.compose.runtime.i0 i0Var6 = i0Var3;
                            com.facebook.internal.x.g(str2, textStyleV5, textColor4, androidx.constraintlayout.compose.n.b(r28, (Function1) objU8), 0, null, 0, false, null, false, null, null, null, i0Var6, 48, 0, 8176);
                            i0Var3 = i0Var6;
                            z2 = false;
                        }
                        i0Var3.s(z2);
                        if (qVar4.r == null) {
                            i0Var3.j0(2033497520);
                            zG6 = i0Var3.g(qVar4) | i0Var3.g(r28) | i0Var3.g(dVar3) | i0Var3.g(dVar);
                            objU9 = i0Var3.U();
                            if (zG6) {
                                objU9 = new a0(qVar4, dVarC6, dVar3, dVar);
                                i0Var3.t0(objU9);
                            } else {
                                objU9 = new a0(qVar4, dVarC6, dVar3, dVar);
                                i0Var3.t0(objU9);
                            }
                            z2 = false;
                            c0.p(qVar4, androidx.constraintlayout.compose.n.b(dVar2, (Function1) objU9), i0Var3, 0);
                        } else {
                            i0Var3.j0(2033497520);
                            zG6 = i0Var3.g(qVar4) | i0Var3.g(r28) | i0Var3.g(dVar3) | i0Var3.g(dVar);
                            objU9 = i0Var3.U();
                            if (zG6) {
                                objU9 = new a0(qVar4, dVarC6, dVar3, dVar);
                                i0Var3.t0(objU9);
                            } else {
                                objU9 = new a0(qVar4, dVarC6, dVar3, dVar);
                                i0Var3.t0(objU9);
                            }
                            z2 = false;
                            c0.p(qVar4, androidx.constraintlayout.compose.n.b(dVar2, (Function1) objU9), i0Var3, 0);
                        }
                        i0Var3.s(z2);
                        i0Var3.s(z2);
                        if (nVar2.b != i4) {
                            function1.invoke();
                        }
                    }
                    return Unit.f87273a;
                }
            }), z0Var, i0Var, 48);
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(qVar, qVar2, i2, 1);
        }
    }

    public static final void r(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1275655221);
        int i4 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(qVar2) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            float f2 = qVar.f77778i;
            String strValueOf = qVar.f77779j;
            boolean z = f2 == -1.0f && strValueOf != null;
            if (!z) {
                int i5 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
                if (3.0f > f2 || f2 >= 4.0f) {
                    i3 = f2 >= 4.0f ? in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5 : i5;
                } else {
                    i3 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
                }
            } else {
                if (strValueOf == null) {
                    defpackage.e.f("Required value was null.");
                    return;
                }
                i3 = StringsKt.K(strValueOf, "NEW", false) ? in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4 : in.swiggy.dls.componentkit.d.dls_ck_dish_rating_fallback_color;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(qVar2, 24.0f), androidx.compose.foundation.shape.g.b(16.0f)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, i3), androidx.compose.ui.graphics.i0.b), 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.graphics.q qVar3 = new androidx.compose.ui.graphics.q(wVar.Q1(), 5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.p.a(cVarA0, null, n2.g(n2.s(nVar, 12.0f), 8.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, i0Var, 440, 56);
            if (!z) {
                strValueOf = String.valueOf(qVar.f77778i);
            } else if (strValueOf == null) {
                defpackage.e.f("Required value was null.");
                return;
            }
            com.facebook.internal.x.g(strValueOf, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(qVar, qVar2, i2, 4);
        }
    }

    public static final void s(in.swiggy.android.widget.rig.compose.kit.w wVar, Function1 function1, androidx.compose.ui.q qVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.rig.compose.kit.w wVar2;
        Function1 function2;
        boolean z;
        in.swiggy.android.widget.compose.kit.k0 k0Var2 = k0Var;
        wVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1868223702);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(wVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(k0Var2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function0) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            in.swiggy.android.widget.rig.compose.kit.q qVar2 = wVar.f77831d;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(24.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "info_container");
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            int i4 = i3;
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar, 1.0f), "rig_layout"), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.p.n(androidx.compose.foundation.p.d(qVarA, wVar3.Q1(), androidx.compose.ui.graphics.i0.b), false, 3);
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new h(wVar, 3);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarN, false, (Function1) objU);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            in.swiggy.android.widget.rig.compose.kit.f fVar = qVar2.f77776g;
            if (fVar == null) {
                i0Var.j0(-1414062314);
                z = false;
            } else {
                z = false;
                i0Var.j0(-1414062313);
                e(0, i0Var, fVar.f77691a, fVar.b == RigBaseMarkerType.HIGHLY_RATED);
            }
            i0Var.s(z);
            boolean z3 = (i4 & 112) == 32;
            Object objU2 = i0Var.U();
            if (z3 || objU2 == w0Var) {
                function2 = function1;
                objU2 = new j(2, function2);
                i0Var.t0(objU2);
            } else {
                function2 = function1;
            }
            l(qVar2, (Function0) objU2, i0Var, 0);
            wVar2 = wVar;
            String str = wVar2.f77832e;
            if (str == null) {
                i0Var.j0(-1413632778);
            } else {
                i0Var.j0(-1413632777);
                if (wVar2.f77833f) {
                    i0Var.j0(-889630017);
                    n(str, i0Var, 0);
                } else {
                    i0Var.j0(-896968089);
                }
                i0Var.s(false);
            }
            i0Var.s(false);
            int i6 = i4 >> 6;
            k0Var2 = k0Var;
            b(wVar2, k0Var2, function0, i0Var, (i6 & 896) | i5 | (i6 & 112));
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 20.0f, i0Var, true);
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 10.0f, i0Var, true);
        } else {
            wVar2 = wVar;
            function2 = function1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(wVar2, function2, qVar, k0Var2, function0, i2, 19);
        }
    }
}
