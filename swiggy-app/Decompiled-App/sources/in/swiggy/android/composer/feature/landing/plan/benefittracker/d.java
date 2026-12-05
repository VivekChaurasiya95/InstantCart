package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import android.graphics.Color;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.feature.restaurant.model.l;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final void a(q qVar, l lVar, m mVar, int i2) {
        int i3;
        lVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-494989871);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(lVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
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
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            x.f(lVar.b(), TextStyle.BUTTON5, TextColor.TEXT_COLOR_HIGH_EMPHASIS, f0.g(new b1(eVar), "benefit_details_horizontal_category"), 0, null, 0, false, null, false, i0Var, 432, 1008);
            x.f(lVar.a(), TextStyle.BODY3_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, f0.g(new b1(eVar), "benefit_details_horizontal_benefit_name"), 0, null, 0, false, null, false, i0Var, 432, 1008);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(qVar, lVar, i2, 0);
        }
    }

    public static final void b(in.swiggy.android.tejas.feature.restaurant.model.k kVar, m mVar, int i2) {
        kVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-439060655);
        int i3 = (i0Var.i(kVar) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1595564026, new f(kVar, kVar.b(), i4), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(kVar, i2, 14);
        }
    }

    public static final void c(q qVar, l lVar, m mVar, int i2) {
        l lVar2;
        i0 i0Var;
        q qVar2;
        Object benefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1;
        lVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1740843770);
        int i3 = i2 | 6 | (i0Var2.i(lVar) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                i0Var2.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(((Number) h1Var.getValue()).floatValue());
                i0Var2.t0(objU2);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(((Number) h1Var.getValue()).floatValue());
                i0Var2.t0(objU3);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU3;
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU4);
            }
            d0 d0Var = (d0) objU4;
            Unit unit = Unit.f87273a;
            boolean zI = i0Var2.i(lVar) | i0Var2.i(d0Var) | i0Var2.i(bVar) | i0Var2.i(bVar2);
            Object objU5 = i0Var2.U();
            if (zI || objU5 == w0Var) {
                benefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1 = new BenefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1(lVar, d0Var, h1Var, bVar, bVar2, null);
                i0Var2.t0(benefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1);
            } else {
                benefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1 = objU5;
            }
            androidx.compose.runtime.j.g(i0Var2, unit, (Function2) benefitTrackerItemHorizontalKt$BenefitTrackerItemHorizontal$1$1);
            qVar2 = n.b;
            q qVarW = n2.w(n2.e(qVar2, 1.0f), null, 3);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarW);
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
            q qVarW2 = n2.w(qVar2, null, 3);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarW2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            String strF = lVar.f();
            String strE = lVar.e();
            boolean zI2 = i0Var2.i(bVar2);
            Object objU6 = i0Var2.U();
            if (zI2 || objU6 == w0Var) {
                objU6 = new a(bVar2, 0);
                i0Var2.t0(objU6);
            }
            Function0 function6 = (Function0) objU6;
            boolean zI3 = i0Var2.i(bVar);
            Object objU7 = i0Var2.U();
            if (zI3 || objU7 == w0Var) {
                objU7 = new a(bVar, 1);
                i0Var2.t0(objU7);
            }
            i0Var = i0Var2;
            e.c(strF, strE, function6, (Function0) objU7, i0Var, 6);
            q qVarO = k.o(w.f3660a.a(qVar2, gVar), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 2.0f, 2);
            int i4 = i3 & 112;
            lVar2 = lVar;
            d(qVarO, lVar2, i0Var, i4);
            i0Var.s(true);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            a(k.o(qVar2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 6), lVar2, i0Var, i4);
            i0Var.s(true);
        } else {
            lVar2 = lVar;
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(qVar2, lVar2, i2, 0);
        }
    }

    public static final void d(q qVar, l lVar, m mVar, int i2) {
        int i3;
        lVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1004977030);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(lVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i2 i2VarA = g2.a(k.f3589e, androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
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
            n nVar = n.b;
            q qVarG = f0.g(nVar, "tracker_benefit_count_remaining");
            String strValueOf = String.valueOf(lVar.c());
            i0Var.j0(1076531830);
            z2 z2Var = l0.f44793a;
            g0 g0Var = (g0) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.text.b1 b1Var = g0Var.t;
            String strF = lVar.f();
            androidx.compose.ui.graphics.a0 a0Var = null;
            if (strF != null && strF.length() != 0 && in.swiggy.android.composer.common.e.a(strF)) {
                a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(strF)));
            }
            in.swiggy.android.commons.utils.c.p(strValueOf, qVarG, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.b1.b(b1Var, a0Var != null ? a0Var.f7017a : androidx.compose.ui.graphics.a0.f7011g, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var, 48, 0, 196604);
            q qVarG2 = f0.g(nVar, "tracker_total_benefit_count");
            String str = RemoteSettings.FORWARD_SLASH_STRING + lVar.d() + " left";
            i0Var.j0(1076531830);
            g0 g0Var2 = (g0) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.text.b1 b1Var2 = g0Var2.r;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            in.swiggy.android.commons.utils.c.p(str, qVarG2, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.b1.b(b1Var2, wVar.f(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var, 48, 0, 196604);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(qVar, lVar, i2, 2);
        }
    }
}
