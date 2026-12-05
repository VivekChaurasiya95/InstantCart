package in.swiggy.android.widget.rig.compose;

import android.content.res.Resources;
import android.view.View;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.s2;
import androidx.compose.material.t2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardOfferLocalIcon;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class t0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void a(List list, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        ?? r3;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        boolean z2;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1276199358);
        int i3 = (i0Var2.i(list) ? 4 : 2) | i2 | (i0Var2.g(qVar) ? 32 : 16);
        boolean z3 = true;
        boolean z4 = false;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(6.0f, true, new androidx.appcompat.app.c0(false)), fVar, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var2.j0(1459994004);
            Iterator it = list.iterator();
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            while (it.hasNext()) {
                in.swiggy.android.widget.rig.compose.kit.x xVar = (in.swiggy.android.widget.rig.compose.kit.x) it.next();
                i0Var3.g0(-743663437, xVar.getId());
                if (xVar instanceof in.swiggy.android.widget.rig.compose.kit.n0) {
                    i0Var3.j0(-1578661710);
                    in.swiggy.android.widget.rig.compose.kit.n0 n0Var = (in.swiggy.android.widget.rig.compose.kit.n0) xVar;
                    u(n0Var.b, 18, n0Var.f77765c, i0Var3, 48, 0);
                    i0Var3.s(z4);
                    z = z3;
                    z2 = z4;
                } else {
                    if (!(xVar instanceof in.swiggy.android.widget.rig.compose.kit.z0)) {
                        throw defpackage.w.y(-743662459, i0Var3, z4);
                    }
                    i0Var3.j0(-1578283913);
                    boolean zG = i0Var3.g(xVar);
                    Object objU = i0Var3.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new h(xVar, 8);
                        i0Var3.t0(objU);
                    }
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(nVar, z4, (Function1) objU);
                    i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var3, 48);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarB);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function1);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.widget.rig.compose.kit.z0 z0Var = (in.swiggy.android.widget.rig.compose.kit.z0) xVar;
                    in.swiggy.android.widget.rig.compose.kit.e eVar = z0Var.f77853c;
                    if (eVar == null) {
                        i0Var3.j0(-2080979118);
                        i0Var3.s(z4);
                    } else {
                        i0Var3.j0(-2080979117);
                        u(eVar, 18, null, i0Var3, 48, 4);
                        com.swiggy.gandalf.widgets.v2.h.v(nVar, 4.0f, i0Var3, z4);
                    }
                    androidx.compose.runtime.i0 i0Var4 = i0Var3;
                    z = z3;
                    z2 = z4;
                    com.facebook.internal.x.g(z0Var.b, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var4, 1597872, 0, 8104);
                    i0Var3 = i0Var4;
                    i0Var3.s(z);
                    i0Var3.s(z2);
                }
                i0Var3.s(z2);
                z4 = z2;
                z3 = z;
                fVar = fVar;
                i0Var3 = i0Var3;
            }
            boolean z5 = z3;
            i0Var3.s(z4);
            i0Var3.s(z5);
            r3 = z5;
            i0Var = i0Var3;
        } else {
            r3 = 1;
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.k(list, qVar, i2, r3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public static final void b(in.swiggy.android.widget.rig.compose.kit.d0 d0Var, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        Function2 function2;
        Function2 function3;
        ?? r3;
        String str;
        int i3;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.i0 i0Var3;
        in.swiggy.android.widget.rig.compose.kit.d0 d0Var2 = d0Var;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(-1915878801);
        int i4 = i2 | (i0Var4.g(d0Var2) ? 4 : 2) | (i0Var4.i(function1) ? 32 : 16) | (i0Var4.g(qVar) ? 256 : 128);
        if (i0Var4.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6886i;
            Object objU = i0Var4.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(24);
                i0Var4.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVar, (Function1) objU);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function8);
            IntrinsicSize intrinsicSize = IntrinsicSize.Max;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = n2.i(63.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.u(85.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n1.i(nVar2, intrinsicSize)));
            boolean z2 = (i4 & 112) == 32;
            Object objU2 = i0Var4.U();
            if (z2 || objU2 == obj) {
                z = false;
                objU2 = new e0(0, function1);
                i0Var4.t0(objU2);
            } else {
                z = false;
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarI, (Function1) objU2);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarH);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var4, function6, i0Var4, function7);
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function8);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_sla_bg, i0Var4, 0);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar3 = nVar2;
            androidx.compose.foundation.p.a(cVarA0, null, wVar.b(nVar2), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.o;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar3, 8.0f, 8.0f, 8.0f, 12.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var4, 48);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarN);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var4, function6, i0Var4, function7);
            androidx.compose.runtime.j.r(i0Var4, qVarD3, function8);
            d0Var.getClass();
            String str2 = d0Var.f77671a;
            i0Var4.j0(-898936123);
            i0Var4.s(false);
            if (str2 == null) {
                i0Var4.j0(-898784254);
                i0Var4.s(false);
                function3 = function8;
                d0Var2 = d0Var;
                r3 = 0;
                function2 = function4;
                i3 = 1;
                str = str2;
                i0Var2 = i0Var4;
            } else {
                i0Var4.j0(-898784253);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var4, 48);
                int iHashCode4 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, nVar3);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, i2VarA, function4);
                androidx.compose.runtime.j.r(i0Var4, kVarM4, function5);
                androidx.activity.a.u(iHashCode4, i0Var4, function6, i0Var4, function7);
                androidx.compose.runtime.j.r(i0Var4, qVarD4, function8);
                function2 = function4;
                function3 = function8;
                d0Var2 = d0Var;
                r3 = 0;
                com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_BOLD, d0Var.f77672c, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 24624, 0, 8168);
                str = str2;
                androidx.compose.runtime.i0 i0Var5 = i0Var4;
                if (d0Var2.f77673d == null) {
                    i0Var5.j0(-802410745);
                    i0Var5.s(false);
                    nVar3 = nVar3;
                } else {
                    nVar3 = nVar3;
                    com.swiggy.assure.v1.x0.t(i0Var5, -802410744, nVar3, 2.0f, i0Var5);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(c.rig_restaurant_card_bolt, i0Var5, 0), null, n2.g(n2.s(nVar3, 7.0f), 8.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(d0Var2.f77672c, i0Var5), 5), i0Var5, 440, 56);
                    i0Var5.s(false);
                }
                i3 = 1;
                i0Var5.s(true);
                i0Var5.s(false);
                i0Var2 = i0Var5;
            }
            if (str == null || StringsKt.T(str)) {
                i0Var2.j0(-955800011);
            } else {
                i0Var2.j0(-897305863);
                androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, i3, nVar3), 1.0f), 1.0f);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(r3);
                n1.a(i0Var2, androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(wVar2.Q1()), new androidx.compose.ui.graphics.a0(androidx.compose.ui.text.android.k.e(d0Var2.f77676g, i0Var2))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
            }
            i0Var2.s(r3);
            int i5 = i3;
            String str3 = d0Var2.f77674e;
            if (str3 == null) {
                i0Var2.j0(-896608550);
                i0Var2.s(r3);
                nVar = nVar3;
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(-896608549);
                androidx.compose.runtime.i0 i0Var6 = i0Var2;
                nVar = nVar3;
                com.facebook.internal.x.g(str3, TextStyleV2.CAPTION_NEUTRAL_BOLD, d0Var2.f77676g, androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1, null, 0, false, null, false, null, null, null, i0Var6, 27696, 0, 8160);
                androidx.compose.runtime.i0 i0Var7 = i0Var6;
                i0Var7.s(r3);
                i0Var3 = i0Var7;
            }
            i0Var3.s(i5);
            i0Var3.s(i5);
            in.swiggy.android.widget.rig.compose.kit.p0 p0Var = d0Var2.f77677h;
            if (p0Var == null) {
                i0Var3.j0(389845561);
            } else {
                i0Var3.j0(389845562);
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
                androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(n2.o(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -12.0f, i5, wVar.a(nVar, androidx.compose.ui.b.f6880c)), 26.0f), androidx.compose.foundation.shape.g.f4514a);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(r3);
                androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(qVarA2, wVar3.Q1(), androidx.compose.ui.graphics.i0.b);
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, r3);
                int iHashCode5 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var3, qVarD5);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD3, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM5, function5);
                androidx.activity.a.u(iHashCode5, i0Var3, function6, i0Var3, function7);
                androidx.compose.runtime.j.r(i0Var3, qVarD6, function3);
                c(p0Var, i0Var3, r3);
                i0Var3.s(i5);
            }
            i0Var3.s(r3);
            i0Var3.s(i5);
            i0Var = i0Var3;
        } else {
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(d0Var2, function1, qVar, i2, 13);
        }
    }

    public static final void c(in.swiggy.android.widget.rig.compose.kit.p0 p0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(854234401);
        int i4 = (i0Var.g(p0Var) ? 4 : 2) | i2;
        if (!i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            i0Var.c0();
        } else {
            if (!(p0Var instanceof in.swiggy.android.widget.rig.compose.kit.p0)) {
                throw defpackage.w.y(580510455, i0Var, false);
            }
            i0Var.j0(816707200);
            int i5 = s0.f77908d[p0Var.f77769a.ordinal()];
            if (i5 == 1) {
                i3 = in.swiggy.android.widget.restaurant.commons.d.ic_one_logo_complete;
            } else if (i5 == 2) {
                i3 = in.swiggy.android.dls.i.one_lite_horizontal_logo;
            } else if (i5 == 3) {
                i3 = in.swiggy.android.dls.i.dls_ck_one_blck_star;
            } else if (i5 == 4) {
                i3 = c.rig_restaurant_card_pocket_hero;
            } else {
                if (i5 != 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter_big_cards;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.g(androidx.compose.ui.n.b, 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(p0Var, i2, 2);
        }
    }

    public static final void d(in.swiggy.android.widget.rig.compose.kit.g0 g0Var, float f2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.w0 w0Var;
        float f3;
        boolean z;
        androidx.compose.runtime.w0 w0Var2;
        androidx.compose.runtime.w0 w0Var3;
        boolean z2;
        androidx.compose.foundation.layout.f fVar;
        boolean z3;
        float f4;
        boolean z4;
        androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2130313313);
        int i3 = i2 | (i0Var.g(g0Var) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            float f5 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(f2 - 12.0f))).f8729a;
            g0Var.getClass();
            in.swiggy.android.widget.rig.compose.kit.x0 x0Var = g0Var.f77699f;
            List list = g0Var.f77697d;
            boolean zIsEmpty = list.isEmpty();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), 12.0f, !zIsEmpty ? 8.0f : 12.0f, 12.0f, x0Var == null ? 10.0f : 12.0f);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var4 = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var4) {
                objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(25);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarN, (Function1) objU);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            if (zIsEmpty) {
                w0Var = w0Var4;
                f3 = 1.0f;
                z = false;
                i0Var.j0(1994852665);
            } else {
                i0Var.j0(2059041420);
                f3 = 1.0f;
                w0Var = w0Var4;
                z = false;
                a(CollectionsKt.w0(list, 2), androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, 0);
            }
            i0Var.s(z);
            String str = g0Var.f77695a;
            TextStyleV2 textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.runtime.w0 w0Var5 = w0Var;
            androidx.compose.ui.n nVar2 = nVar;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var5) {
                objU2 = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(26);
                i0Var.t0(objU2);
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) objU2), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            in.swiggy.android.widget.rig.compose.kit.y0 y0Var = g0Var.f77698e;
            if (y0Var == null) {
                i0Var.j0(2059735013);
                i0Var.s(false);
                z2 = false;
                w0Var3 = w0Var5;
            } else {
                i0Var.j0(2059735014);
                String str2 = y0Var.f77848a;
                TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                TextColor textColor2 = y0Var.b;
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean zG = i0Var.g(y0Var);
                Object objU3 = i0Var.U();
                if (zG) {
                    w0Var2 = w0Var5;
                } else {
                    w0Var2 = w0Var5;
                    if (objU3 == w0Var2) {
                    }
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU3);
                    w0Var3 = w0Var2;
                    com.facebook.internal.x.g(str2, textStyleV3, textColor2, qVarB, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
                    i0Var = i0Var;
                    z2 = false;
                    i0Var.s(false);
                }
                objU3 = new h(y0Var, 4);
                i0Var.t0(objU3);
                androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU3);
                w0Var3 = w0Var2;
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, qVarB2, 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
                i0Var = i0Var;
                z2 = false;
                i0Var.s(false);
            }
            in.swiggy.android.widget.rig.compose.kit.e0 e0Var = g0Var.f77696c;
            androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.k.f3586a;
            if (e0Var == null) {
                i0Var.j0(2060307521);
                i0Var.s(z2);
                fVar = fVar3;
                f4 = 1.0f;
                z3 = true;
            } else {
                i0Var.j0(2060307522);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean zG2 = i0Var.g(e0Var);
                Object objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var3) {
                    objU4 = new h(e0Var, 5);
                    i0Var.t0(objU4);
                }
                androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarO3, false, (Function1) objU4);
                i2 i2VarA = g2.a(fVar3, fVar2, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB3);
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
                in.swiggy.android.widget.rig.compose.kit.l lVar = e0Var.f77684d;
                RatingAssetBracket ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                RatingAssetBracket ratingAssetBracket2 = lVar.f77743a;
                ConfigurableRatingType configurableRatingType = lVar.f77744c;
                float f6 = lVar.f77745d;
                ratingAssetBracket2.getClass();
                ratingAssetBracket.getClass();
                configurableRatingType.getClass();
                y0.j(new in.swiggy.android.widget.rig.compose.kit.l(ratingAssetBracket2, ratingAssetBracket, configurableRatingType, f6), null, n2.o(nVar2, 12.0f), i0Var, 432);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                String str3 = e0Var.f77682a;
                TextStyleV2 textStyleV4 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                TextColor textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                nVar2 = nVar2;
                fVar = fVar3;
                com.facebook.internal.x.g(str3, textStyleV4, textColor3, qVarO4, 1, null, 0, false, null, false, null, null, null, i0Var2, 28080, 0, 8160);
                i0Var = i0Var2;
                String str4 = e0Var.b;
                if (str4 == null) {
                    i0Var.j0(-590886643);
                    z2 = false;
                    i0Var.s(false);
                    f4 = 1.0f;
                    z3 = true;
                } else {
                    i0Var.j0(-590886642);
                    z3 = true;
                    f4 = 1.0f;
                    com.facebook.internal.x.g(str4, textStyleV4, textColor3, androidx.compose.foundation.layout.k.o(new r1(1.0f, true), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                    i0Var = i0Var;
                    z2 = false;
                    i0Var.s(false);
                }
                i0Var.s(z3);
                i0Var.s(z2);
            }
            if (x0Var == null) {
                i0Var.j0(2062346453);
                i0Var.s(z2);
                z4 = z3;
            } else {
                i0Var.j0(2062346454);
                androidx.compose.ui.n nVar3 = nVar2;
                androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7.0f, 5), f4), f4);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b));
                boolean zG3 = i0Var.g(x0Var);
                Object objU5 = i0Var.U();
                if (zG3 || objU5 == w0Var3) {
                    objU5 = new h(x0Var, 6);
                    i0Var.t0(objU5);
                }
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(nVar3, false, (Function1) objU5);
                i2 i2VarA2 = g2.a(fVar, fVar2, i0Var, 48);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarB4);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                androidx.compose.ui.q qVarO5 = n2.o(nVar3, 14.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO5);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
                z4 = z3;
                u(x0Var.b, 14, null, i0Var, 48, 4);
                i0Var.s(z4);
                androidx.compose.runtime.i0 i0Var3 = i0Var;
                com.facebook.internal.x.g(x0Var.f77844a, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(new r1(f4, z4), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                i0Var = i0Var3;
                i0Var.s(z4);
                i0Var.s(false);
            }
            i0Var.s(z4);
        } else {
            f2 = f2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.d(g0Var, f2, i2, 2);
        }
    }

    public static final void e(int i2, int i3, androidx.compose.runtime.m mVar, String str, Function0 function0) {
        int i4;
        Function0 function1;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1518487980);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            function1 = function0;
            i4 |= i0Var.i(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            String quantityString = ((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getQuantityString(in.swiggy.dls.componentkit.j.dls_ck_offers_count_v2, i2, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            String str2 = str == null ? quantityString : str;
            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(nVar, false, str2, kVar, null, function1, 9);
            boolean z = (i4 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new l0(str, 1);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarK, false, (Function1) objU);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(quantityString, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
            i0Var = i0Var;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_chevron_right_secondary, i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.screen.e(i2, str, function0, i3, 2);
        }
    }

    public static final void f(String str, TextStyleV2 textStyleV2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(645211376);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            com.facebook.internal.x.g(str, textStyleV2, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 24960 | (i3 & 112), 0, 8168);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(str, textStyleV2, i2, 14);
        }
    }

    public static final void g(final in.swiggy.android.widget.rig.compose.kit.q0 q0Var, final boolean z, final float f2, boolean z2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        boolean z3;
        int i4;
        androidx.compose.runtime.i0 i0Var;
        final boolean z4;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1478082692);
        int i5 = (i0Var2.g(q0Var) ? 4 : 2) | i2 | (i0Var2.h(z) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= i0Var2.d(f2) ? 256 : 128;
        }
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            z3 = z2;
        } else {
            z3 = z2;
            i4 = i5 | (i0Var2.h(z3) ? 2048 : 1024);
        }
        if (i0Var2.Z(i4 & 1, (i4 & 1171) != 1170)) {
            z4 = i6 != 0 ? false : z3;
            in.swiggy.android.widget.rig.compose.kit.e eVar = q0Var.b;
            String str = eVar.f77680a;
            in.swiggy.android.dls.imageloading.a aVar = eVar.b;
            String str2 = eVar.f77681c;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing, i0Var2, 0);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(29);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(k0Var, (Function1) objU);
            boolean z5 = ((i4 & 7168) == 2048) | ((i4 & 896) == 256);
            Object objU2 = i0Var2.U();
            if (z5 || objU2 == w0Var) {
                objU2 = new Function1() { // from class: in.swiggy.android.widget.rig.compose.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                        w0Var2.getClass();
                        if (z4) {
                            w0Var2.F(Float.intBitsToFloat((int) (w0Var2.r >> 32)) * (-f2) * 0.25f);
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU2);
            }
            i0Var = i0Var2;
            in.swiggy.android.dls.compose.imagecard.g.b(str, aVar, androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU2), cVarA0, str2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 1773568 | ((i4 << 18) & 29360128), 16128);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z4 = z3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.rig.compose.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t0.g(q0Var, z, f2, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x037b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0382  */
    /* JADX WARN: Code duplicated, block: B:105:0x0385  */
    /* JADX WARN: Code duplicated, block: B:109:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:111:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:114:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:118:0x0448  */
    /* JADX WARN: Code duplicated, block: B:121:0x0457  */
    /* JADX WARN: Code duplicated, block: B:122:0x0462  */
    /* JADX WARN: Code duplicated, block: B:124:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:127:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:129:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x051a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0525  */
    /* JADX WARN: Code duplicated, block: B:136:0x0527  */
    /* JADX WARN: Code duplicated, block: B:138:0x052a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0535  */
    /* JADX WARN: Code duplicated, block: B:142:0x055e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0566  */
    /* JADX WARN: Code duplicated, block: B:147:0x0569  */
    /* JADX WARN: Code duplicated, block: B:149:0x0574  */
    /* JADX WARN: Code duplicated, block: B:84:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:88:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x0318  */
    /* JADX WARN: Code duplicated, block: B:91:0x031a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0323  */
    /* JADX WARN: Code duplicated, block: B:98:0x0362  */
    public static final void h(in.swiggy.android.widget.rig.compose.kit.c1 c1Var, in.swiggy.android.widget.rig.compose.kit.q0 q0Var, Function1 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f2;
        boolean z;
        in.swiggy.android.widget.rig.compose.kit.o0 o0Var;
        char c2;
        int i4;
        in.swiggy.android.widget.rig.compose.kit.g0 g0Var;
        androidx.compose.runtime.w0 w0Var;
        in.swiggy.android.widget.rig.compose.kit.m0 m0Var;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.h1 h1Var;
        in.swiggy.android.widget.rig.compose.kit.k0 k0Var;
        int i5;
        androidx.compose.runtime.w0 w0Var2;
        androidx.compose.runtime.w0 w0Var3;
        Function0 function0;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        Function1 function6;
        Function2 function7;
        in.swiggy.android.widget.rig.compose.kit.w0 w0Var4;
        in.swiggy.android.widget.rig.compose.kit.w0 w0Var5;
        Function2 function8;
        Function0 function9;
        Function2 function10;
        androidx.compose.ui.n nVar2;
        androidx.compose.foundation.layout.w wVar;
        Function2 function11;
        boolean z2;
        in.swiggy.android.widget.rig.compose.kit.m0 m0Var2;
        in.swiggy.android.widget.rig.compose.kit.k0 k0Var2;
        boolean z3;
        float f3;
        boolean z4;
        int i6;
        in.swiggy.android.widget.rig.compose.kit.c0 c0Var;
        Object objU;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z5;
        String str5;
        boolean z6;
        Object objU2;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6884g;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1360640856);
        int i7 = i2 & 6;
        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
        if (i7 == 0) {
            i3 = (i0Var.g(wVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(c1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(q0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            in.swiggy.android.widget.rig.compose.kit.g0 g0Var2 = c1Var.f77660d;
            String str6 = c1Var.f77659c;
            in.swiggy.android.widget.rig.compose.kit.m0 m0Var3 = c1Var.f77662f;
            in.swiggy.android.widget.rig.compose.kit.k0 k0Var3 = c1Var.f77664h;
            boolean z7 = g0Var2.f77701h.f77841a || m0Var3.f77759a || k0Var3.f77734a;
            boolean zG = i0Var.g(str6);
            Object objU3 = i0Var.U();
            androidx.compose.runtime.w0 w0Var6 = androidx.compose.runtime.l.f6605a;
            if (zG || objU3 == w0Var6) {
                objU3 = androidx.compose.runtime.t.p(0);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU3;
            if (z7) {
                i0Var.j0(1050078186);
                float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).n0(((Number) h1Var2.getValue()).intValue()) + 16.0f;
                i0Var.s(false);
                f2 = fN0;
            } else {
                i0Var.j0(1050167714);
                i0Var.s(false);
                f2 = 16.0f;
            }
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            if (z7) {
                i0Var.j0(1050414319);
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar3, 1.0f), 55.0f);
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.c(0.2f, wVar3.d1(), 14), i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                o0Var = null;
                i4 = 6;
                n1.a(i0Var, androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar4.d1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
                z = false;
                i0Var.s(false);
                c2 = 59802;
            } else {
                z = false;
                o0Var = null;
                c2 = 59802;
                i4 = 6;
                i0Var.j0(1026812314);
                i0Var.s(false);
            }
            in.swiggy.android.widget.rig.compose.kit.o0 o0Var2 = q0Var != null ? q0Var.f77784c : o0Var;
            if (o0Var2 == null) {
                i0Var.j0(1050953470);
                i0Var.s(z);
                g0Var = g0Var2;
                i5 = i4;
                w0Var = w0Var6;
                m0Var = m0Var3;
                h1Var = h1Var2;
                k0Var = k0Var3;
                nVar = nVar3;
            } else {
                i0Var.j0(1050953471);
                String str7 = o0Var2.f77767a;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
                androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(8.0f, androidx.compose.foundation.layout.k.o(wVar2.a(nVar3, androidx.compose.ui.b.f6879a), 8.0f, 12.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarI, androidx.compose.ui.graphics.a0.c(0.45f, wVar5.d1(), 14), androidx.compose.ui.graphics.i0.b), 8.0f, 4.0f);
                Object objU4 = i0Var.U();
                if (objU4 == w0Var6) {
                    objU4 = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(27);
                    i0Var.t0(objU4);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarL, (Function1) objU4);
                g0Var = g0Var2;
                w0Var = w0Var6;
                m0Var = m0Var3;
                nVar = nVar3;
                h1Var = h1Var2;
                k0Var = k0Var3;
                i5 = 6;
                z = false;
                com.facebook.internal.x.g(str7, textStyleV2, textColor, qVarA, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                i0Var.s(false);
            }
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(z));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar4 = nVar;
            androidx.compose.ui.q qVarA2 = wVar2.a(nVar4, androidx.compose.ui.b.f6880c);
            androidx.compose.runtime.h1 h1Var3 = h1Var;
            boolean zG2 = i0Var.g(h1Var3);
            Object objU5 = i0Var.U();
            if (zG2) {
                w0Var2 = w0Var;
            } else {
                w0Var2 = w0Var;
                if (objU5 == w0Var2) {
                }
                w0Var3 = w0Var2;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.layout.f0.h(qVarA2, (Function1) objU5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA = g2.a(hVar, fVar, i0Var, 54);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function4);
                Integer numValueOf = Integer.valueOf(iHashCode);
                function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
                function6 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function6);
                function7 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function7);
                w0Var4 = g0Var.f77701h;
                w0Var5 = g0Var.f77701h;
                if (w0Var4.f77841a) {
                    i0Var.j0(428176233);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ad_tag_vertical_listing, i0Var, 0);
                    String str8 = w0Var5.b;
                    androidx.compose.ui.q qVarG2 = n2.g(nVar4, 22.0f);
                    if ((i3 & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objU2 = i0Var.U();
                    if (z6 || objU2 == w0Var3) {
                        objU2 = new e0(1, function2);
                        i0Var.t0(objU2);
                    }
                    function9 = function0;
                    function11 = function7;
                    function10 = function3;
                    nVar2 = nVar4;
                    function8 = function4;
                    wVar = wVar2;
                    androidx.compose.foundation.p.a(cVarA0, str8, androidx.compose.ui.layout.f0.h(qVarG2, (Function1) objU2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 8, 120);
                    z2 = false;
                } else {
                    function8 = function4;
                    function9 = function0;
                    function10 = function3;
                    nVar2 = nVar4;
                    wVar = wVar2;
                    function11 = function7;
                    z2 = false;
                    i0Var.j0(402567102);
                }
                i0Var.s(z2);
                m0Var2 = m0Var;
                if (m0Var2.f77760c) {
                    k0Var2 = k0Var;
                } else {
                    k0Var2 = k0Var;
                    if (k0Var2.f77735c) {
                        z3 = false;
                    }
                    boolean z8 = m0Var2.f77759a;
                    boolean z9 = m0Var2.b;
                    String str9 = m0Var2.f77761d;
                    String str10 = m0Var2.f77762e;
                    str9.getClass();
                    str10.getClass();
                    t(str6, new in.swiggy.android.widget.rig.compose.kit.m0(str9, str10, z8, z9, z3), function1, i0Var, (i3 >> 3) & 896);
                    if (k0Var2.f77735c) {
                        i0Var.j0(429187205);
                        p(i0Var, 0);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(429252429);
                        o(k0Var2, function1, i0Var, (i3 >> 6) & 112);
                        i0Var.s(false);
                    }
                    i0Var.s(true);
                    if (z7 || w0Var5.f77842c != null) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z4 = false;
                        i6 = 14;
                        i0Var.j0(1026812314);
                    } else {
                        i0Var.j0(1053726917);
                        androidx.compose.ui.q qVarG3 = n2.g(n2.e(wVar.a(nVar2, gVar), 1.0f), 32.0f);
                        i0Var.j0(468356887);
                        z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                        in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var2);
                        z4 = false;
                        i0Var.s(false);
                        long jD1 = wVar6.d1();
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i6 = 14;
                        androidx.compose.ui.graphics.a0 a0VarM2 = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jD1, 14), i0Var, 468356887);
                        in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var2);
                        i0Var.s(false);
                        n1.a(i0Var, androidx.compose.foundation.p.c(qVarG3, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM2, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.1f, wVar7.d1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, i5));
                    }
                    i0Var.s(z4);
                    c0Var = w0Var5.f77842c;
                    if (c0Var == null) {
                        i0Var.j0(1054462732);
                        i0Var.s(z4);
                    } else {
                        i0Var.j0(1054462733);
                        androidx.compose.ui.q qVarE = n2.e(wVar.a(nVar2, gVar), 1.0f);
                        i0Var.j0(468356887);
                        z2 z2Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                        in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var3);
                        i0Var.s(z4);
                        androidx.compose.ui.graphics.a0 a0VarM3 = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.c(f3, wVar8.d1(), i6), i0Var, 468356887);
                        in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var3);
                        i0Var.s(z4);
                        androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(qVarE, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM3, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.8f, wVar9.d1(), i6))), f3, f3, i6), null, 6), 12.0f, 28.0f, 12.0f, 8.0f);
                        objU = i0Var.U();
                        if (objU == w0Var3) {
                            objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(28);
                            i0Var.t0(objU);
                        }
                        androidx.compose.ui.q qVarA3 = androidx.compose.ui.semantics.r.a(qVarN, (Function1) objU);
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                        int iHashCode2 = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA3);
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function9);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, a0VarA, function10);
                        androidx.compose.runtime.j.r(i0Var, kVarM2, function8);
                        androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
                        androidx.compose.runtime.j.r(i0Var, qVarD2, function11);
                        str = c0Var.f77657a;
                        if (str == null) {
                            str = "";
                        }
                        str2 = str;
                        str3 = c0Var.b;
                        if (StringsKt.T(str2)) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        if (str4 == null) {
                            i0Var.j0(1650984186);
                        } else {
                            i0Var.j0(1650984187);
                            androidx.compose.runtime.i0 i0Var2 = i0Var;
                            com.facebook.internal.x.g(str4, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
                            i0Var = i0Var2;
                        }
                        z5 = false;
                        i0Var.s(false);
                        if (str3 != null || StringsKt.T(str3)) {
                            str5 = null;
                        } else {
                            str5 = str3;
                        }
                        if (str5 == null) {
                            i0Var.j0(1651356372);
                        } else {
                            i0Var.j0(1651356373);
                            androidx.compose.runtime.i0 i0Var3 = i0Var;
                            com.facebook.internal.x.g(str5, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_OVERLAY_SUBHEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8104);
                            i0Var = i0Var3;
                            z5 = false;
                        }
                        i0Var.s(z5);
                        i0Var.s(true);
                        i0Var.s(z5);
                    }
                }
                z3 = true;
                boolean z10 = m0Var2.f77759a;
                boolean z11 = m0Var2.b;
                String str11 = m0Var2.f77761d;
                String str12 = m0Var2.f77762e;
                str11.getClass();
                str12.getClass();
                t(str6, new in.swiggy.android.widget.rig.compose.kit.m0(str11, str12, z10, z11, z3), function1, i0Var, (i3 >> 3) & 896);
                if (k0Var2.f77735c) {
                    i0Var.j0(429187205);
                    p(i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(429252429);
                    o(k0Var2, function1, i0Var, (i3 >> 6) & 112);
                    i0Var.s(false);
                }
                i0Var.s(true);
                if (z7) {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z4 = false;
                    i6 = 14;
                    i0Var.j0(1026812314);
                } else {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z4 = false;
                    i6 = 14;
                    i0Var.j0(1026812314);
                }
                i0Var.s(z4);
                c0Var = w0Var5.f77842c;
                if (c0Var == null) {
                    i0Var.j0(1054462732);
                    i0Var.s(z4);
                } else {
                    i0Var.j0(1054462733);
                    androidx.compose.ui.q qVarE2 = n2.e(wVar.a(nVar2, gVar), 1.0f);
                    i0Var.j0(468356887);
                    z2 z2Var4 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var4);
                    i0Var.s(z4);
                    androidx.compose.ui.graphics.a0 a0VarM4 = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.c(f3, wVar10.d1(), i6), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var4);
                    i0Var.s(z4);
                    androidx.compose.ui.q qVarN2 = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(qVarE2, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM4, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.8f, wVar11.d1(), i6))), f3, f3, i6), null, 6), 12.0f, 28.0f, 12.0f, 8.0f);
                    objU = i0Var.U();
                    if (objU == w0Var3) {
                        objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(28);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarA4 = androidx.compose.ui.semantics.r.a(qVarN2, (Function1) objU);
                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarA4);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function9);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA2, function10);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function8);
                    androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function11);
                    str = c0Var.f77657a;
                    if (str == null) {
                        str = "";
                    }
                    str2 = str;
                    str3 = c0Var.b;
                    if (StringsKt.T(str2)) {
                        str4 = str2;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                        i0Var.j0(1650984186);
                    } else {
                        i0Var.j0(1650984187);
                        androidx.compose.runtime.i0 i0Var4 = i0Var;
                        com.facebook.internal.x.g(str4, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var4, 1597872, 0, 8104);
                        i0Var = i0Var4;
                    }
                    z5 = false;
                    i0Var.s(false);
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        i0Var.j0(1651356372);
                    } else {
                        i0Var.j0(1651356373);
                        androidx.compose.runtime.i0 i0Var5 = i0Var;
                        com.facebook.internal.x.g(str5, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_OVERLAY_SUBHEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8104);
                        i0Var = i0Var5;
                        z5 = false;
                    }
                    i0Var.s(z5);
                    i0Var.s(true);
                    i0Var.s(z5);
                }
            }
            objU5 = new f0(1, h1Var3);
            i0Var.t0(objU5);
            w0Var3 = w0Var2;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.ui.layout.f0.h(qVarA2, (Function1) objU5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            i2 i2VarA2 = g2.a(hVar, fVar, i0Var, 54);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function3);
            function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM4, function4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function5);
            function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD4, function7);
            w0Var4 = g0Var.f77701h;
            w0Var5 = g0Var.f77701h;
            if (w0Var4.f77841a) {
                i0Var.j0(428176233);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ad_tag_vertical_listing, i0Var, 0);
                String str13 = w0Var5.b;
                androidx.compose.ui.q qVarG4 = n2.g(nVar4, 22.0f);
                if ((i3 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objU2 = i0Var.U();
                if (z6) {
                    objU2 = new e0(1, function2);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new e0(1, function2);
                    i0Var.t0(objU2);
                }
                function9 = function0;
                function11 = function7;
                function10 = function3;
                nVar2 = nVar4;
                function8 = function4;
                wVar = wVar2;
                androidx.compose.foundation.p.a(cVarA1, str13, androidx.compose.ui.layout.f0.h(qVarG4, (Function1) objU2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 8, 120);
                z2 = false;
            } else {
                function8 = function4;
                function9 = function0;
                function10 = function3;
                nVar2 = nVar4;
                wVar = wVar2;
                function11 = function7;
                z2 = false;
                i0Var.j0(402567102);
            }
            i0Var.s(z2);
            m0Var2 = m0Var;
            if (m0Var2.f77760c) {
                k0Var2 = k0Var;
                if (k0Var2.f77735c) {
                    z3 = false;
                }
                boolean z12 = m0Var2.f77759a;
                boolean z13 = m0Var2.b;
                String str14 = m0Var2.f77761d;
                String str15 = m0Var2.f77762e;
                str14.getClass();
                str15.getClass();
                t(str6, new in.swiggy.android.widget.rig.compose.kit.m0(str14, str15, z12, z13, z3), function1, i0Var, (i3 >> 3) & 896);
                if (k0Var2.f77735c) {
                    i0Var.j0(429187205);
                    p(i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(429252429);
                    o(k0Var2, function1, i0Var, (i3 >> 6) & 112);
                    i0Var.s(false);
                }
                i0Var.s(true);
                if (z7) {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z4 = false;
                    i6 = 14;
                    i0Var.j0(1026812314);
                } else {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z4 = false;
                    i6 = 14;
                    i0Var.j0(1026812314);
                }
                i0Var.s(z4);
                c0Var = w0Var5.f77842c;
                if (c0Var == null) {
                    i0Var.j0(1054462732);
                    i0Var.s(z4);
                } else {
                    i0Var.j0(1054462733);
                    androidx.compose.ui.q qVarE3 = n2.e(wVar.a(nVar2, gVar), 1.0f);
                    i0Var.j0(468356887);
                    z2 z2Var5 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar12 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var5);
                    i0Var.s(z4);
                    androidx.compose.ui.graphics.a0 a0VarM5 = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.c(f3, wVar12.d1(), i6), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar13 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var5);
                    i0Var.s(z4);
                    androidx.compose.ui.q qVarN3 = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(qVarE3, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM5, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.8f, wVar13.d1(), i6))), f3, f3, i6), null, 6), 12.0f, 28.0f, 12.0f, 8.0f);
                    objU = i0Var.U();
                    if (objU == w0Var3) {
                        objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(28);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarA5 = androidx.compose.ui.semantics.r.a(qVarN3, (Function1) objU);
                    androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode5 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarA5);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function9);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA3, function10);
                    androidx.compose.runtime.j.r(i0Var, kVarM5, function8);
                    androidx.activity.a.u(iHashCode5, i0Var, function5, i0Var, function6);
                    androidx.compose.runtime.j.r(i0Var, qVarD5, function11);
                    str = c0Var.f77657a;
                    if (str == null) {
                        str = "";
                    }
                    str2 = str;
                    str3 = c0Var.b;
                    if (StringsKt.T(str2)) {
                        str4 = str2;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                        i0Var.j0(1650984186);
                    } else {
                        i0Var.j0(1650984187);
                        androidx.compose.runtime.i0 i0Var6 = i0Var;
                        com.facebook.internal.x.g(str4, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8104);
                        i0Var = i0Var6;
                    }
                    z5 = false;
                    i0Var.s(false);
                    if (str3 != null) {
                        str5 = null;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        i0Var.j0(1651356372);
                    } else {
                        i0Var.j0(1651356373);
                        androidx.compose.runtime.i0 i0Var7 = i0Var;
                        com.facebook.internal.x.g(str5, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_OVERLAY_SUBHEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8104);
                        i0Var = i0Var7;
                        z5 = false;
                    }
                    i0Var.s(z5);
                    i0Var.s(true);
                    i0Var.s(z5);
                }
            } else {
                k0Var2 = k0Var;
            }
            z3 = true;
            boolean z14 = m0Var2.f77759a;
            boolean z15 = m0Var2.b;
            String str16 = m0Var2.f77761d;
            String str17 = m0Var2.f77762e;
            str16.getClass();
            str17.getClass();
            t(str6, new in.swiggy.android.widget.rig.compose.kit.m0(str16, str17, z14, z15, z3), function1, i0Var, (i3 >> 3) & 896);
            if (k0Var2.f77735c) {
                i0Var.j0(429187205);
                p(i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(429252429);
                o(k0Var2, function1, i0Var, (i3 >> 6) & 112);
                i0Var.s(false);
            }
            i0Var.s(true);
            if (z7) {
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z4 = false;
                i6 = 14;
                i0Var.j0(1026812314);
            } else {
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z4 = false;
                i6 = 14;
                i0Var.j0(1026812314);
            }
            i0Var.s(z4);
            c0Var = w0Var5.f77842c;
            if (c0Var == null) {
                i0Var.j0(1054462732);
                i0Var.s(z4);
            } else {
                i0Var.j0(1054462733);
                androidx.compose.ui.q qVarE4 = n2.e(wVar.a(nVar2, gVar), 1.0f);
                i0Var.j0(468356887);
                z2 z2Var6 = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar14 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var6);
                i0Var.s(z4);
                androidx.compose.ui.graphics.a0 a0VarM6 = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.c(f3, wVar14.d1(), i6), i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar15 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var6);
                i0Var.s(z4);
                androidx.compose.ui.q qVarN4 = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(qVarE4, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM6, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.8f, wVar15.d1(), i6))), f3, f3, i6), null, 6), 12.0f, 28.0f, 12.0f, 8.0f);
                objU = i0Var.U();
                if (objU == w0Var3) {
                    objU = new in.swiggy.android.widget.page.section.navigator.compose.factory.a(28);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarA6 = androidx.compose.ui.semantics.r.a(qVarN4, (Function1) objU);
                androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarA6);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function9);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA4, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function8);
                androidx.activity.a.u(iHashCode6, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function11);
                str = c0Var.f77657a;
                if (str == null) {
                    str = "";
                }
                str2 = str;
                str3 = c0Var.b;
                if (StringsKt.T(str2)) {
                    str4 = str2;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                    i0Var.j0(1650984186);
                } else {
                    i0Var.j0(1650984187);
                    androidx.compose.runtime.i0 i0Var8 = i0Var;
                    com.facebook.internal.x.g(str4, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var8, 1597872, 0, 8104);
                    i0Var = i0Var8;
                }
                z5 = false;
                i0Var.s(false);
                if (str3 != null) {
                    str5 = null;
                } else {
                    str5 = null;
                }
                if (str5 == null) {
                    i0Var.j0(1651356372);
                } else {
                    i0Var.j0(1651356373);
                    androidx.compose.runtime.i0 i0Var9 = i0Var;
                    com.facebook.internal.x.g(str5, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_OVERLAY_SUBHEADING, null, 1, null, 2, false, null, false, null, null, null, i0Var9, 1597872, 0, 8104);
                    i0Var = i0Var9;
                    z5 = false;
                }
                i0Var.s(z5);
                i0Var.s(true);
                i0Var.s(z5);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 22, c1Var, q0Var, function1, function2);
        }
    }

    public static final void i(final in.swiggy.android.widget.rig.compose.kit.u0 u0Var, final in.swiggy.android.widget.rig.compose.kit.d0 d0Var, final int i2, final Function0 function0, final Function2 function2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i3) {
        int i4;
        Function0 function1;
        androidx.compose.ui.q qVar2;
        y1 y1VarW;
        Function2 function3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(630922574);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.g(u0Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.g(d0Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.e(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            function1 = function0;
            i4 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function1 = function0;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            List list = u0Var.f77822a;
            boolean z = u0Var.b;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i5 = i4 & 14;
            int i6 = i4 & 57344;
            boolean z2 = (i5 == 4) | (i6 == 16384);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new RigRestaurantCardRendererKt$RestaurantCardMeasuredBottomBar$1$1(u0Var, function2, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.i(list, boolValueOf, (Function2) objU, i0Var);
            if (u0Var.f77822a.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i7 = 0;
                final Function0 function4 = function1;
                function3 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.g0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i7) {
                            case 0:
                                ((Integer) obj2).getClass();
                                t0.i(u0Var, d0Var, i2, function4, function2, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                t0.i(u0Var, d0Var, i2, function4, function2, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                qVar2 = qVar;
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
                final int i8 = ((View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f)).getResources().getDisplayMetrics().widthPixels;
                final int iS = dVar.S(40.0f);
                final int iS2 = dVar.S(32.0f);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVar2.then(z ? n2.f3607c : n2.e(androidx.compose.ui.n.b, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean zE = ((i4 & 7168) == 2048) | ((i4 & 896) == 256) | (i5 == 4) | ((i4 & 112) == 32) | i0Var.e(i8) | i0Var.e(iS2) | i0Var.e(iS) | (i6 == 16384);
                Object objU2 = i0Var.U();
                if (zE || objU2 == w0Var) {
                    Function2 function5 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.h0
                        /* JADX WARN: Code duplicated, block: B:42:0x0166  */
                        /* JADX WARN: Code duplicated, block: B:44:0x0169  */
                        /* JADX WARN: Code duplicated, block: B:45:0x016f  */
                        /* JADX WARN: Code duplicated, block: B:47:0x0175  */
                        /* JADX WARN: Code duplicated, block: B:49:0x0178  */
                        /* JADX WARN: Code duplicated, block: B:51:0x017d  */
                        /* JADX WARN: Code duplicated, block: B:53:0x019a  */
                        /* JADX WARN: Code duplicated, block: B:54:0x019c A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:55:0x019e  */
                        /* JADX WARN: Code duplicated, block: B:56:0x01a0  */
                        /* JADX WARN: Code duplicated, block: B:57:0x01a2  */
                        /* JADX WARN: Code duplicated, block: B:60:0x01b1  */
                        /* JADX WARN: Code duplicated, block: B:62:0x01b5  */
                        /* JADX WARN: Code duplicated, block: B:63:0x01b7  */
                        /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
                        /* JADX WARN: Code duplicated, block: B:68:0x01c6  */
                        /* JADX WARN: Code duplicated, block: B:70:0x01f4  */
                        /* JADX WARN: Code duplicated, block: B:71:0x01f7  */
                        /* JADX WARN: Code duplicated, block: B:73:0x01fa  */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            long j2;
                            List list2;
                            int i9;
                            int i10;
                            int size;
                            boolean z3;
                            int size2;
                            int i11;
                            int iV0;
                            int iV1;
                            List listW0;
                            int i12;
                            t1 t1Var;
                            int iH;
                            b2 b2Var = (b2) obj;
                            b2Var.getClass();
                            long j3 = ((androidx.compose.ui.unit.b) obj2).f8722a;
                            int i13 = androidx.compose.ui.unit.b.i(j3) - i2;
                            if (i13 < 0) {
                                i13 = 0;
                            }
                            in.swiggy.android.widget.rig.compose.kit.u0 u0Var2 = u0Var;
                            List list3 = u0Var2.f77822a;
                            boolean z4 = u0Var2.b;
                            List list4 = list3;
                            List listW1 = CollectionsKt.w0(list4, 3);
                            List list5 = listW1;
                            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list5, 10));
                            Iterator it = list5.iterator();
                            int i14 = 0;
                            while (true) {
                                t1 t1VarR = null;
                                Iterator it2 = it;
                                if (!it.hasNext()) {
                                    int i15 = listW1.size() >= 3 ? ((androidx.compose.ui.layout.y0) CollectionsKt.o0(b2Var.n("measure-view-more-text", b.f77431a))).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15)).f7711a : 0;
                                    in.swiggy.android.widget.rig.compose.kit.d0 d0Var2 = d0Var;
                                    if (d0Var2 != null) {
                                        String str = d0Var2.f77671a;
                                        Pair pair = str != null ? new Pair(str, TextStyleV2.BODY3_NEUTRAL_BOLD) : null;
                                        String str2 = d0Var2.f77674e;
                                        List listV = kotlin.collections.x.v(new Pair[]{pair, str2 != null ? new Pair(str2, TextStyleV2.CAPTION_NEUTRAL_BOLD) : null});
                                        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listV, 10));
                                        Iterator it3 = listV.iterator();
                                        int i16 = 0;
                                        while (it3.hasNext()) {
                                            Object next = it3.next();
                                            int i17 = i16 + 1;
                                            if (i16 < 0) {
                                                kotlin.collections.a0.p();
                                                throw null;
                                            }
                                            Pair pair2 = (Pair) next;
                                            arrayList2.add(Integer.valueOf(((androidx.compose.ui.layout.y0) CollectionsKt.o0(b2Var.n(androidx.camera.camera2.internal.l.i(i16, "measure-delivery-text-"), new androidx.compose.runtime.internal.f(new in.swiggy.android.widget.restaurant.collection.header.compose.a(5, (String) pair2.f87263a, (TextStyleV2) pair2.b), true, -1503062379)))).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15)).f7711a));
                                            it3 = it3;
                                            list3 = list3;
                                            i16 = i17;
                                            j3 = j3;
                                        }
                                        j2 = j3;
                                        list2 = list3;
                                        Integer num = (Integer) CollectionsKt.e0(arrayList2);
                                        int iIntValue = num != null ? num.intValue() : 0;
                                        int i18 = i8;
                                        i9 = iS2;
                                        i10 = (i18 - i9) - iIntValue;
                                        if (i10 < 0) {
                                            i10 = 0;
                                        }
                                        if (z4 != 0) {
                                            size2 = list2.size();
                                            z3 = true;
                                        } else {
                                            size = listW1.size();
                                            if (size != 0) {
                                                z3 = true;
                                                if (size != 1) {
                                                    i11 = iS;
                                                    if (size != 2) {
                                                        int i19 = i11 * 2;
                                                        iV0 = CollectionsKt.v0(CollectionsKt.w0(arrayList, 3)) + i9 + i19;
                                                        iV1 = CollectionsKt.v0(CollectionsKt.w0(arrayList, 2)) + i15 + i9 + i19;
                                                        if (iV0 < i10) {
                                                            size2 = 3;
                                                        } else if (iV1 < i10) {
                                                            size2 = 2;
                                                        } else {
                                                            size2 = 1;
                                                        }
                                                    } else if (CollectionsKt.v0(CollectionsKt.w0(arrayList, 2)) + i9 + i11 < i10) {
                                                        size2 = 2;
                                                    } else {
                                                        size2 = 1;
                                                    }
                                                } else {
                                                    size2 = 1;
                                                }
                                            } else {
                                                z3 = true;
                                                size2 = 0;
                                            }
                                        }
                                        if (z4 != 0) {
                                            listW0 = list2;
                                        } else {
                                            listW0 = CollectionsKt.w0(list4, size2);
                                        }
                                        if (listW0.isEmpty()) {
                                            i12 = 0;
                                        } else {
                                            i12 = 0;
                                            t1VarR = ((androidx.compose.ui.layout.y0) CollectionsKt.o0(b2Var.n(RestaurantCardBottomSlot.VISIBLE_OFFERS, new androidx.compose.runtime.internal.f(new in.swiggy.android.widget.dish.compose.v(listW0, u0Var2, function0, function2, 9), z3, -1820490884)))).R(androidx.compose.ui.unit.c.b(0, i13, 0, 0, 13));
                                        }
                                        t1Var = t1VarR;
                                        if (t1Var != null) {
                                            iH = t1Var.b;
                                        } else {
                                            iH = i12;
                                        }
                                        if (z4) {
                                            iH = androidx.compose.ui.unit.b.h(j2);
                                        }
                                        return b2Var.c0(androidx.compose.ui.unit.b.i(j2), iH, kotlin.collections.p0.c(), new s2(iH, 6, t1Var));
                                    }
                                    j2 = j3;
                                    list2 = list3;
                                    int i110 = i8;
                                    i9 = iS2;
                                    i10 = (i110 - i9) - iIntValue;
                                    if (i10 < 0) {
                                        i10 = 0;
                                    }
                                    if (z4 != 0) {
                                        size2 = list2.size();
                                        z3 = true;
                                    } else {
                                        size = listW1.size();
                                        if (size != 0) {
                                            z3 = true;
                                            if (size != 1) {
                                                i11 = iS;
                                                if (size != 2) {
                                                    int i111 = i11 * 2;
                                                    iV0 = CollectionsKt.v0(CollectionsKt.w0(arrayList, 3)) + i9 + i111;
                                                    iV1 = CollectionsKt.v0(CollectionsKt.w0(arrayList, 2)) + i15 + i9 + i111;
                                                    if (iV0 < i10) {
                                                        size2 = 3;
                                                    } else if (iV1 < i10) {
                                                        size2 = 2;
                                                    } else {
                                                        size2 = 1;
                                                    }
                                                } else if (CollectionsKt.v0(CollectionsKt.w0(arrayList, 2)) + i9 + i11 < i10) {
                                                    size2 = 2;
                                                } else {
                                                    size2 = 1;
                                                }
                                            } else {
                                                size2 = 1;
                                            }
                                        } else {
                                            z3 = true;
                                            size2 = 0;
                                        }
                                    }
                                    if (z4 != 0) {
                                        listW0 = list2;
                                    } else {
                                        listW0 = CollectionsKt.w0(list4, size2);
                                    }
                                    if (listW0.isEmpty()) {
                                        i12 = 0;
                                    } else {
                                        i12 = 0;
                                        t1VarR = ((androidx.compose.ui.layout.y0) CollectionsKt.o0(b2Var.n(RestaurantCardBottomSlot.VISIBLE_OFFERS, new androidx.compose.runtime.internal.f(new in.swiggy.android.widget.dish.compose.v(listW0, u0Var2, function0, function2, 9), z3, -1820490884)))).R(androidx.compose.ui.unit.c.b(0, i13, 0, 0, 13));
                                    }
                                    t1Var = t1VarR;
                                    if (t1Var != null) {
                                        iH = t1Var.b;
                                    } else {
                                        iH = i12;
                                    }
                                    if (z4) {
                                        iH = androidx.compose.ui.unit.b.h(j2);
                                    }
                                    return b2Var.c0(androidx.compose.ui.unit.b.i(j2), iH, kotlin.collections.p0.c(), new s2(iH, 6, t1Var));
                                }
                                Object next2 = it2.next();
                                int i20 = i14 + 1;
                                if (i14 < 0) {
                                    kotlin.collections.a0.p();
                                    throw null;
                                }
                                arrayList.add(Integer.valueOf(((androidx.compose.ui.layout.y0) CollectionsKt.o0(b2Var.n(androidx.camera.camera2.internal.l.i(i14, "measure-offer-text-"), new androidx.compose.runtime.internal.f(new n0((in.swiggy.android.widget.rig.compose.kit.s0) next2), true, -1259683916)))).R(androidx.compose.ui.unit.c.b(0, 0, 0, 0, 15)).f7711a));
                                it = it2;
                                i14 = i20;
                            }
                        }
                    };
                    i0Var.t0(function5);
                    objU2 = function5;
                }
                androidx.compose.ui.layout.f0.b(qVarO, (Function2) objU2, i0Var, 0, 0);
            }
            y1VarW.f6839d = function3;
        }
        qVar2 = qVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i9 = 1;
            final androidx.compose.ui.q qVar3 = qVar2;
            function3 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i9) {
                        case 0:
                            ((Integer) obj2).getClass();
                            t0.i(u0Var, d0Var, i2, function0, function2, qVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            t0.i(u0Var, d0Var, i2, function0, function2, qVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }

    public static final void j(in.swiggy.android.widget.rig.compose.kit.c1 c1Var, int i2, Function1 function1, androidx.compose.runtime.m mVar, int i3) {
        in.swiggy.android.widget.rig.compose.kit.c1 c1Var2;
        int i4;
        Function1 function2;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        androidx.compose.runtime.h1 h1Var;
        androidx.compose.runtime.h1 h1Var2;
        in.swiggy.android.widget.rig.compose.kit.c1 c1Var3;
        androidx.compose.runtime.i0 i0Var2;
        int i5;
        float f2;
        int i6;
        androidx.compose.runtime.h1 h1Var3;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.ui.n nVar;
        int i7;
        View view;
        androidx.compose.ui.g gVar;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(-1833822069);
        int i8 = i3 | (i0Var4.g(c1Var) ? 4 : 2) | (i0Var4.e(i2) ? 32 : 16) | (i0Var4.i(function1) ? 256 : 128);
        if (i0Var4.Z(i8 & 1, (i8 & 147) != 146)) {
            View view2 = (View) i0Var4.k(AndroidCompositionLocals_androidKt.f7936f);
            in.swiggy.android.widget.rig.compose.kit.a0 a0Var = c1Var.f77661e;
            in.swiggy.android.widget.rig.compose.kit.u0 u0Var = c1Var.f77663g;
            in.swiggy.android.widget.rig.compose.kit.g0 g0Var = c1Var.f77660d;
            String str = c1Var.f77659c;
            List list = a0Var.f77632a;
            int i9 = a0Var.b;
            y2 y2Var = (y2) i0Var4.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            boolean zG = i0Var4.g(str);
            Object objU = i0Var4.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var4.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) objU;
            boolean zG2 = i0Var4.g(str);
            Object objU2 = i0Var4.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Integer.valueOf(list.isEmpty() ? 0 : kotlin.ranges.r.d(i9, 0, list.size() - 1)));
                i0Var4.t0(objU2);
            } else {
                u0Var = u0Var;
            }
            androidx.compose.runtime.h1 h1Var5 = (androidx.compose.runtime.h1) objU2;
            boolean zG3 = i0Var4.g(str);
            Object objU3 = i0Var4.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(null);
                i0Var4.t0(objU3);
            }
            androidx.compose.runtime.h1 h1Var6 = (androidx.compose.runtime.h1) objU3;
            boolean zG4 = i0Var4.g(str);
            Object objU4 = i0Var4.U();
            if (zG4 || objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.p(null);
                i0Var4.t0(objU4);
            }
            androidx.compose.runtime.h1 h1Var7 = (androidx.compose.runtime.h1) objU4;
            Long lValueOf = Long.valueOf(c1Var.f77667k);
            Integer numValueOf = Integer.valueOf(i9);
            Integer numValueOf2 = Integer.valueOf(list.size());
            boolean zG5 = i0Var4.g(h1Var5) | i0Var4.g(a0Var) | i0Var4.i(list);
            int i10 = i8;
            Object objU5 = i0Var4.U();
            if (zG5 || objU5 == w0Var) {
                objU5 = new RigRestaurantCardRendererKt$RestaurantCardMedia$1$1(a0Var, list, h1Var5, null);
                i0Var4.t0(objU5);
            }
            androidx.compose.runtime.j.h(lValueOf, numValueOf, numValueOf2, (Function2) objU5, i0Var4);
            in.swiggy.android.widget.rig.compose.kit.w0 w0Var2 = g0Var.f77701h;
            in.swiggy.android.widget.rig.compose.kit.f0 f0Var = g0Var.f77700g;
            boolean z2 = g0Var.f77702i;
            Boolean boolValueOf = Boolean.valueOf(w0Var2.f77841a);
            int i11 = i10 & 14;
            boolean zG6 = (i11 == 4) | i0Var4.g(h1Var7);
            Object objU6 = i0Var4.U();
            if (zG6 || objU6 == w0Var) {
                objU6 = new RigRestaurantCardRendererKt$RestaurantCardMedia$2$1(c1Var, h1Var7, null);
                i0Var4.t0(objU6);
            }
            androidx.compose.runtime.j.i(str, boolValueOf, (Function2) objU6, i0Var4);
            Object[] objArr = {str, (e) h1Var6.getValue(), (Boolean) h1Var7.getValue(), y2Var.getValue()};
            boolean zG7 = i0Var4.g(y2Var) | i0Var4.g(h1Var6) | i0Var4.g(h1Var7) | i0Var4.g(h1Var4) | (i11 == 4);
            Object objU7 = i0Var4.U();
            if (zG7 || objU7 == w0Var) {
                z = false;
                h1Var = h1Var6;
                h1Var2 = h1Var7;
                RigRestaurantCardRendererKt$RestaurantCardMedia$3$1 rigRestaurantCardRendererKt$RestaurantCardMedia$3$1 = new RigRestaurantCardRendererKt$RestaurantCardMedia$3$1(y2Var, c1Var, h1Var, h1Var2, h1Var4, null);
                c1Var3 = c1Var;
                i0Var4.t0(rigRestaurantCardRendererKt$RestaurantCardMedia$3$1);
                objU7 = rigRestaurantCardRendererKt$RestaurantCardMedia$3$1;
            } else {
                c1Var3 = c1Var;
                h1Var = h1Var6;
                h1Var2 = h1Var7;
                z = false;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU7, i0Var4);
            a aVarP = y0.p(i0Var4, in.swiggy.dls.componentkit.f.dls_ck_overlay_v2);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.layout.c.a(1.0f / a0Var.f77633c, n2.e(nVar2, 1.0f), z));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z);
            androidx.compose.runtime.h1 h1Var8 = h1Var;
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
            int size = list.size();
            if (size == 0) {
                i0Var2 = i0Var4;
                i5 = 0;
                i0Var2.j0(215336951);
                f2 = 1.0f;
                i6 = 256;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing, i0Var2, 0), null, n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                i0Var2.s(false);
            } else if (size != 1) {
                i0Var4.j0(215938134);
                boolean z3 = z2 || f0Var != null;
                boolean zG8 = i0Var4.g(h1Var5) | ((i10 & 896) == 256) | (i11 == 4);
                Object objU8 = i0Var4.U();
                if (zG8 || objU8 == w0Var) {
                    objU8 = new in.swiggy.android.widget.page.section.navigator.compose.c(14, function1, c1Var3, h1Var5);
                    i0Var4.t0(objU8);
                }
                i5 = 0;
                m(a0Var, z3, (Function2) objU8, i0Var4, 0);
                i0Var4.s(false);
                h1Var3 = h1Var5;
                i10 = i10;
                i6 = 256;
                i0Var2 = i0Var4;
                f2 = 1.0f;
            } else {
                i0Var4.j0(215665086);
                i10 = i10;
                h1Var3 = h1Var5;
                i0Var2 = i0Var4;
                g((in.swiggy.android.widget.rig.compose.kit.q0) CollectionsKt.o0(list), z2 || f0Var != null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, i0Var2, 384, 8);
                i5 = 0;
                i0Var2.s(false);
                i6 = 256;
                f2 = 1.0f;
            }
            in.swiggy.android.widget.rig.compose.kit.q0 q0Var = (in.swiggy.android.widget.rig.compose.kit.q0) CollectionsKt.W(((Number) h1Var3.getValue()).intValue(), list);
            boolean zG9 = i0Var2.g(h1Var2);
            Object objU9 = i0Var2.U();
            if (zG9 || objU9 == w0Var) {
                objU9 = new f0(i5, h1Var2);
                i0Var2.t0(objU9);
            }
            int i12 = i10 << 3;
            int i13 = i5;
            int i14 = i6;
            float f3 = f2;
            h(c1Var, q0Var, function1, (Function1) objU9, i0Var2, (i12 & 112) | 6 | (i12 & 7168));
            in.swiggy.android.widget.rig.compose.kit.u0 u0Var2 = u0Var;
            boolean zIsEmpty = u0Var2.f77822a.isEmpty();
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (zIsEmpty || aVarP == null) {
                i0Var3 = i0Var2;
                nVar = nVar2;
                i7 = i14;
                view = view2;
                gVar = gVar2;
                i0Var3.j0(200195249);
            } else {
                i0Var2.j0(216853843);
                gVar = gVar2;
                i7 = i14;
                androidx.compose.runtime.i0 i0Var5 = i0Var2;
                nVar = nVar2;
                view = view2;
                androidx.compose.foundation.p.a(aVarP, null, wVar.a(nVar2, gVar).then(u0Var2.b ? n2.f3607c : n2.g(n2.e(nVar2, f3), 40.0f)), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var3 = i0Var5;
            }
            i0Var3.s(i13);
            c1Var2 = c1Var;
            in.swiggy.android.widget.rig.compose.kit.u0 u0Var3 = c1Var2.f77663g;
            in.swiggy.android.widget.rig.compose.kit.d0 d0Var = g0Var.b;
            int i15 = (i0Var3.i(view) ? 1 : 0) | ((i10 & 896) == i7 ? 1 : i13);
            Object objU10 = i0Var3.U();
            if (i15 != 0 || objU10 == w0Var) {
                objU10 = new in.swiggy.android.widget.compact.item.compose.e(11, view, function1);
                i0Var3.t0(objU10);
            }
            Function0 function3 = (Function0) objU10;
            boolean zG10 = i0Var3.g(h1Var8);
            Object objU11 = i0Var3.U();
            if (zG10 || objU11 == w0Var) {
                objU11 = new i(h1Var8);
                i0Var3.t0(objU11);
            }
            i4 = i2;
            function2 = function1;
            androidx.compose.runtime.i0 i0Var6 = i0Var3;
            i(u0Var3, d0Var, i4, function3, (Function2) objU11, wVar.a(nVar, gVar), i0Var6, i12 & 896);
            i0Var = i0Var6;
            i0Var.s(true);
        } else {
            c1Var2 = c1Var;
            i4 = i2;
            function2 = function1;
            i0Var = i0Var4;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(c1Var2, i4, function2, i3);
        }
    }

    public static final void k(in.swiggy.android.widget.rig.compose.kit.s0 s0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(774519262);
        int i5 = 2;
        int i6 = (i0Var.g(s0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i6 & 1, (i6 & 3) != 2)) {
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(14.0f);
            RigRestaurantCardOfferLocalIcon rigRestaurantCardOfferLocalIcon = s0Var.f77803e;
            in.swiggy.android.widget.rig.compose.kit.e eVar = s0Var.f77802d;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (rigRestaurantCardOfferLocalIcon != null) {
                i0Var.j0(1139327466);
                int i7 = s0.b[rigRestaurantCardOfferLocalIcon.ordinal()];
                if (i7 == 1) {
                    i4 = in.swiggy.dls.componentkit.f.dls_ck_offers_icon;
                } else if (i7 == 2) {
                    i4 = in.swiggy.dls.componentkit.f.dls_ck_flash_deal;
                } else if (i7 == 3) {
                    i4 = in.swiggy.android.widget.restaurant.commons.d.ic_one_logo_complete;
                } else if (i7 == 4) {
                    i4 = in.swiggy.dls.componentkit.f.dls_ck_one_blck_star_flat_12dp;
                } else {
                    if (i7 != 5) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i4 = c.rig_restaurant_card_pocket_hero;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var, 0), null, n2.g(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else if (eVar != null) {
                i0Var.j0(1140315529);
                in.swiggy.android.dls.compose.utils.f.a(eVar.f77680a, eVar.b, iS, -1, n2.g(nVar, 14.0f), i0Var, 27648);
                i0Var.s(false);
            } else {
                i0Var.j0(1140630861);
                int i8 = s0.f77907c[s0Var.f77801c.ordinal()];
                if (i8 == 1) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_percentage_star_icon;
                } else if (i8 == 2) {
                    i3 = in.swiggy.android.widget.restaurant.commons.d.ic_one_round_logo;
                } else if (i8 == 3) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_offers_icon;
                } else {
                    if (i8 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i3 = in.swiggy.dls.componentkit.f.pocket_hero_black;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.g(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(s0Var, i2, i5);
        }
    }

    public static final void l(in.swiggy.android.widget.rig.compose.kit.s0 s0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-662557252);
        int i4 = (i0Var.g(s0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new p0(1);
                i0Var.t0(objU);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            k(s0Var, i0Var, i4 & 14);
            i3 = 1;
            com.facebook.internal.x.g(s0Var.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_OVERLAY_HEADING, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 200.0f, 1, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14)), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(s0Var, i2, i3);
        }
    }

    public static final void m(final in.swiggy.android.widget.rig.compose.kit.a0 a0Var, final boolean z, Function2 function2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        Object rigRestaurantCardRendererKt$RestaurantCardPager$1$1;
        int i3;
        final androidx.compose.foundation.pager.c cVar;
        int i4;
        final int i5;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1634595272);
        int i6 = i2 | (i0Var2.g(a0Var) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function2) ? 256 : 128);
        if (i0Var2.Z(i6 & 1, (i6 & 147) != 146)) {
            List list = a0Var.f77632a;
            int i7 = a0Var.b;
            int size = list.size();
            int iD = kotlin.ranges.r.d(i7, 0, size - 1);
            boolean zE = i0Var2.e(size);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var) {
                int i8 = 1073741823 % size;
                objU = Integer.valueOf((1073741823 - (i8 + (((((-i8) | i8) & (i8 ^ size)) >> 31) & size))) + iD);
                i0Var2.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.restaurant.commons.i(1);
                i0Var2.t0(objU2);
            }
            androidx.compose.foundation.pager.c cVarB = androidx.compose.foundation.pager.k0.b(iIntValue, (Function0) objU2, i0Var2, 384, 2);
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU3;
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU4);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU4;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.p(Integer.valueOf(iD));
                i0Var2.t0(objU5);
            }
            androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) objU5;
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function2, i0Var2);
            y2 y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            Integer numValueOf = Integer.valueOf(size);
            Integer numValueOf2 = Integer.valueOf(i7);
            int i9 = i6 & 14;
            boolean zE2 = (i9 == 4) | i0Var2.e(size) | i0Var2.g(cVarB);
            Object objU6 = i0Var2.U();
            if (zE2 || objU6 == w0Var) {
                i3 = i9;
                cVar = cVarB;
                i4 = size;
                rigRestaurantCardRendererKt$RestaurantCardPager$1$1 = new RigRestaurantCardRendererKt$RestaurantCardPager$1$1(a0Var, i4, cVar, h1Var2, null);
                i0Var2.t0(rigRestaurantCardRendererKt$RestaurantCardPager$1$1);
            } else {
                i3 = i9;
                rigRestaurantCardRendererKt$RestaurantCardPager$1$1 = objU6;
                cVar = cVarB;
                i4 = size;
            }
            androidx.compose.runtime.j.h(cVar, numValueOf, numValueOf2, (Function2) rigRestaurantCardRendererKt$RestaurantCardPager$1$1, i0Var2);
            Integer numValueOf3 = Integer.valueOf(i4);
            boolean zG = i0Var2.g(cVar) | i0Var2.e(i4) | i0Var2.g(y2Var) | i0Var2.g(h1VarW);
            Object objU7 = i0Var2.U();
            if (zG || objU7 == w0Var) {
                i5 = i4;
                RigRestaurantCardRendererKt$RestaurantCardPager$2$1 rigRestaurantCardRendererKt$RestaurantCardPager$2$1 = new RigRestaurantCardRendererKt$RestaurantCardPager$2$1(cVar, i5, y2Var, h1Var3, h1Var2, h1Var, h1VarW, null);
                i0Var2.t0(rigRestaurantCardRendererKt$RestaurantCardPager$2$1);
                objU7 = rigRestaurantCardRendererKt$RestaurantCardPager$2$1;
            } else {
                i5 = i4;
            }
            androidx.compose.runtime.j.h(cVar, numValueOf3, y2Var, (Function2) objU7, i0Var2);
            Object[] objArr = {cVar, Integer.valueOf(i5), Boolean.valueOf(a0Var.f77635e && a0Var.f77632a.size() > 1), y2Var.getValue()};
            boolean zG2 = i0Var2.g(y2Var) | (i3 == 4) | i0Var2.g(cVar) | i0Var2.e(i5);
            Object objU8 = i0Var2.U();
            if (zG2 || objU8 == w0Var) {
                RigRestaurantCardRendererKt$RestaurantCardPager$3$1 rigRestaurantCardRendererKt$RestaurantCardPager$3$1 = new RigRestaurantCardRendererKt$RestaurantCardPager$3$1(a0Var, y2Var, cVar, i5, h1Var, null);
                i0Var2.t0(rigRestaurantCardRendererKt$RestaurantCardPager$3$1);
                objU8 = rigRestaurantCardRendererKt$RestaurantCardPager$3$1;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU8, i0Var2);
            i0Var = i0Var2;
            androidx.compose.foundation.pager.g.a(cVar, n2.f3607c, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(137530327, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.rig.compose.k0
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue2 = ((Integer) obj2).intValue();
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    ((Integer) obj4).getClass();
                    ((androidx.compose.foundation.pager.a0) obj).getClass();
                    in.swiggy.android.widget.rig.compose.kit.a0 a0Var2 = a0Var;
                    List list2 = a0Var2.f77632a;
                    int i10 = i5;
                    int i11 = iIntValue2 % i10;
                    in.swiggy.android.widget.rig.compose.kit.q0 q0Var = (in.swiggy.android.widget.rig.compose.kit.q0) list2.get(i11 + (i10 & (((i11 ^ i10) & ((-i11) | i11)) >> 31)));
                    androidx.compose.foundation.pager.f0 f0Var = cVar;
                    t0.g(q0Var, z, kotlin.ranges.r.c(f0Var.k() + (f0Var.f4370d.d() - iIntValue2), -1.0f, 1.0f), a0Var2.f77634d, mVar2, 0, 0);
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 48, 16380);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.l(a0Var, z, function2, i2, 13);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    public static final void n(List list, int i2, boolean z, String str, Function0 function0, Function2 function2, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var;
        ?? r1;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1881055082);
        int i4 = i3 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.e(i2) ? 32 : 16) | (i0Var2.h(z) ? 256 : 128) | (i0Var2.g(str) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function0) ? 16384 : 8192) | (i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((in.swiggy.android.widget.rig.compose.kit.s0) it.next()).f77800a);
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i4 & 896) == 256) | ((458752 & i4) == 131072) | i0Var2.i(arrayList);
            Object objU = i0Var2.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new RigRestaurantCardRendererKt$RestaurantCardVisibleOffers$1$1(function2, arrayList, z, null);
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.j.i(arrayList, boolValueOf, (Function2) objU, i0Var2);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var2.j0(-2073179357);
                androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(6.0f, true, new androidx.appcompat.app.c0(false));
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 6);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(hVar, androidx.compose.ui.b.f6890m, i0Var2, 6);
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
                androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.componentkit.l.dls_ck_top_offers), TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
                androidx.compose.runtime.i0 i0Var3 = i0Var2;
                androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 12.0f), 3.0f);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                n1.a(i0Var3, androidx.compose.foundation.p.d(qVarG, wVar.Q1(), androidx.compose.ui.graphics.i0.b));
                i0Var3.j0(-1913532529);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    l((in.swiggy.android.widget.rig.compose.kit.s0) it2.next(), i0Var3, 0);
                }
                androidx.appcompat.widget.a1.x(i0Var3, false, true, false);
                i0Var = i0Var3;
            } else {
                androidx.compose.runtime.i0 i0Var4 = i0Var2;
                i0Var4.j0(-2072450423);
                int size = i2 - list.size();
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.layout.k.o(nVar, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 2));
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var4, 48);
                int iHashCode2 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function3);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var4, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
                i0Var4.j0(-336164065);
                int i5 = 0;
                for (Object obj : list2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.widget.rig.compose.kit.s0 s0Var = (in.swiggy.android.widget.rig.compose.kit.s0) obj;
                    if (i5 > 0) {
                        com.swiggy.assure.v1.x0.t(i0Var4, -1343959056, nVar, 8.0f, i0Var4);
                        r1 = 0;
                    } else {
                        r1 = 0;
                        i0Var4.j0(-1394403341);
                    }
                    i0Var4.s(r1);
                    l(s0Var, i0Var4, r1);
                    i5 = i6;
                }
                i0Var4.s(false);
                if (size > 0) {
                    com.swiggy.assure.v1.x0.t(i0Var4, -1830740764, nVar, 4.0f, i0Var4);
                    e(size, (i4 >> 6) & 1008, i0Var4, str, function0);
                } else {
                    i0Var4.j0(-1881536124);
                }
                i0Var4.s(false);
                i0Var4.s(true);
                i0Var4.s(false);
                i0Var = i0Var4;
            }
        } else {
            androidx.compose.runtime.i0 i0Var5 = i0Var2;
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.y(list, i2, z, str, function0, function2, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v9 */
    public static final void o(final in.swiggy.android.widget.rig.compose.kit.k0 k0Var, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final int i4;
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        ?? r15;
        boolean z;
        int i5;
        View view;
        in.swiggy.android.widget.rig.compose.kit.b1 b1Var;
        androidx.compose.runtime.i0 i0Var2;
        long j2;
        androidx.compose.ui.g gVar;
        View view2;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6880c;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-257044352);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(k0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.i(function1) ? 32 : 16;
        }
        final int i6 = 0;
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z2 = k0Var.f77734a;
            boolean z3 = k0Var.f77736d;
            boolean z4 = k0Var.b;
            in.swiggy.android.widget.rig.compose.kit.b1 b1Var2 = k0Var.f77740h;
            if (z2) {
                View view3 = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
                long jS = ((long) ((androidx.compose.ui.unit.d) i0Var3.k(androidx.compose.ui.platform.i1.f8066h)).S(38.0f)) & 4294967295L;
                int i7 = i3 & 14;
                int i8 = i3 & 112;
                boolean zI = (i7 == 4) | i0Var3.i(view3) | (i8 == 32);
                Object objU = i0Var3.U();
                Object obj = androidx.compose.runtime.l.f6605a;
                if (zI || objU == obj) {
                    objU = new RigRestaurantCardRendererKt$RestaurantExplicitSignal$2$1(k0Var, view3, function1, null);
                    i0Var3.t0(objU);
                }
                androidx.compose.runtime.j.g(i0Var3, b1Var2, (Function2) objU);
                androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6882e;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(n2.o(nVar, 36.0f), z4 ? 0.45f : 1.0f);
                boolean z5 = !z4;
                String str = k0Var.f77739g;
                androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
                boolean zI2 = i0Var3.i(view3) | (i8 == 32);
                Object objU2 = i0Var3.U();
                if (zI2 || objU2 == obj) {
                    objU2 = new in.swiggy.android.widget.compact.item.compose.e(13, view3, function1);
                    i0Var3.t0(objU2);
                }
                androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarJ, z5, str, kVar, null, (Function0) objU2, 8);
                boolean z6 = i7 == 4;
                Object objU3 = i0Var3.U();
                if (z6 || objU3 == obj) {
                    objU3 = new h(k0Var, 9);
                    i0Var3.t0(objU3);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarK, false, (Function1) objU3);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar3, false);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                if (b1Var2 == null || z3) {
                    r15 = 0;
                    i0Var3.j0(-252913348);
                } else {
                    i0Var3.j0(-219249115);
                    r(i0Var3, 6);
                    r15 = 0;
                }
                i0Var3.s(r15);
                if (z3) {
                    z = r15;
                    i5 = i8;
                    view = view3;
                    b1Var = b1Var2;
                    i0Var3.j0(-252913348);
                    i0Var2 = i0Var3;
                } else {
                    i0Var3.j0(-218978733);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_kebab_16dp, i0Var3, r15);
                    String str2 = k0Var.f77738f;
                    i0Var3.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var3.s(r15);
                    i5 = i8;
                    view = view3;
                    b1Var = b1Var2;
                    z = 0;
                    androidx.compose.foundation.p.a(cVarA0, str2, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.Q1(), 5), i0Var3, 392, 56);
                    i0Var2 = i0Var3;
                }
                i0Var2.s(z);
                if (k0Var.f77737e) {
                    i0Var2.j0(-218585746);
                    boolean z7 = i5 == 32 ? true : z;
                    Object objU4 = i0Var2.U();
                    if (z7 || objU4 == obj) {
                        objU4 = new j(3, function1);
                        i0Var2.t0(objU4);
                    }
                    view2 = view;
                    j2 = jS;
                    gVar = gVar2;
                    androidx.compose.ui.window.f.b(gVar, j2, (Function0) objU4, new androidx.compose.ui.window.v(16, true, true, true), androidx.compose.runtime.internal.g.d(891062870, new in.swiggy.android.widget.page.section.navigator.compose.c(15, k0Var, view2, function1), i0Var2), i0Var2, 27654, 0);
                } else {
                    j2 = jS;
                    gVar = gVar2;
                    view2 = view;
                    i0Var2.j0(-252913348);
                }
                i0Var2.s(z);
                in.swiggy.android.widget.rig.compose.kit.b1 b1Var3 = b1Var;
                if (b1Var3 == null) {
                    i0Var2.j0(-217572357);
                } else {
                    i0Var2.j0(-217572356);
                    androidx.compose.ui.window.f.b(gVar, j2, null, new androidx.compose.ui.window.v(16, z, z, z), androidx.compose.runtime.internal.g.d(270779917, new in.swiggy.android.widget.page.section.navigator.compose.c(16, b1Var3, view2, function1), i0Var2), i0Var2, 27654, 4);
                }
                i0Var2.s(z);
                i4 = 1;
                i0Var2.s(true);
                i0Var = i0Var2;
            } else {
                y1VarW = i0Var3.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.m0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i9 = i6;
                            int i10 = i2;
                            Function1 function3 = function1;
                            in.swiggy.android.widget.rig.compose.kit.k0 k0Var2 = k0Var;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (i9) {
                                case 0:
                                    t0.o(k0Var2, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                                    break;
                                default:
                                    t0.o(k0Var2, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function2;
        }
        i4 = 1;
        i0Var3.c0();
        i0Var = i0Var3;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i9 = i4;
                    int i10 = i2;
                    Function1 function3 = function1;
                    in.swiggy.android.widget.rig.compose.kit.k0 k0Var2 = k0Var;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i9) {
                        case 0:
                            t0.o(k0Var2, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                        default:
                            t0.o(k0Var2, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void p(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-431818327);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, d.rig_restaurant_card_actions_loading_a11y);
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_vampire_black_92);
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.ui.n.b, 24.0f);
            boolean zG = i0Var.g(strA);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new l0(strA, 0);
                i0Var.t0(objU);
            }
            t2.a(androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) objU), jN, 2.0f, 0L, 0, i0Var, 384, 24);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v3, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v2, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17 */
    public static final void q(in.swiggy.android.widget.rig.compose.kit.k0 k0Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        ?? r11;
        int i3;
        boolean z;
        Function1 function2 = function1;
        k0Var.getClass();
        List list = k0Var.f77741i;
        function2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(664779584);
        int i4 = (i0Var.g(k0Var) ? 4 : 2) | i2 | (i0Var.i(function2) ? 32 : 16);
        ?? r8 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(12.0f, androidx.compose.ui.draw.n.e(n2.t(nVar, 180.0f, 280.0f), 4.0f, androidx.compose.foundation.shape.g.b(12.0f), false, 0L, 0L, 28), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarI, jQ1, u0Var);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-287146828);
            int i5 = 0;
            ?? r12 = i0Var;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.widget.rig.compose.kit.i0 i0Var2 = (in.swiggy.android.widget.rig.compose.kit.i0) obj;
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                boolean z2 = i0Var2.f77717d;
                String str = i0Var2.f77716c;
                androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(r8);
                boolean zG = ((i4 & 112) == 32) | r12.g(i0Var2);
                Object objU = r12.U();
                Object obj2 = androidx.compose.runtime.l.f6605a;
                if (zG || objU == obj2) {
                    objU = new in.swiggy.android.widget.menu.filter.badge.compose.b(9, function2, i0Var2);
                    r12.t0(objU);
                }
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(qVarE, z2, str, kVar, null, (Function0) objU, 8), 16.0f, 12.0f);
                boolean zG2 = r12.g(i0Var2);
                Object objU2 = r12.U();
                if (zG2 || objU2 == obj2) {
                    objU2 = new h(i0Var2, 12);
                    r12.t0(objU2);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarL, false, (Function1) objU2);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, r12, 48);
                int iHashCode2 = Long.hashCode(r12.T);
                androidx.compose.runtime.internal.k kVarM2 = r12.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(r12, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                r12.n0();
                if (r12.S) {
                    r12.l(function3);
                } else {
                    r12.w0();
                }
                androidx.compose.runtime.j.r(r12, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(r12, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(r12, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(r12, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(r12, qVarD3, androidx.compose.ui.node.f.f7794d);
                int i7 = s0.f77906a[i0Var2.f77715a.ordinal()];
                if (i7 == 1) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_heart_unfilled_16dp;
                } else if (i7 == 2) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp;
                } else if (i7 == 3) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_hide_16dp;
                } else if (i7 == 4) {
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_unhide_16dp;
                } else {
                    if (i7 != 5) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_smlt_16dp;
                }
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i3, r12, 0);
                TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                int i8 = i5;
                androidx.compose.ui.n nVar2 = nVar;
                List list2 = list;
                androidx.compose.ui.graphics.u0 u0Var2 = u0Var;
                androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, r12), 5), r12, 440, 56);
                n1.a(r12, n2.s(nVar2, 12.0f));
                ?? r17 = r12;
                com.facebook.internal.x.g(i0Var2.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, i0Var2.f77717d ? textColor : TextColor.TEXT_COLOR_DISABLED, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, r17, 48, 0, 8176);
                ?? r13 = r17;
                r13.s(true);
                if (i8 != kotlin.collections.a0.i(list2)) {
                    r13.j0(-1430943719);
                    androidx.compose.ui.q qVarG = n2.g(n2.e(nVar2, 1.0f), 1.0f);
                    r13.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) r13.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z = false;
                    r13.s(false);
                    n1.a(r13, androidx.compose.foundation.p.d(qVarG, wVar2.w1(), u0Var2));
                } else {
                    z = false;
                    r13.j0(-1471943575);
                }
                r13.s(z);
                function2 = function1;
                nVar = nVar2;
                u0Var = u0Var2;
                r8 = z;
                i5 = i6;
                list = list2;
                r12 = r13;
            }
            r12.s(r8);
            r12.s(true);
            r11 = r12;
        } else {
            i0Var.c0();
            r11 = i0Var;
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(k0Var, function1, i2, 7);
        }
    }

    public static final void r(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2033731723);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            androidx.compose.animation.core.i0 i0VarH = u1.h("restaurant-explicit-signal-pulse", i0Var, 0);
            androidx.compose.animation.core.h0 h0VarB = u1.b(i0VarH, 0.25f, 2.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1200, 0, null, 6), RepeatMode.Restart), "restaurant-explicit-signal-pulse-scale", i0Var, 29112, 0);
            androidx.compose.animation.core.h0 h0VarB2 = u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.25f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(600, 0, null, 6), RepeatMode.Reverse), "restaurant-explicit-signal-pulse-alpha", i0Var, 29112, 0);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_overflow_pulse_background_primary_bg, i0Var, 0);
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6882e), 24.0f);
            boolean zG = i0Var.g(h0VarB) | i0Var.g(h0VarB2);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(29, h0VarB, h0VarB2);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new p0(0);
                i0Var.t0(objU2);
            }
            androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.ui.semantics.r.a(qVarH, (Function1) objU2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 18);
        }
    }

    public static final void s(in.swiggy.android.widget.rig.compose.kit.b1 b1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        b1Var.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1907033690);
        int i3 = (i0Var2.g(b1Var) ? 4 : 2) | i2 | (i0Var2.i(function0) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = b1Var.f77643a;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(8.0f, androidx.compose.ui.draw.n.e(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 220.0f, 1, androidx.compose.ui.n.b), 4.0f, androidx.compose.foundation.shape.g.b(8.0f), false, 0L, 0L, 28), i0Var2, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(androidx.compose.foundation.p.d(qVarI, wVar.Q1(), androidx.compose.ui.graphics.i0.b), false, b1Var.f77644c, new androidx.compose.ui.semantics.k(0), null, function0, 9), 12.0f, 8.0f);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new h(b1Var, 11);
                i0Var2.t0(objU);
            }
            i0Var = i0Var2;
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarL, false, (Function1) objU), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(b1Var, function0, i2, 6);
        }
    }

    public static final void t(final String str, final in.swiggy.android.widget.rig.compose.kit.m0 m0Var, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        Object rigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1;
        Boolean bool;
        com.airbnb.lottie.compose.l lVar;
        com.airbnb.lottie.j jVar;
        androidx.compose.runtime.h1 h1Var;
        Object rigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1;
        com.airbnb.lottie.compose.f fVar;
        View view;
        Object[] objArr;
        in.swiggy.android.widget.rig.compose.kit.m0 m0Var2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1015124367);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(m0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function1) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            boolean z = m0Var.f77759a;
            boolean z2 = m0Var.f77760c;
            boolean z3 = m0Var.b;
            if (z) {
                View view2 = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_like_animation), null, i0Var2, 0, 62);
                com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_unlike_animation), null, i0Var2, 0, 62);
                com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var2);
                com.airbnb.lottie.j value = z3 ? lVarG.getValue() : lVarG2.getValue();
                int i5 = i4 & 14;
                boolean z4 = i5 == 4;
                Object objU = i0Var2.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z4 || objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var2.t0(objU);
                }
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU;
                boolean z5 = i5 == 4;
                Object objU2 = i0Var2.U();
                if (z5 || objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.t.p(null);
                    i0Var2.t0(objU2);
                }
                androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) objU2;
                Boolean boolValueOf = Boolean.valueOf(z3);
                int i6 = i4 & 112;
                boolean zI = i0Var2.i(value) | i0Var2.g(h1Var2) | i0Var2.g(fVarB) | i0Var2.g(h1Var3) | (i6 == 32);
                Object objU3 = i0Var2.U();
                if (zI || objU3 == w0Var) {
                    bool = boolValueOf;
                    lVar = lVarG2;
                    jVar = value;
                    rigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1 = new RigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1(jVar, fVarB, m0Var, h1Var2, h1Var3, null);
                    h1Var = h1Var2;
                    i0Var2.t0(rigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1);
                } else {
                    h1Var = h1Var2;
                    jVar = value;
                    lVar = lVarG2;
                    bool = boolValueOf;
                    rigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1 = objU3;
                }
                androidx.compose.runtime.j.h(str, jVar, bool, (Function2) rigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1, i0Var2);
                Boolean boolValueOf2 = Boolean.valueOf(z3);
                com.airbnb.lottie.j value2 = lVarG.getValue();
                com.airbnb.lottie.j value3 = lVar.getValue();
                Boolean bool2 = (Boolean) h1Var.getValue();
                bool2.booleanValue();
                Object[] objArr2 = {str, boolValueOf2, value2, value3, bool2};
                com.airbnb.lottie.compose.l lVar2 = lVar;
                boolean zG = i0Var2.g(h1Var) | i0Var2.g(h1Var3) | (i6 == 32) | i0Var2.i(r3) | i0Var2.g(lVarG) | i0Var2.g(lVar2) | i0Var2.g(fVarB);
                Object objU4 = i0Var2.U();
                if (zG || objU4 == w0Var) {
                    fVar = fVarB;
                    view = r3;
                    objArr = objArr2;
                    m0Var2 = m0Var;
                    rigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1 = new RigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1(m0Var2, view, h1Var, h1Var3, lVarG, lVar2, fVar, null);
                    i0Var2.t0(rigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1);
                } else {
                    objArr = objArr2;
                    rigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1 = objU4;
                    fVar = fVarB;
                    view = view2;
                    m0Var2 = m0Var;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) rigRestaurantCardRendererKt$RestaurantFavoriteAction$3$1, i0Var2);
                com.airbnb.lottie.j jVarF = fVar.f();
                boolean zG2 = i0Var2.g(fVar);
                Object objU5 = i0Var2.U();
                if (zG2 || objU5 == w0Var) {
                    objU5 = new f(fVar, 3);
                    i0Var2.t0(objU5);
                }
                Function0 function0 = (Function0) objU5;
                androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(n2.o(androidx.compose.ui.n.b, 36.0f), z2 ? 0.45f : 1.0f);
                boolean z6 = i6 == 32;
                Object objU6 = i0Var2.U();
                if (z6 || objU6 == w0Var) {
                    objU6 = new h(m0Var2, 10);
                    i0Var2.t0(objU6);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarJ, false, (Function1) objU6);
                boolean z7 = !z2;
                String str2 = m0Var2.f77762e;
                androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
                boolean zI2 = i0Var2.i(view) | ((i4 & 896) == 256);
                Object objU7 = i0Var2.U();
                if (zI2 || objU7 == w0Var) {
                    objU7 = new in.swiggy.android.widget.compact.item.compose.e(14, view, function1);
                    i0Var2.t0(objU7);
                }
                i0Var = i0Var2;
                com.airbnb.lottie.compose.c.c(jVarF, function0, androidx.compose.foundation.p.k(qVarB, z7, str2, kVar, null, (Function0) objU7, 8), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
            } else {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i7 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.o0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i8 = i7;
                        int i9 = i2;
                        Function1 function3 = function1;
                        in.swiggy.android.widget.rig.compose.kit.m0 m0Var3 = m0Var;
                        String str3 = str;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i8) {
                            case 0:
                                t0.t(str3, m0Var3, function3, mVar2, androidx.compose.runtime.j.t(i9 | 1));
                                break;
                            default:
                                t0.t(str3, m0Var3, function3, mVar2, androidx.compose.runtime.j.t(i9 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = i8;
                    int i10 = i2;
                    Function1 function3 = function1;
                    in.swiggy.android.widget.rig.compose.kit.m0 m0Var3 = m0Var;
                    String str3 = str;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            t0.t(str3, m0Var3, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                        default:
                            t0.t(str3, m0Var3, function3, mVar2, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void u(in.swiggy.android.widget.rig.compose.kit.e eVar, int i2, String str, androidx.compose.runtime.m mVar, int i3, int i4) {
        int i5;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1633745805);
        int i6 = i3 | (i0Var.g(eVar) ? 4 : 2);
        int i7 = i4 & 4;
        if (i7 != 0) {
            i5 = i6 | 384;
        } else {
            i5 = i6 | (i0Var.g(str) ? 256 : 128);
        }
        if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
            if (i7 != 0) {
                str = null;
            }
            float f2 = i2;
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(f2);
            String str2 = eVar.f77680a;
            in.swiggy.android.dls.imageloading.a aVar = eVar.b;
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.ui.n.b, f2);
            boolean z = ((i5 & 896) == 256) | ((i5 & 14) == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(28, str, eVar);
                i0Var.t0(objU);
            }
            in.swiggy.android.dls.compose.utils.f.a(str2, aVar, iS, -1, androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU), i0Var, 3072);
        } else {
            i0Var.c0();
        }
        String str3 = str;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.superbutton.f0(eVar, i2, str3, i3, i4);
        }
    }

    public static final void v(in.swiggy.android.widget.rig.compose.kit.c1 c1Var, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        c1Var.getClass();
        String str = c1Var.f77659c;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(611791105);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c1Var) ? 4 : 2) | i2;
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
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            y2 y2Var = (y2) i0Var.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            boolean zG2 = i0Var.g(str);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(0);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU2;
            float fN0 = dVar.n0(((Number) h1Var2.getValue()).intValue());
            in.swiggy.android.widget.rig.compose.kit.d0 d0Var = c1Var.f77660d.b;
            int i4 = i3 & 14;
            boolean zG3 = (i4 == 4) | i0Var.g(h1Var2);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new RigRestaurantCardRendererKt$RigRestaurantCard$1$1(c1Var, h1Var2, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.i(str, d0Var, (Function2) objU3, i0Var);
            Boolean boolValueOf = Boolean.valueOf(c1Var.f77661e.f77636f);
            Object value = y2Var.getValue();
            boolean zG4 = (i4 == 4) | i0Var.g(h1Var) | i0Var.g(y2Var);
            Object objU4 = i0Var.U();
            if (zG4 || objU4 == w0Var) {
                objU4 = new RigRestaurantCardRendererKt$RigRestaurantCard$2$1(c1Var, y2Var, h1Var, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.h(str, boolValueOf, value, (Function2) objU4, i0Var);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(androidx.compose.ui.n.b, 1.0f), 16.0f, 10.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jM1 = wVar.m1();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.d(qVarE, 4.0f, fVarB, false, jM1, wVar2.X1()), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, wVar3.Q1(), androidx.compose.ui.graphics.i0.b);
            String str2 = c1Var.f77666j;
            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
            boolean zI = i0Var.i(view) | ((i3 & 112) == 32);
            Object objU5 = i0Var.U();
            if (zI || objU5 == w0Var) {
                objU5 = new in.swiggy.android.widget.compact.item.compose.e(12, view, function1);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarD2, false, str2, kVar, null, (Function0) objU5, 9);
            boolean z = i4 == 4;
            Object objU6 = i0Var.U();
            if (z || objU6 == w0Var) {
                objU6 = new h(c1Var, 7);
                i0Var.t0(objU6);
            }
            androidx.compose.foundation.layout.z2.a(androidx.compose.ui.semantics.r.b(qVarK, false, (Function1) objU6), null, false, androidx.compose.runtime.internal.g.d(1861689781, new com.swiggy.android.dw.renderer.compose.view.l(c1Var, function1, fN0, h1Var2), i0Var), i0Var, 3072, 6);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(c1Var, function1, qVar, i2, 27);
        }
    }

    public static final void w(androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, androidx.compose.runtime.h1 h1Var4, y2 y2Var, androidx.compose.runtime.h1 h1Var5, androidx.compose.runtime.h1 h1Var6, androidx.compose.runtime.h1 h1Var7, androidx.compose.runtime.h1 h1Var8, androidx.compose.runtime.h1 h1Var9, androidx.compose.runtime.h1 h1Var10) {
        if (!((Boolean) h1Var.getValue()).booleanValue() && ((Boolean) h1Var2.getValue()).booleanValue() && ((Boolean) h1Var3.getValue()).booleanValue() && ((Boolean) h1Var4.getValue()).booleanValue()) {
            h1Var.setValue(Boolean.TRUE);
        } else if (((Boolean) h1Var.getValue()).booleanValue()) {
            x(y2Var, h1Var5, h1Var6, h1Var7, h1Var8, h1Var9, h1Var10);
        }
    }

    public static final void x(y2 y2Var, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, androidx.compose.runtime.h1 h1Var3, androidx.compose.runtime.h1 h1Var4, androidx.compose.runtime.h1 h1Var5, androidx.compose.runtime.h1 h1Var6) {
        float f2;
        h1Var.setValue(Boolean.TRUE);
        if (((Boolean) y2Var.getValue()).booleanValue()) {
            if (((Boolean) h1Var2.getValue()).booleanValue()) {
                f2 = 1.0f;
            } else if (((Boolean) h1Var3.getValue()).booleanValue()) {
                f2 = 0.7f;
            } else {
                f2 = ((Boolean) h1Var4.getValue()).booleanValue() ? 0.05f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if (!Intrinsics.c((Float) h1Var5.getValue(), f2)) {
                h1Var5.setValue(Float.valueOf(f2));
                ((Function1) h1Var6.getValue()).invoke(new in.swiggy.android.widget.rig.compose.kit.d1(f2));
            }
            h1Var.setValue(Boolean.FALSE);
        }
    }
}
