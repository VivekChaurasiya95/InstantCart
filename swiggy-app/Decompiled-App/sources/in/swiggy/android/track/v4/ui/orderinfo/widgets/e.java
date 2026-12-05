package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.compose.animation.c0;
import androidx.compose.animation.f0;
import androidx.compose.animation.o;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.r;
import in.swiggy.android.track.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static final void a(in.swiggy.android.track.v4.data.trackactions.c cVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1963933406);
        int i3 = (i0Var.i(cVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            b0.h(cVar, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(cVar, i2, 0);
        }
    }

    public static final void b(q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-797009380);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_copy_icon, i0Var, 0);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, n.track_actions_toolbar_copy_order_id);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            p.a(cVarA0, strA, k.k(n2.o(qVar, 24.0f), 4.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.f(), 5), i0Var, 8, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 8);
        }
    }

    public static final void c(int i2, m mVar, q qVar, String str) {
        boolean z;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1916153439);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & 14;
            boolean z3 = i4 == 4;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z3 || objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean z4 = i4 == 4;
            Object objU2 = i0Var.U();
            if (z4 || objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-282995153);
                x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, qVar, 0, null, 0, false, null, false, null, null, null, i0Var, i4 | 432 | ((i3 << 6) & 7168), 0, 8176);
                i0Var.s(false);
            } else {
                i0Var.j0(-282752237);
                q qVarE = n2.e(qVar, 1.0f);
                i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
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
                r1 r1Var = new r1(1.0f, false);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                boolean zG = i0Var.g(h1Var2);
                Object objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(10, h1Var2);
                    i0Var.t0(objU3);
                }
                x.g(str, textStyleV2, textColor, r1Var, 1, null, 2, false, (Function1) objU3, false, null, null, null, i0Var, i4 | 1597872, 0, 7840);
                if (((Boolean) h1Var2.getValue()).booleanValue()) {
                    i0Var.j0(-862465372);
                    Object objU4 = i0Var.U();
                    if (objU4 == w0Var) {
                        objU4 = androidx.camera.camera2.internal.l.e(i0Var);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
                    boolean zG2 = i0Var.g(h1Var);
                    Object objU5 = i0Var.U();
                    if (zG2 || objU5 == w0Var) {
                        z = true;
                        objU5 = new a(1, h1Var);
                        i0Var.t0(objU5);
                    } else {
                        z = true;
                    }
                    x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, n.track_actions_more), TextStyleV2.BODY3_NEUTRAL_BOLD, textColor, p.i(androidx.compose.ui.n.b, lVar, null, false, null, null, (Function0) objU5, 28), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                    i0Var.j0(-874791189);
                }
                i0Var.s(z2);
                i0Var.s(z);
                i0Var.s(z2);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 5);
        }
    }

    public static final void d(in.swiggy.android.track.v4.data.trackactions.f fVar, m mVar, int i2) {
        in.swiggy.android.track.v4.data.trackactions.f fVar2;
        i0 i0Var;
        float f2;
        androidx.compose.ui.n nVar;
        boolean z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1615218718);
        int i3 = i2 | (i0Var2.g(fVar) ? 4 : 2);
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar2, 1.0f);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            q qVarO = k.o(qVarE, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 10.0f, 2);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar4 = k.f3586a;
            i2 i2VarA = g2.a(fVar4, fVar3, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            q qVarO2 = k.o(j2.a(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            i2 i2VarA2 = g2.a(fVar4, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
            Integer num = fVar.f66723a;
            String str = fVar.f66726e;
            if (num != null) {
                i0Var2.j0(-1295254615);
                nVar = nVar2;
                i0Var = i0Var2;
                f2 = 1.0f;
                p.a(com.google.android.play.core.appupdate.b.A0(fVar.f66723a.intValue(), i0Var2, 0), null, n2.o(nVar2, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                f2 = 1.0f;
                nVar = nVar2;
                i0Var.j0(-1295006925);
                n1.a(i0Var, n2.o(nVar, 12.0f));
                i0Var.s(false);
            }
            String strI = androidx.compose.ui.unit.a.i(fVar.f66724c, fVar.b, " x");
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, j2.a(nVar, f2), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            androidx.compose.ui.n nVar3 = nVar;
            i0Var2 = i0Var;
            x.g(strI, textStyleV2, textColor, qVarJ, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8160);
            i0Var2.s(true);
            if (str == null || StringsKt.T(str)) {
                z = false;
                i0Var2.j0(798774206);
            } else {
                x0.D(i0Var2, 809569026, nVar3, 2.0f, i0Var2);
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                z = false;
                c(0, i0Var2, k.o(nVar3, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), str);
            }
            i0Var2.s(z);
            i0Var2.s(true);
            fVar2 = fVar;
            x.g(fVar2.f66725d, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8184);
            i0Var2.s(true);
        } else {
            fVar2 = fVar;
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(fVar2, i2, 21);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v12, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r13v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.animation.core.b0, androidx.compose.animation.core.w] */
    /* JADX WARN: Type inference failed for: r28v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [int] */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r6v36 */
    public static final void e(in.swiggy.android.track.v4.data.trackactions.g gVar, q qVar, m mVar, int i2) {
        in.swiggy.android.track.v4.data.trackactions.g gVar2;
        ?? r10;
        ?? r13;
        ?? r11;
        ?? r12;
        h1 h1Var;
        ?? r1;
        Object obj;
        ?? r15;
        h1 h1Var2;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(700717189);
        int i3 = i2 | (i0Var.i(gVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(gVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            Object obj2 = objU;
            if (zI || objU == w0Var) {
                OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$1$1 orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$1$1 = new OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$1$1(gVar, null);
                i0Var.t0(orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$1$1);
                obj2 = orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$1$1;
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) obj2);
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(qVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarD = p.d(qVarJ, jQ1, androidx.compose.foundation.shape.g.b(16.0f));
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            q qVarO = k.o(qVarE, 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(k.f3591g, fVar, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD3, function5, 1.0f, true);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            String str = gVar.f66727a;
            in.swiggy.android.track.v4.data.trackactions.c cVar = gVar.f66732g;
            ArrayList arrayList = gVar.f66730e;
            x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            n1.a(i0Var, n2.g(nVar, 2.0f));
            x.g(gVar.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
            i0 i0Var2 = i0Var;
            i0Var2.s(true);
            boolean zI2 = i0Var2.i(gVar);
            Object objU2 = i0Var2.U();
            Object obj3 = objU2;
            if (zI2 || objU2 == w0Var) {
                OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1 orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1 = new OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1(gVar, null);
                i0Var2.t0(orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1);
                obj3 = orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$1$2$1;
            }
            androidx.compose.runtime.j.g(i0Var2, unit, (Function2) obj3);
            if (gVar.f66729d == null || gVar.f66728c == null) {
                r13 = 0;
                i0Var2.j0(-1635038921);
                r11 = i0Var2;
            } else {
                i0Var2.j0(-1630386627);
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                q qVarO2 = k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                Object objU3 = i0Var2.U();
                Object objE = objU3;
                if (objU3 == w0Var) {
                    objE = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objE;
                boolean zI3 = i0Var2.i(gVar);
                Object objU4 = i0Var2.U();
                Object obj4 = objU4;
                if (zI3 || objU4 == w0Var) {
                    in.swiggy.android.searchresults.shimmer.a aVar = new in.swiggy.android.searchresults.shimmer.a(gVar, 22);
                    i0Var2.t0(aVar);
                    obj4 = aVar;
                }
                x.g(gVar.f66728c, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.SPECIAL_BUTTON_TEXT, p.i(qVarO2, lVar, null, false, null, null, (Function0) obj4, 28), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                r11 = i0Var2;
                r13 = 0;
            }
            r11.s(r13);
            x0.u(r11, true, nVar, 10.0f, r11);
            com.google.android.gms.dynamite.f.p0(r11).getClass();
            m(r13, r13, r11, k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar));
            com.google.android.gms.dynamite.f.p0(r11).getClass();
            n1.a(r11, n2.g(nVar, 12.0f));
            Object objU5 = r11.U();
            Object obj5 = objU5;
            if (objU5 == w0Var) {
                h1 h1VarP = t.p(Boolean.FALSE);
                r11.t0(h1VarP);
                obj5 = h1VarP;
            }
            h1 h1Var3 = (h1) obj5;
            int size = arrayList.size() - 2;
            ?? r14 = size;
            if (size < 0) {
                r14 = r13;
            }
            r11.j0(-95785607);
            ?? r5 = r13;
            ?? r16 = r14;
            for (Object obj6 : arrayList) {
                int i4 = r5 + 1;
                if (r5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.track.v4.data.trackactions.f fVar2 = (in.swiggy.android.track.v4.data.trackactions.f) obj6;
                if (r5 < 2) {
                    r11.j0(952633344);
                    d(fVar2, r11, r13);
                    r11.s(r13);
                    h1Var2 = h1Var3;
                    r15 = r16;
                } else {
                    r11.j0(952717199);
                    boolean zBooleanValue = ((Boolean) h1Var3.getValue()).booleanValue();
                    f0 f0VarA = c0.d(null, 15).a(c0.e(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 600, null, 4), 2));
                    androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-101696961, new in.swiggy.android.dogallery.ui.gallery.tab.a(fVar2, 12), r11);
                    r15 = r16 == true ? 1 : 0;
                    h1Var2 = h1Var3;
                    o.f(zBooleanValue, null, f0VarA, null, null, fVarD, r11, 1575942, 26);
                    r11.s(r13);
                }
                r16 = r15;
                r5 = i4;
                h1Var3 = h1Var2;
            }
            h1 h1Var4 = h1Var3;
            ?? r17 = r16;
            r11.s(r13);
            o.f((((Boolean) h1Var4.getValue()).booleanValue() || r17 <= 0) ? r13 : 1, null, null, c0.n(null, 15).a(c0.f(null, 3)), null, androidx.compose.runtime.internal.g.d(-1810267145, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.b(r17 == true ? 1 : 0, h1Var4, gVar), r11), r11, 1597446, 22);
            r11.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            n1.a(r11, com.swiggy.gandalf.widgets.v2.h.k(r11, r13, (d0) r11.k(z2Var), nVar, 12.0f));
            r11.j0(1043118094);
            d0 d0Var = (d0) r11.k(z2Var);
            r11.s(r13);
            d0Var.getClass();
            m(r13, r13, r11, k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar));
            Object objU6 = r11.U();
            Object obj7 = objU6;
            if (objU6 == w0Var) {
                h1 h1VarP2 = t.p(Boolean.FALSE);
                r11.t0(h1VarP2);
                obj7 = h1VarP2;
            }
            h1 h1Var5 = (h1) obj7;
            ?? r18 = r11;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) h1Var5.getValue()).booleanValue() ? 180.0f : 0.0f, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, r13, null, 6), "chevron", null, r18, 3120, 20);
            r18.j0(1043118094);
            d0 d0Var2 = (d0) r18.k(z2Var);
            r18.s(r13);
            d0Var2.getClass();
            q qVarE2 = n2.e(k.k(nVar, 16.0f), 1.0f);
            Object objU7 = r18.U();
            Object objE2 = objU7;
            if (objU7 == w0Var) {
                objE2 = androidx.camera.camera2.internal.l.e(r18);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objE2;
            boolean zI4 = r18.i(gVar);
            Object objU8 = r18.U();
            Object obj8 = objU8;
            if (zI4 || objU8 == w0Var) {
                c cVar2 = new c(r13, h1Var5, gVar);
                r18.t0(cVar2);
                obj8 = cVar2;
            }
            q qVarI = p.i(qVarE2, lVar2, null, false, null, null, (Function0) obj8, 28);
            i2 i2VarA2 = g2.a(k.f3586a, fVar, r18, 54);
            int iHashCode4 = Long.hashCode(r18.T);
            androidx.compose.runtime.internal.k kVarM4 = r18.m();
            q qVarD5 = androidx.compose.ui.j.d(r18, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            r18.n0();
            if (r18.S) {
                r18.l(function6);
            } else {
                r18.w0();
            }
            androidx.compose.runtime.j.r(r18, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(r18, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(r18, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(r18, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(r18, qVarD5, androidx.compose.ui.node.f.f7794d);
            ?? r28 = r13;
            x.g(gVar.f66731f, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, r18, 432, 0, 8184);
            ?? r19 = r18;
            if (cVar != null) {
                x0.t(r19, 970980890, nVar, 4.0f, r19);
                in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.o.f12124c;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                    androidx.transition.o.f12124c = bVar;
                }
                IconColor iconColor = IconColor.TEXT_COLOR_MED_EMPHASIS;
                boolean zG = r19.g(y2VarB);
                Object objU9 = r19.U();
                Object obj9 = objU9;
                if (zG || objU9 == w0Var) {
                    defpackage.r rVar = new defpackage.r(y2VarB, 14);
                    r19.t0(rVar);
                    obj9 = rVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, androidx.compose.ui.graphics.i0.h(nVar, (Function1) obj9), iconColor, false, r19, 3120, 16);
                r12 = r19;
            } else {
                r19.j0(962477838);
                r12 = r19;
            }
            r12.s(r28);
            r12.s(true);
            if (cVar == null) {
                r12.j0(1328958907);
                r12.s(r28);
                gVar2 = gVar;
            } else {
                r12.j0(1328958908);
                Boolean bool = (Boolean) h1Var5.getValue();
                bool.getClass();
                gVar2 = gVar;
                boolean zI5 = r12.i(gVar2);
                Object objU10 = r12.U();
                if (zI5 || objU10 == w0Var) {
                    h1Var = h1Var5;
                    r1 = 0;
                    OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$7$1$1 orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$7$1$1 = new OrderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$7$1$1(gVar2, h1Var, null);
                    r12.t0(orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$7$1$1);
                    obj = orderDetailsBillingWidgetCardKt$OrderDetailsBillingWidgetCard$2$7$1$1;
                } else {
                    h1Var = h1Var5;
                    r1 = 0;
                    obj = objU10;
                }
                androidx.compose.runtime.j.g(r12, bool, (Function2) obj);
                o.f(((Boolean) h1Var.getValue()).booleanValue(), null, c0.d(r1, 15).a(c0.e(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 150, r1, 4), 2)), null, null, androidx.compose.runtime.internal.g.d(-1785017914, new in.swiggy.android.dogallery.ui.gallery.tab.a(cVar, 13), r12), r12, 1575942, 26);
                r12.s(r28);
            }
            r12.s(true);
            r10 = r12;
        } else {
            gVar2 = gVar;
            i0Var.c0();
            r10 = i0Var;
        }
        y1 y1VarW = r10.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(gVar2, qVar, i2, 10);
        }
    }

    public static final void f(int i2, m mVar, String str, String str2, List list, Function0 function0, Function1 function1) {
        int i3;
        Function1 function2;
        androidx.compose.ui.n nVar;
        str2.getClass();
        function0.getClass();
        list.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(644401779);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(list) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar2, 1.0f);
            long j2 = androidx.compose.ui.graphics.a0.b;
            long jC = androidx.compose.ui.graphics.a0.c(0.5f, j2, 14);
            long jC2 = androidx.compose.ui.graphics.a0.c(0.5f, j2, 14);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarM = androidx.compose.foundation.layout.z2.m(p.d(androidx.compose.ui.draw.n.e(qVarE, 6.0f, u0Var, false, jC, jC2, 4), com.google.android.gms.dynamite.f.b0(i0Var).Q1(), u0Var));
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO = k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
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
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.g(n2.e(nVar2, 1.0f), 56.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(k.f3591g, fVar, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            q qVarA = j2.a(nVar2, 1.0f);
            i2 i2VarA2 = g2.a(k.f3586a, fVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            boolean z = (i3 & 896) == 256;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.f(29, function0);
                i0Var.t0(objU);
            }
            q qVarK = p.k(nVar2, false, null, null, null, (Function0) objU, 15);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            int i4 = i3;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, qVarK, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3120, 16);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO2 = k.o(nVar2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
            }
            x.g(str, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarO2.then(new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false)), 1, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 25008, 0, 8160);
            i0Var = i0Var;
            if (StringsKt.T(str2)) {
                function2 = function1;
                nVar = nVar2;
                i0Var.j0(50270513);
            } else {
                i0Var.j0(54140181);
                q qVarO3 = k.o(nVar2, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                nVar = nVar2;
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                boolean z2 = ((i4 & 112) == 32) | ((57344 & i4) == 16384);
                Object objU3 = i0Var.U();
                if (z2 || objU3 == w0Var) {
                    function2 = function1;
                    objU3 = new in.swiggy.android.composer.feature.referral.ui.a(function2, str2, 1);
                    i0Var.t0(objU3);
                } else {
                    function2 = function1;
                }
                b(p.i(qVarO3, lVar, null, false, null, null, (Function0) objU3, 28), i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.j0(1474225218);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.track.v4.data.trackactions.h hVar = (in.swiggy.android.track.v4.data.trackactions.h) it.next();
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                q qVarD4 = p.d(nVar, wVar.X(), androidx.compose.foundation.shape.g.b(40.0f));
                Object objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU4;
                boolean zG = i0Var.g(hVar);
                Object objU5 = i0Var.U();
                if (zG || objU5 == w0Var) {
                    objU5 = new f(hVar, 1);
                    i0Var.t0(objU5);
                }
                q qVarI = p.i(qVarD4, lVar2, null, false, null, null, (Function0) objU5, 28);
                i0Var.j0(1043118094);
                z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var);
                i0Var.s(false);
                d0Var.getClass();
                q qVarL = k.l(qVarI, 16.0f, 8.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarL);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function9 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function9);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD5, androidx.compose.ui.node.f.f7794d);
                i0 i0Var2 = i0Var;
                x.g(hVar.f66739a, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.SPECIAL_BUTTON_TEXT, null, 1, null, 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8168);
                i0Var = i0Var2;
                i0Var.s(true);
                nVar = nVar;
            }
            x0.u(i0Var, false, nVar, 8.0f, i0Var);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            function2 = function1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(str, str2, function0, list, function2, i2, 9);
        }
    }

    public static final void g(androidx.compose.runtime.internal.f fVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1414763169);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            q qVarM = k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarE);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = p.d(qVarM, wVar.Q1(), androidx.compose.foundation.shape.g.b(20.0f));
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            q qVarK = k.k(qVarD, 16.0f);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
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
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s0(fVar, i2, 11);
        }
    }

    public static final void h(m0 m0Var, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1924094573);
        int i3 = 4;
        int i4 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            g(androidx.compose.runtime.internal.g.d(1762599, new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, i3), i0Var), i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, i2, 5);
        }
    }

    public static final void i(m0 m0Var, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-967450468);
        int i3 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            g(androidx.compose.runtime.internal.g.d(899794722, new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, 6), i0Var), i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, i2, 7);
        }
    }

    public static final void j(m0 m0Var, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(973895994);
        int i3 = 2;
        int i4 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            g(androidx.compose.runtime.internal.g.d(-948435980, new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, i3), i0Var), i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void k(androidx.compose.ui.graphics.w wVar, androidx.compose.ui.unit.g gVar, Float f2, float f3, float f4, androidx.compose.ui.graphics.z0 z0Var, m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.unit.g gVar2;
        int i5;
        Float f5;
        int i6;
        int i7;
        float f6;
        int i8;
        boolean z;
        androidx.compose.ui.unit.g gVar3;
        androidx.compose.ui.graphics.z0 z0Var2;
        Float f7;
        float f8;
        y1 y1VarW;
        androidx.compose.ui.graphics.z0 z0VarB;
        androidx.compose.ui.n nVar;
        q qVarG;
        int i9;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1300595224);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(wVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                gVar2 = gVar;
                i4 |= i0Var.g(gVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    f5 = f2;
                    if (i0Var.g(f5)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if (i0Var.d(f3)) {
                        i9 = Barcode.FORMAT_PDF417;
                    } else {
                        i9 = 1024;
                    }
                    i4 |= i9;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        f6 = f4;
                        if (i0Var.d(f6)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= Streams.DEFAULT_BUFFER_SIZE;
                    }
                    if ((74899 & i4) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i4 & 1, z)) {
                        i0Var.e0();
                        if ((i2 & 1) != 0 || i0Var.F()) {
                            if (i10 != 0) {
                                gVar2 = null;
                            }
                            if (i5 != 0) {
                                f5 = null;
                            }
                            if (i7 != 0) {
                                f6 = 50.0f;
                            }
                            z0VarB = androidx.compose.foundation.shape.g.b(f6);
                        } else {
                            i0Var.c0();
                            z0VarB = z0Var;
                        }
                        i0Var.t();
                        nVar = androidx.compose.ui.n.b;
                        if (gVar2 != null) {
                            qVarG = n2.p(nVar, gVar2.f8729a, f3);
                        } else if (f5 != null) {
                            qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
                        } else {
                            qVarG = n2.g(n2.e(nVar, 1.0f), f3);
                        }
                        androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
                        androidx.compose.ui.unit.g gVar4 = gVar2;
                        z0Var2 = z0VarB;
                        gVar3 = gVar4;
                    } else {
                        i0Var.c0();
                        gVar3 = gVar2;
                        z0Var2 = z0Var;
                    }
                    f7 = f5;
                    f8 = f6;
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
                    }
                }
                i4 |= 24576;
                f6 = f4;
                if ((196608 & i2) == 0) {
                    i4 |= Streams.DEFAULT_BUFFER_SIZE;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            gVar2 = null;
                        }
                        if (i5 != 0) {
                            f5 = null;
                        }
                        if (i7 != 0) {
                            f6 = 50.0f;
                        }
                        z0VarB = androidx.compose.foundation.shape.g.b(f6);
                    } else {
                        if (i10 != 0) {
                            gVar2 = null;
                        }
                        if (i5 != 0) {
                            f5 = null;
                        }
                        if (i7 != 0) {
                            f6 = 50.0f;
                        }
                        z0VarB = androidx.compose.foundation.shape.g.b(f6);
                    }
                    i0Var.t();
                    nVar = androidx.compose.ui.n.b;
                    if (gVar2 != null) {
                        qVarG = n2.p(nVar, gVar2.f8729a, f3);
                    } else if (f5 != null) {
                        qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
                    } else {
                        qVarG = n2.g(n2.e(nVar, 1.0f), f3);
                    }
                    androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
                    androidx.compose.ui.unit.g gVar5 = gVar2;
                    z0Var2 = z0VarB;
                    gVar3 = gVar5;
                } else {
                    i0Var.c0();
                    gVar3 = gVar2;
                    z0Var2 = z0Var;
                }
                f7 = f5;
                f8 = f6;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
                }
            }
            i4 |= 384;
            f5 = f2;
            if ((i2 & 3072) == 0) {
                if (i0Var.d(f3)) {
                    i9 = Barcode.FORMAT_PDF417;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    f6 = f4;
                    if (i0Var.d(f6)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((196608 & i2) == 0) {
                    i4 |= Streams.DEFAULT_BUFFER_SIZE;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            gVar2 = null;
                        }
                        if (i5 != 0) {
                            f5 = null;
                        }
                        if (i7 != 0) {
                            f6 = 50.0f;
                        }
                        z0VarB = androidx.compose.foundation.shape.g.b(f6);
                    } else {
                        if (i10 != 0) {
                            gVar2 = null;
                        }
                        if (i5 != 0) {
                            f5 = null;
                        }
                        if (i7 != 0) {
                            f6 = 50.0f;
                        }
                        z0VarB = androidx.compose.foundation.shape.g.b(f6);
                    }
                    i0Var.t();
                    nVar = androidx.compose.ui.n.b;
                    if (gVar2 != null) {
                        qVarG = n2.p(nVar, gVar2.f8729a, f3);
                    } else if (f5 != null) {
                        qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
                    } else {
                        qVarG = n2.g(n2.e(nVar, 1.0f), f3);
                    }
                    androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
                    androidx.compose.ui.unit.g gVar6 = gVar2;
                    z0Var2 = z0VarB;
                    gVar3 = gVar6;
                } else {
                    i0Var.c0();
                    gVar3 = gVar2;
                    z0Var2 = z0Var;
                }
                f7 = f5;
                f8 = f6;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
                }
            }
            i4 |= 24576;
            f6 = f4;
            if ((196608 & i2) == 0) {
                i4 |= Streams.DEFAULT_BUFFER_SIZE;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        gVar2 = null;
                    }
                    if (i5 != 0) {
                        f5 = null;
                    }
                    if (i7 != 0) {
                        f6 = 50.0f;
                    }
                    z0VarB = androidx.compose.foundation.shape.g.b(f6);
                } else {
                    if (i10 != 0) {
                        gVar2 = null;
                    }
                    if (i5 != 0) {
                        f5 = null;
                    }
                    if (i7 != 0) {
                        f6 = 50.0f;
                    }
                    z0VarB = androidx.compose.foundation.shape.g.b(f6);
                }
                i0Var.t();
                nVar = androidx.compose.ui.n.b;
                if (gVar2 != null) {
                    qVarG = n2.p(nVar, gVar2.f8729a, f3);
                } else if (f5 != null) {
                    qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
                } else {
                    qVarG = n2.g(n2.e(nVar, 1.0f), f3);
                }
                androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
                androidx.compose.ui.unit.g gVar7 = gVar2;
                z0Var2 = z0VarB;
                gVar3 = gVar7;
            } else {
                i0Var.c0();
                gVar3 = gVar2;
                z0Var2 = z0Var;
            }
            f7 = f5;
            f8 = f6;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
            }
        }
        i4 |= 48;
        gVar2 = gVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                f5 = f2;
                if (i0Var.g(f5)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.d(f3)) {
                    i9 = Barcode.FORMAT_PDF417;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    f6 = f4;
                    if (i0Var.d(f6)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((196608 & i2) == 0) {
                    i4 |= Streams.DEFAULT_BUFFER_SIZE;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i10 != 0) {
                            gVar2 = null;
                        }
                        if (i5 != 0) {
                            f5 = null;
                        }
                        if (i7 != 0) {
                            f6 = 50.0f;
                        }
                        z0VarB = androidx.compose.foundation.shape.g.b(f6);
                    } else {
                        if (i10 != 0) {
                            gVar2 = null;
                        }
                        if (i5 != 0) {
                            f5 = null;
                        }
                        if (i7 != 0) {
                            f6 = 50.0f;
                        }
                        z0VarB = androidx.compose.foundation.shape.g.b(f6);
                    }
                    i0Var.t();
                    nVar = androidx.compose.ui.n.b;
                    if (gVar2 != null) {
                        qVarG = n2.p(nVar, gVar2.f8729a, f3);
                    } else if (f5 != null) {
                        qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
                    } else {
                        qVarG = n2.g(n2.e(nVar, 1.0f), f3);
                    }
                    androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
                    androidx.compose.ui.unit.g gVar8 = gVar2;
                    z0Var2 = z0VarB;
                    gVar3 = gVar8;
                } else {
                    i0Var.c0();
                    gVar3 = gVar2;
                    z0Var2 = z0Var;
                }
                f7 = f5;
                f8 = f6;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
                }
            }
            i4 |= 24576;
            f6 = f4;
            if ((196608 & i2) == 0) {
                i4 |= Streams.DEFAULT_BUFFER_SIZE;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        gVar2 = null;
                    }
                    if (i5 != 0) {
                        f5 = null;
                    }
                    if (i7 != 0) {
                        f6 = 50.0f;
                    }
                    z0VarB = androidx.compose.foundation.shape.g.b(f6);
                } else {
                    if (i10 != 0) {
                        gVar2 = null;
                    }
                    if (i5 != 0) {
                        f5 = null;
                    }
                    if (i7 != 0) {
                        f6 = 50.0f;
                    }
                    z0VarB = androidx.compose.foundation.shape.g.b(f6);
                }
                i0Var.t();
                nVar = androidx.compose.ui.n.b;
                if (gVar2 != null) {
                    qVarG = n2.p(nVar, gVar2.f8729a, f3);
                } else if (f5 != null) {
                    qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
                } else {
                    qVarG = n2.g(n2.e(nVar, 1.0f), f3);
                }
                androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
                androidx.compose.ui.unit.g gVar9 = gVar2;
                z0Var2 = z0VarB;
                gVar3 = gVar9;
            } else {
                i0Var.c0();
                gVar3 = gVar2;
                z0Var2 = z0Var;
            }
            f7 = f5;
            f8 = f6;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
            }
        }
        i4 |= 384;
        f5 = f2;
        if ((i2 & 3072) == 0) {
            if (i0Var.d(f3)) {
                i9 = Barcode.FORMAT_PDF417;
            } else {
                i9 = 1024;
            }
            i4 |= i9;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                f6 = f4;
                if (i0Var.d(f6)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((196608 & i2) == 0) {
                i4 |= Streams.DEFAULT_BUFFER_SIZE;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i10 != 0) {
                        gVar2 = null;
                    }
                    if (i5 != 0) {
                        f5 = null;
                    }
                    if (i7 != 0) {
                        f6 = 50.0f;
                    }
                    z0VarB = androidx.compose.foundation.shape.g.b(f6);
                } else {
                    if (i10 != 0) {
                        gVar2 = null;
                    }
                    if (i5 != 0) {
                        f5 = null;
                    }
                    if (i7 != 0) {
                        f6 = 50.0f;
                    }
                    z0VarB = androidx.compose.foundation.shape.g.b(f6);
                }
                i0Var.t();
                nVar = androidx.compose.ui.n.b;
                if (gVar2 != null) {
                    qVarG = n2.p(nVar, gVar2.f8729a, f3);
                } else if (f5 != null) {
                    qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
                } else {
                    qVarG = n2.g(n2.e(nVar, 1.0f), f3);
                }
                androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
                androidx.compose.ui.unit.g gVar10 = gVar2;
                z0Var2 = z0VarB;
                gVar3 = gVar10;
            } else {
                i0Var.c0();
                gVar3 = gVar2;
                z0Var2 = z0Var;
            }
            f7 = f5;
            f8 = f6;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
            }
        }
        i4 |= 24576;
        f6 = f4;
        if ((196608 & i2) == 0) {
            i4 |= Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    gVar2 = null;
                }
                if (i5 != 0) {
                    f5 = null;
                }
                if (i7 != 0) {
                    f6 = 50.0f;
                }
                z0VarB = androidx.compose.foundation.shape.g.b(f6);
            } else {
                if (i10 != 0) {
                    gVar2 = null;
                }
                if (i5 != 0) {
                    f5 = null;
                }
                if (i7 != 0) {
                    f6 = 50.0f;
                }
                z0VarB = androidx.compose.foundation.shape.g.b(f6);
            }
            i0Var.t();
            nVar = androidx.compose.ui.n.b;
            if (gVar2 != null) {
                qVarG = n2.p(nVar, gVar2.f8729a, f3);
            } else if (f5 != null) {
                qVarG = n2.g(n2.e(nVar, f5.floatValue()), f3);
            } else {
                qVarG = n2.g(n2.e(nVar, 1.0f), f3);
            }
            androidx.compose.foundation.layout.r.a(p.c(qVarG, wVar, z0VarB, 4), i0Var, 0);
            androidx.compose.ui.unit.g gVar11 = gVar2;
            z0Var2 = z0VarB;
            gVar3 = gVar11;
        } else {
            i0Var.c0();
            gVar3 = gVar2;
            z0Var2 = z0Var;
        }
        f7 = f5;
        f8 = f6;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.j(wVar, gVar3, f7, f3, f8, z0Var2, i2, i3);
        }
    }

    public static final void l(m0 m0Var, Function0 function0, m mVar, int i2) {
        int i3;
        m0 m0Var2 = m0Var;
        i0 i0Var = (i0) mVar;
        i0Var.l0(15678337);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarM = androidx.compose.foundation.layout.z2.m(p.d(n2.e(nVar, 1.0f), com.google.android.gms.dynamite.f.b0(i0Var).Q1(), androidx.compose.ui.graphics.i0.b));
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO = k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.g(n2.e(nVar, 1.0f), 56.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            boolean z = (i4 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new i(1, function0);
                i0Var.t0(objU);
            }
            q qVarK = p.k(nVar, false, null, null, null, (Function0) objU, 15);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, qVarK, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3120, 16);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.s(nVar, 16.0f));
            m0Var2 = m0Var;
            k(m0Var2, new androidx.compose.ui.unit.g(140.0f), null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, (i4 & 14) | 3120, 52);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(m0Var2, function0, i2, 13);
        }
    }

    public static final void m(int i2, int i3, m mVar, q qVar) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1338283689);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        }
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            q qVarG = n2.g(n2.e(qVar, 1.0f), 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(p.d(qVarG, androidx.compose.ui.graphics.a0.c(0.05f, wVar.O1(), 14), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.p(i2, i3, 3, qVar);
        }
    }

    public static final void n(Function0 function0, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1634156810);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            m0 m0VarF = in.swiggy.android.widget.grid.meals.view.di.a.f(0.5f, 1200, com.google.android.gms.dynamite.f.b0(i0Var).r0(), i0Var);
            q qVarD = p.d(n2.f3607c, com.google.android.gms.dynamite.f.b0(i0Var).r0(), androidx.compose.ui.graphics.i0.b);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            l(m0VarF, function0, i0Var, (i3 << 3) & 112);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.g(nVar, 24.0f));
            j(m0VarF, i0Var, 0);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 24.0f));
            h(m0VarF, i0Var, 0);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 24.0f));
            i(m0VarF, i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamart.discovery.landing.compose.screen.m0(function0, i2, 2);
        }
    }
}
