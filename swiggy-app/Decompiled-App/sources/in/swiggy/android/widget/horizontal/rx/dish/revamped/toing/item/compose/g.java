package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.focus.t;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.e0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.transition.o;
import com.facebook.internal.x;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.sf;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.HorizontalRxDishRevampedToingItemDietaryClassification;
import in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.HorizontalRxDishRevampedToingItemOfferKind;
import in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.h;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f73419a = new c(0);
    public static final c b = new c(1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    public static final void a(h hVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        Function1 function2;
        q qVar2;
        i0 i0Var;
        androidx.compose.ui.graphics.painter.c cVar;
        n nVar;
        androidx.compose.ui.g gVar;
        ?? r2;
        boolean z;
        float f2;
        float f3;
        Unit unit;
        i0 i0Var2;
        n nVar2;
        boolean z2;
        h hVar2 = hVar;
        hVar2.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(1385098452);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var3.g(hVar2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.i(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var3.Z(i4 & 1, (i4 & 147) != 146)) {
            View view = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var3.U();
            Object obj = l.f6605a;
            if (objU == obj) {
                objU = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var3).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "toing-dish-press-scale", null, i0Var3, 3120, 20);
            n nVar3 = n.b;
            q qVarI = o.I(k.m(6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.u(133.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar3)), ((Number) y2VarB.getValue()).floatValue());
            String str = hVar2.f73427c;
            boolean z3 = hVar2.n;
            q qVarG = h2.g(qVarI, "rig-toing-dish-" + str);
            int i5 = i4 & 112;
            boolean z4 = i5 == 32;
            Object objU2 = i0Var3.U();
            if (z4 || objU2 == obj) {
                objU2 = new in.swiggy.android.widget.entity.masthead.compose.e(25, function1);
                i0Var3.t0(objU2);
            }
            q qVarI2 = p.i(qVarG, lVar, null, false, null, null, (Function0) objU2, 28);
            int i6 = i4 & 14;
            boolean z5 = i6 == 4;
            Object objU3 = i0Var3.U();
            if (z5 || objU3 == obj) {
                objU3 = new in.swiggy.android.widget.faq.compose.a(hVar2, 14);
                i0Var3.t0(objU3);
            }
            q qVarB = r.b(qVarI2, false, (Function1) objU3);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            q qVarD = j.d(i0Var3, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function7);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            q qVarD2 = j.d(i0Var3, nVar3);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var3, function5, i0Var3, function6);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function7);
            q qVarI3 = com.swiggy.gandalf.widgets.v2.h.i(16.0f, h2.g(nVar3, "rig-toing-dish-image-wrapper-" + str), i0Var3, 468356887);
            v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var3.k(v1Var);
            i0Var3.s(false);
            q qVarD3 = p.d(qVarI3, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            i0Var3.j0(468356887);
            w wVar2 = (w) i0Var3.k(v1Var);
            i0Var3.s(false);
            q qVarK = k.k(p.f(qVarD3, 0.5f, wVar2.m1(), androidx.compose.foundation.shape.g.b(16.0f)), 0.5f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode3 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
            q qVarD4 = j.d(i0Var3, qVarK);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var3, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var3, function5, i0Var3, function6);
            androidx.compose.runtime.j.r(i0Var3, qVarD4, function7);
            q qVarG2 = h2.g(n2.g(n2.s(nVar3, 120.0f), 108.0f), "rig-toing-dish-image-" + str);
            Object objU4 = i0Var3.U();
            if (objU4 == obj) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU4;
            boolean zI = i0Var3.i(view) | (i5 == 32);
            Object objU5 = i0Var3.U();
            if (zI || objU5 == obj) {
                objU5 = new in.swiggy.android.widget.compact.item.compose.e(9, view, function1);
                i0Var3.t0(objU5);
            }
            q qVarI4 = p.i(qVarG2, lVar2, null, false, null, null, (Function0) objU5, 28);
            z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode4 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
            q qVarD5 = j.d(i0Var3, qVarI4);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD3, function3);
            androidx.compose.runtime.j.r(i0Var3, kVarM4, function4);
            androidx.activity.a.u(iHashCode4, i0Var3, function5, i0Var3, function6);
            androidx.compose.runtime.j.r(i0Var3, qVarD5, function7);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, i0Var3, 0);
            hVar2 = hVar;
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.f fVar = hVar2.f73430f;
            if (fVar == null) {
                i0Var3.j0(-1917728932);
                i0Var3.s(false);
                gVar = gVar2;
                nVar = nVar3;
                i0Var2 = i0Var3;
                r2 = 0;
                f3 = 16.0f;
                z = true;
                unit = null;
                f2 = 6.0f;
                cVar = cVarA0;
            } else {
                i0Var3.j0(-1917728931);
                cVar = cVarA0;
                nVar = nVar3;
                gVar = gVar2;
                r2 = 0;
                z = true;
                f2 = 6.0f;
                in.swiggy.android.dls.compose.imagecard.g.b(fVar.f73425a, fVar.b, n2.f3607c, cVar, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !z3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 1798528, 16128);
                f3 = 16.0f;
                i0 i0Var4 = i0Var3;
                i0Var4.s(false);
                unit = Unit.f87273a;
                i0Var2 = i0Var4;
            }
            if (unit == null) {
                i0Var2.j0(-1917181347);
                androidx.compose.ui.graphics.painter.c cVar2 = cVar;
                in.swiggy.android.dls.compose.imagecard.g.a(cVar2, n2.f3607c, cVar2, null, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !z3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 224824, 0, 1920);
                i0Var2.s(r2);
            } else {
                i0Var2.j0(630874431);
                i0Var2.s(r2);
            }
            p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_first_revamped_shadow_toing, i0Var2, r2), null, n2.f3607c, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            boolean z6 = z;
            i0Var2.s(z6);
            i0Var2.s(z6);
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.g gVar3 = hVar2.f73437m;
            androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3660a;
            if (gVar3 == null) {
                i0Var2.j0(-2127377875);
                i0Var2.s(r2);
                nVar2 = nVar;
                z2 = true;
            } else {
                i0Var2.j0(-2127377874);
                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(22.0f);
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.f fVar2 = gVar3.f73426a;
                nVar2 = nVar;
                z2 = true;
                in.swiggy.android.dls.compose.utils.f.a(fVar2.f73425a, fVar2.b, iS, -1, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 89.0f, 1, n2.g(k.o(wVar3.a(nVar2, gVar), f2, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 22.0f)), i0Var2, 3072);
                i0Var2.s(r2);
            }
            function2 = function1;
            b(hVar2, function2, wVar3.a(nVar2, androidx.compose.ui.b.f6886i), i0Var2, i4 & 126);
            i0Var2.s(z2);
            d(hVar2, i0Var2, i6);
            i0Var2.s(z2);
            qVar2 = nVar2;
            i0Var = i0Var2;
        } else {
            function2 = function1;
            i0Var3.c0();
            qVar2 = qVar;
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(hVar2, function2, qVar2, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x06dd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v7, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r19v3, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    public static final void b(h hVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        Function1 function2;
        ?? r13;
        y1 y1VarW;
        d dVar;
        y2 y2Var;
        int i4;
        n nVar;
        boolean z;
        q qVarB;
        Function2 function3;
        Context context;
        Function2 function4;
        Function2 function5;
        Function0 function0;
        ?? r3;
        String str;
        ?? r14;
        Function1 function6;
        Object obj;
        w0 w0Var;
        int i5;
        Context context2;
        ?? r10;
        androidx.compose.ui.g gVar;
        float f2;
        boolean z2;
        Object obj2;
        boolean zI;
        Object obj3;
        ?? r15;
        int i6;
        Object obj4;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6883f;
        androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6882e;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-911599019);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(hVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z3 = hVar.n;
            String str2 = hVar.f73427c;
            n nVar2 = n.b;
            w0 w0Var2 = l.f6605a;
            if (z3) {
                i0Var.j0(-386383475);
                i0Var.s(false);
                int i7 = i3;
                y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(hVar.q, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                Context context3 = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.add_button_touch_target);
                float fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.cart_button_touch_target);
                Object objU = i0Var.U();
                Object objD = objU;
                if (objU == w0Var2) {
                    objD = defpackage.w.d(i0Var);
                }
                androidx.compose.ui.focus.r rVar = (androidx.compose.ui.focus.r) objD;
                Object objU2 = i0Var.U();
                Object objD2 = objU2;
                if (objU2 == w0Var2) {
                    objD2 = defpackage.w.d(i0Var);
                }
                androidx.compose.ui.focus.r rVar2 = (androidx.compose.ui.focus.r) objD2;
                Object objU3 = i0Var.U();
                Object objE = objU3;
                if (objU3 == w0Var2) {
                    objE = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objE;
                Object objU4 = i0Var.U();
                Object objE2 = objU4;
                if (objU4 == w0Var2) {
                    objE2 = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objE2;
                Object objU5 = i0Var.U();
                Object objE3 = objU5;
                if (objU5 == w0Var2) {
                    objE3 = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objE3;
                boolean z4 = ((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() || ((Boolean) androidx.compose.foundation.interaction.e.b(lVar2, i0Var).getValue()).booleanValue() || ((Boolean) androidx.compose.foundation.interaction.e.b(lVar3, i0Var).getValue()).booleanValue();
                Object objU6 = i0Var.U();
                Object obj5 = objU6;
                if (objU6 == w0Var2) {
                    androidx.compose.animation.core.b bVarA = androidx.compose.animation.core.c.a(1.0f);
                    i0Var.t0(bVarA);
                    obj5 = bVarA;
                }
                androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) obj5;
                Object objU7 = i0Var.U();
                Object obj6 = objU7;
                if (objU7 == w0Var2) {
                    g1 g1VarP = androidx.compose.runtime.j.p(c(y2VarCollectAsStateWithLifecycle));
                    i0Var.t0(g1VarP);
                    obj6 = g1VarP;
                }
                g1 g1Var = (g1) obj6;
                Integer numValueOf = Integer.valueOf(c(y2VarCollectAsStateWithLifecycle));
                boolean zG = i0Var.g(y2VarCollectAsStateWithLifecycle) | i0Var.i(bVar);
                Object objU8 = i0Var.U();
                if (zG || objU8 == w0Var2) {
                    y2Var = y2VarCollectAsStateWithLifecycle;
                    objU8 = new HorizontalRxDishRevampedToingItemRendererKt$ToingDishAction$4$1(rVar, rVar2, bVar, y2Var, g1Var, null);
                    i0Var.t0(objU8);
                } else {
                    y2Var = y2VarCollectAsStateWithLifecycle;
                }
                androidx.compose.runtime.j.g(i0Var, numValueOf, (Function2) objU8);
                y2 y2VarA = androidx.compose.animation.core.e.a(((Number) y2Var.getValue()).intValue() == 0 ? 36.0f : 96.0f, androidx.compose.animation.core.c.i(context3.getResources().getInteger(in.swiggy.android.dls.l.add_button_animation_duration), 0, null, 6), "toing-add-button-width", i0Var, 384, 8);
                if (((Number) y2Var.getValue()).intValue() == 0) {
                    i4 = z4 ? in.swiggy.dls.toing.componentkit.b.toing_ck_add_button_compact_pressed : in.swiggy.dls.toing.componentkit.b.toing_ck_add_button_compact_default;
                } else {
                    i4 = z4 ? in.swiggy.dls.toing.componentkit.b.toing_ck_add_button_quantity_pressed : in.swiggy.dls.toing.componentkit.b.toing_ck_add_button_quantity_default;
                }
                a aVarF = f(i0Var, i4);
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
                q qVarG = n2.g(n2.s(n1.g(qVar, -10.0f, -9.0f), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a), 36.0f);
                boolean zI2 = i0Var.i(bVar);
                Object objU9 = i0Var.U();
                int i8 = 10;
                Object obj7 = objU9;
                if (zI2 || objU9 == w0Var2) {
                    in.swiggy.android.compose.search.result.overlays.g gVar4 = new in.swiggy.android.compose.search.result.overlays.g(bVar, i8);
                    i0Var.t0(gVar4);
                    obj7 = gVar4;
                }
                q qVarG2 = h2.g(androidx.compose.ui.graphics.i0.h(qVarG, (Function1) obj7).then(((Number) y2Var.getValue()).intValue() == 0 ? androidx.compose.ui.draw.n.e(nVar2, 8.0f, fVarB, false, 0L, 0L, 24) : nVar2), "rig-toing-add-" + str2);
                if (((Number) y2Var.getValue()).intValue() == 0) {
                    i0Var.j0(-363139923);
                    boolean zI3 = i0Var.i(view) | ((i7 & 112) == 32);
                    Object objU10 = i0Var.U();
                    if (zI3 || objU10 == w0Var2) {
                        i6 = 6;
                        in.swiggy.android.widget.compact.item.compose.e eVar = new in.swiggy.android.widget.compact.item.compose.e(6, view, function1);
                        i0Var.t0(eVar);
                        obj4 = eVar;
                    } else {
                        i6 = 6;
                        obj4 = objU10;
                    }
                    nVar = nVar2;
                    q qVarN = p.n(t.c(p.i(nVar2, lVar, null, false, null, null, (Function0) obj4, 28), rVar), false, 3);
                    boolean zI4 = i0Var.i(context3);
                    Object objU11 = i0Var.U();
                    Object obj8 = objU11;
                    if (zI4 || objU11 == w0Var2) {
                        in.swiggy.android.dls.compose.addbutton.d dVar2 = new in.swiggy.android.dls.compose.addbutton.d(context3, i6);
                        i0Var.t0(dVar2);
                        obj8 = dVar2;
                    }
                    z = false;
                    qVarB = r.b(qVarN, false, (Function1) obj8);
                    i0Var.s(false);
                } else {
                    nVar = nVar2;
                    z = false;
                    i0Var.j0(-362332931);
                    i0Var.s(false);
                    qVarB = nVar;
                }
                q qVarThen = qVarG2.then(qVarB);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar3, z);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = j.d(i0Var, qVarThen);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function7 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                Function2 function8 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, z0VarD, function8);
                Function2 function9 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function9);
                Integer numValueOf2 = Integer.valueOf(iHashCode);
                Function2 function10 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf2, function10);
                Function1 function11 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function11);
                Function2 function12 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function12);
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                if (aVarF == null) {
                    i0Var.j0(469642062);
                    r3 = 0;
                    i0Var.s(false);
                    function4 = function12;
                    function3 = function9;
                    function5 = function10;
                    function0 = function7;
                    str = str2;
                    context = context3;
                    r14 = i0Var;
                } else {
                    i0Var.j0(469642063);
                    i0 i0Var2 = i0Var;
                    function3 = function9;
                    context = context3;
                    function4 = function12;
                    function5 = function10;
                    function0 = function7;
                    r3 = 0;
                    str = str2;
                    p.a(aVarF, null, wVar.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0Var2.s(false);
                    r14 = i0Var2;
                }
                if (((Number) y2Var.getValue()).intValue() == 0) {
                    r14.j0(469916692);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.toing.componentkit.b.toing_ck_ic_add_icon_compact, r14, r3), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r14, 440, 120);
                    r14.s(r3);
                    function2 = function1;
                    z2 = true;
                    r15 = r14;
                } else {
                    r14.j0(470325365);
                    q qVarB2 = wVar.b(nVar);
                    y2 y2Var2 = y2Var;
                    boolean zG2 = r14.g(y2Var2);
                    Object objU12 = r14.U();
                    Object obj9 = objU12;
                    if (zG2 || objU12 == w0Var2) {
                        defpackage.r rVar3 = new defpackage.r(y2Var2, 26);
                        r14.t0(rVar3);
                        obj9 = rVar3;
                    }
                    q qVarN2 = p.n(r.b(qVarB2, true, (Function1) obj9), r3, 3);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar3, r3);
                    int iHashCode2 = Long.hashCode(r14.T);
                    androidx.compose.runtime.internal.k kVarM2 = r14.m();
                    q qVarD2 = j.d(r14, qVarN2);
                    r14.n0();
                    if (r14.S) {
                        r14.l(function0);
                    } else {
                        r14.w0();
                    }
                    androidx.compose.runtime.j.r(r14, z0VarD2, function8);
                    androidx.compose.runtime.j.r(r14, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, r14, function5, r14, function11);
                    androidx.compose.runtime.j.r(r14, qVarD2, function4);
                    String strValueOf = String.valueOf(((Number) y2Var2.getValue()).intValue());
                    TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                    TextColor textColor = TextColor.TEXT_COLOR_ADD_BUTTON;
                    r14.j0(468356887);
                    w wVar2 = (w) r14.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r14.s(r3);
                    long jD0 = wVar2.d0();
                    Object objU13 = r14.U();
                    Object obj10 = objU13;
                    if (objU13 == w0Var2) {
                        b0 b0Var = new b0(12);
                        r14.t0(b0Var);
                        obj10 = b0Var;
                    }
                    ?? r19 = r14;
                    x.g(strValueOf, textStyleV2, textColor, r.a(nVar, (Function1) obj10), 0, null, 0, false, null, false, null, new androidx.compose.ui.graphics.a0(jD0), null, r19, 432, 0, 6128);
                    ?? r16 = r19;
                    r16.s(true);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.toing.componentkit.b.toing_ck_ic_sub_icon_small, r16, r3);
                    androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6881d;
                    p.a(cVarA0, null, k.k(n2.o(wVar.a(nVar, gVar5), 34.0f), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r16, 56, 120);
                    q qVarK = n2.k(wVar.a(nVar, gVar5), fJ);
                    int i9 = i7 & 112;
                    int i10 = 32;
                    int i11 = (r16.i(view) ? 1 : 0) | (i9 == 32 ? 1 : r3);
                    Object objU14 = r16.U();
                    if (i11 != 0 || objU14 == w0Var2) {
                        function6 = function1;
                        in.swiggy.android.widget.compact.item.compose.e eVar2 = new in.swiggy.android.widget.compact.item.compose.e(7, view, function6);
                        r16.t0(eVar2);
                        obj = eVar2;
                    } else {
                        function6 = function1;
                        obj = objU14;
                    }
                    q qVarN3 = p.n(t.c(p.i(qVarK, lVar2, null, false, null, null, (Function0) obj, 28), rVar2), r3, 3);
                    Context context4 = context;
                    boolean zI5 = r16.i(context4);
                    Object objU15 = r16.U();
                    Object obj11 = objU15;
                    if (zI5 || objU15 == w0Var2) {
                        in.swiggy.android.dls.compose.addbutton.d dVar3 = new in.swiggy.android.dls.compose.addbutton.d(context4, 7);
                        r16.t0(dVar3);
                        obj11 = dVar3;
                    }
                    androidx.compose.foundation.layout.r.a(r.b(qVarN3, r3, (Function1) obj11), r16, r3);
                    if (((Number) y2Var2.getValue()).intValue() < 9999) {
                        r16.j0(472281620);
                        gVar = gVar2;
                        i5 = i9;
                        p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.toing.componentkit.b.toing_ck_ic_add_icon_small, r16, r3), null, k.k(n2.o(wVar.a(nVar, gVar2), 36.0f), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r16, 56, 120);
                        f2 = fJ2;
                        q qVarK2 = n2.k(n1.h(-f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar.a(nVar, gVar)), fJ);
                        i10 = 32;
                        boolean zI6 = r16.i(view) | (i5 == 32);
                        Object objU16 = r16.U();
                        if (zI6) {
                            w0Var = w0Var2;
                        } else {
                            w0Var = w0Var2;
                            if (objU16 != w0Var) {
                                function2 = function1;
                                obj2 = objU16;
                            }
                            q qVarI = p.i(qVarK2, lVar3, null, false, null, null, (Function0) obj2, 28);
                            context2 = context4;
                            zI = r16.i(context2);
                            Object objU17 = r16.U();
                            obj3 = objU17;
                            if (zI || objU17 == w0Var) {
                                in.swiggy.android.dls.compose.addbutton.d dVar4 = new in.swiggy.android.dls.compose.addbutton.d(context2, 8);
                                r16.t0(dVar4);
                                obj3 = dVar4;
                            }
                            r10 = 0;
                            androidx.compose.foundation.layout.r.a(r.b(qVarI, false, (Function1) obj3), r16, 0);
                        }
                        function2 = function1;
                        in.swiggy.android.widget.compact.item.compose.e eVar3 = new in.swiggy.android.widget.compact.item.compose.e(10, view, function2);
                        r16.t0(eVar3);
                        obj2 = eVar3;
                        q qVarI2 = p.i(qVarK2, lVar3, null, false, null, null, (Function0) obj2, 28);
                        context2 = context4;
                        zI = r16.i(context2);
                        Object objU18 = r16.U();
                        obj3 = objU18;
                        if (zI) {
                            in.swiggy.android.dls.compose.addbutton.d dVar5 = new in.swiggy.android.dls.compose.addbutton.d(context2, 8);
                            r16.t0(dVar5);
                            obj3 = dVar5;
                        } else {
                            in.swiggy.android.dls.compose.addbutton.d dVar6 = new in.swiggy.android.dls.compose.addbutton.d(context2, 8);
                            r16.t0(dVar6);
                            obj3 = dVar6;
                        }
                        r10 = 0;
                        androidx.compose.foundation.layout.r.a(r.b(qVarI2, false, (Function1) obj3), r16, 0);
                    } else {
                        w0Var = w0Var2;
                        i5 = i9;
                        context2 = context4;
                        r10 = r3;
                        function2 = function6;
                        gVar = gVar2;
                        f2 = fJ2;
                        r16.j0(445488103);
                    }
                    r16.s(r10);
                    q qVarG3 = h2.g(n2.o(wVar.a(nVar, gVar), f2), "rig-toing-cart-" + str);
                    boolean zI7 = r16.i(context2) | r16.i(view) | (i5 == i10);
                    Object objU19 = r16.U();
                    Object obj12 = objU19;
                    if (zI7 || objU19 == w0Var) {
                        in.swiggy.android.widget.dish.compose.factory.j jVar = new in.swiggy.android.widget.dish.compose.factory.j(5, context2, view, function2);
                        r16.t0(jVar);
                        obj12 = jVar;
                    }
                    z2 = true;
                    androidx.compose.foundation.layout.r.a(r.b(qVarG3, true, (Function1) obj12), r16, 0);
                    r16.s(false);
                    r15 = r16;
                }
                r15.s(z2);
                r13 = r15;
            } else {
                i0Var.j0(-367943652);
                String strA = hVar.o;
                if (strA == null) {
                    i0Var.j0(126679335);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.add_button_unavailable);
                    i0Var.s(false);
                } else {
                    i0Var.j0(126678095);
                    i0Var.s(false);
                }
                String str3 = strA;
                q qVarG4 = n2.g(n2.s(n1.g(qVar, -4.0f, -4.0f), 96.0f), 32.0f);
                i0Var.j0(468356887);
                w wVar3 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                q qVarG5 = h2.g(p.d(qVarG4, wVar3.Q1(), androidx.compose.foundation.shape.g.b(16.0f)), "rig-toing-unavailable-" + str2);
                boolean zG3 = i0Var.g(str3);
                Object objU20 = i0Var.U();
                Object obj13 = objU20;
                if (zG3 || objU20 == w0Var2) {
                    in.swiggy.android.header_widget.c cVar = new in.swiggy.android.header_widget.c(str3, 20);
                    i0Var.t0(cVar);
                    obj13 = cVar;
                }
                q qVarB3 = r.b(qVarG5, true, (Function1) obj13);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar3, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = j.d(i0Var, qVarB3);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function13 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function13);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                TextColor textColor2 = TextColor.TEXT_COLOR_ADD_BUTTON;
                q qVarM = k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2);
                Object objU21 = i0Var.U();
                Object obj14 = objU21;
                if (objU21 == w0Var2) {
                    b0 b0Var2 = new b0(11);
                    i0Var.t0(b0Var2);
                    obj14 = b0Var2;
                }
                x.g(str3, textStyleV3, textColor2, r.a(qVarM, (Function1) obj14), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 806904240, 0, 7552);
                i0Var.s(true);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    dVar = new d(hVar, function1, qVar, i2, 1);
                }
            }
            y1VarW.f6839d = dVar;
        }
        function2 = function1;
        i0Var.c0();
        r13 = i0Var;
        y1VarW = r13.w();
        if (y1VarW != null) {
            dVar = new d(hVar, function2, qVar, i2, 0);
            y1VarW.f6839d = dVar;
        }
    }

    public static final int c(y2 y2Var) {
        return ((Number) y2Var.getValue()).intValue();
    }

    public static final void d(h hVar, m mVar, int i2) {
        int i3;
        String strA;
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1778338039);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(hVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = hVar.f73433i;
            HorizontalRxDishRevampedToingItemDietaryClassification horizontalRxDishRevampedToingItemDietaryClassification = hVar.f73431g;
            boolean z = str == null || StringsKt.T(str);
            n nVar = n.b;
            q qVarO = k.o(n2.u(121.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarO);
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
            int[] iArr = f.f73380a;
            int i5 = iArr[horizontalRxDishRevampedToingItemDietaryClassification.ordinal()];
            if (i5 == 1) {
                i0Var.j0(2103236793);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_dietary_veg);
                i0Var.s(false);
            } else {
                if (i5 != 2) {
                    throw defpackage.w.y(2103233061, i0Var, false);
                }
                i0Var.j0(2103241731);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_dietary_non_veg);
                i0Var.s(false);
            }
            int i6 = iArr[horizontalRxDishRevampedToingItemDietaryClassification.ordinal()];
            if (i6 == 1) {
                i4 = i.dls_ic_veg_12dp;
            } else {
                if (i6 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i4 = i.dls_ic_non_veg_12dp;
            }
            long jP = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).p(12.0f);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            d1.a(dVar, "toing-dietary", strA);
            dVar.c(" ");
            String strM = hVar.f73429e;
            if (strM.length() > 10 && !StringsKt.K(strM.substring(0, 10), " ", false)) {
                strM = defpackage.w.m(strM.substring(0, 10), " ", strM.substring(10));
            }
            dVar.c(strM);
            x.d(k.o(n2.s(nVar, 121.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), dVar.j(), TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, 2, null, 2, false, null, o0.b(new Pair("toing-dietary", new b1(new e0(7, jP, jP), androidx.compose.runtime.internal.g.d(-1788972829, new sf(i4, 5), i0Var)))), false, i0Var, 1600902, 1440);
            e(hVar, k.o(nVar, 4.0f, z ? 8.0f : 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), i0Var, i3 & 14);
            if (z) {
                i0Var.j0(778360125);
                n1.a(i0Var, h2.g(n2.g(nVar, 6.0f), "rig-toing-regular-price-bottom-spacing-" + hVar.f73427c));
            } else {
                i0Var.j0(764187235);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(hVar, i2, 19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    public static final void e(final h hVar, final q qVar, m mVar, final int i2) {
        int i3;
        final ?? r1;
        final h hVar2;
        i0 i0Var;
        q qVarD;
        Function2 function2;
        boolean z;
        i0 i0Var2;
        final q qVar2 = qVar;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-858296945);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var3.g(hVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.g(qVar2) ? 32 : 16;
        }
        final int i4 = 0;
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = hVar.f73433i;
            if (str == null || StringsKt.T(str)) {
                i0Var3.j0(-1583812407);
                x.g(hVar.f73432h, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVar, 0, null, 0, false, null, false, null, null, null, i0Var3, ((i3 << 6) & 7168) | 432, 0, 8176);
                i0Var3.s(false);
                y1 y1VarW = i0Var3.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.e
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    g.e(hVar, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    g.e(hVar, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var3.j0(-1598552845);
            i0Var3.s(false);
            boolean z2 = hVar.f73436l == HorizontalRxDishRevampedToingItemOfferKind.DEAL_RUSH;
            String str2 = hVar.f73434j;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = hVar.f73435k;
            String str4 = str3 != null ? str3 : "";
            boolean z3 = z2 && str2.length() > 0 && str4.length() > 0;
            a aVarF = f(i0Var3, in.swiggy.dls.componentkit.f.dls_ck_bg_coloured_price_toing);
            androidx.compose.foundation.shape.f fVarB = str2.length() == 0 ? androidx.compose.foundation.shape.g.b(6.0f) : androidx.compose.foundation.shape.g.c(6.0f, 2.0f, 2.0f, 6.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            q qVarD2 = j.d(i0Var3, qVar2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function5);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function1);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function6);
            String str5 = hVar.f73433i;
            if (str5 == null) {
                defpackage.e.f("Required value was null.");
                return;
            }
            androidx.compose.foundation.shape.f fVar = fVarB;
            boolean z4 = z2;
            String str6 = str2;
            String str7 = str4;
            x.g(str5, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var3, 432, 384, 4088);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            n nVar = n.b;
            q qVarO = k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            if (z4) {
                i0Var3.j0(2089965626);
                i0Var3.j0(468356887);
                w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                qVarD = p.d(nVar, wVar.A(), fVar);
                i0Var3.s(false);
            } else {
                i0Var3.j0(2090185695);
                i0Var3.s(false);
                qVarD = nVar;
            }
            q qVarThen = qVarO.then(qVarD);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            q qVarD3 = j.d(i0Var3, qVarThen);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var3, function5, i0Var3, function1);
            androidx.compose.runtime.j.r(i0Var3, qVarD3, function6);
            if (aVarF == null || z4) {
                aVarF = null;
            }
            if (aVarF == null) {
                i0Var3.j0(224474284);
                i0Var3.s(false);
                function2 = function6;
            } else {
                i0Var3.j0(224474285);
                function2 = function6;
                p.a(aVarF, null, androidx.compose.foundation.layout.w.f3660a.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var3.s(false);
            }
            x.g(hVar.f73432h, TextStyleV2.BODY3_NEUTRAL_BOLD, z4 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.SPECIAL_PRICE_TEXT, k.n(nVar, 5.0f, 1.0f, 6.0f, 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var3, 3120, 0, 8176);
            i0 i0Var4 = i0Var3;
            i0Var4.s(true);
            if (z3) {
                i0Var4.j0(2091257737);
                q qVarO2 = k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
                int iHashCode3 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                q qVarD4 = j.d(i0Var4, qVarO2);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, a0VarA, function3);
                androidx.compose.runtime.j.r(i0Var4, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var4, function5, i0Var4, function1);
                androidx.compose.runtime.j.r(i0Var4, qVarD4, function2);
                TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.FOOD_DEAL_RUSH_PRIMARY;
                z = true;
                x.g(str6, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var4, 805306800, 0, 7672);
                x.g(str7, TextStyleV2.CAPTION_NEUTRAL_BLACK, textColor, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var4, 805309872, 0, 7664);
                i0 i0Var5 = i0Var4;
                i0Var5.s(true);
                i0Var2 = i0Var5;
            } else {
                z = true;
                i0Var4.j0(2073725687);
                i0Var2 = i0Var4;
            }
            i0Var2.s(false);
            i0Var2.s(z);
            hVar2 = hVar;
            qVar2 = qVar;
            r1 = z;
            i0Var = i0Var2;
        } else {
            r1 = 1;
            hVar2 = hVar;
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = r1;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            g.e(hVar2, qVar2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            g.e(hVar2, qVar2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final a f(m mVar, int i2) {
        Drawable drawableMutate;
        i0 i0Var = (i0) mVar;
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        boolean zG = i0Var.g(context) | i0Var.e(i2);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            Drawable drawable = context.getDrawable(i2);
            objU = (drawable == null || (drawableMutate = drawable.mutate()) == null) ? null : new a(drawableMutate);
            i0Var.t0(objU);
        }
        return (a) objU;
    }
}
