package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.feature.restaurant.model.l;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final void a(q qVar, l lVar, m mVar, int i2) {
        int i3;
        int i4;
        lVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-641316591);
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
            n nVar = n.b;
            q qVarS = n2.s(nVar, 82.0f);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            q qVarC = p.c(k.o(qVarS, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 5), new m0(0, 0L, 9187343241974906880L, null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor("#00F0F0F5"))), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor("#F0F0F5"))), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor("#00F0F0F5"))))), null, 6);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarC);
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
            i4 = 1;
            x.f(lVar.b(), TextStyle.BUTTON5, TextColor.TEXT_COLOR_HIGH_EMPHASIS, f0.g(nVar, "benefit_details_category_name"), 0, null, 0, false, null, false, i0Var, 3504, 1008);
            i0Var.s(true);
            x.f(lVar.a(), TextStyle.BODY3_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, f0.g(nVar, "benefit_details_benefit_name"), 0, null, 0, false, null, false, i0Var, 3504, 1008);
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(qVar, lVar, i2, i4);
        }
    }

    public static final void b(q qVar, l lVar, m mVar, int i2) {
        l lVar2;
        i0 i0Var;
        int i3;
        q qVar2;
        Object benefitTrackerItemKt$BenefitTrackerItem$1$1;
        lVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1589390150);
        int i4 = i2 | 6 | (i0Var2.i(lVar) ? 32 : 16);
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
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
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU4;
            Unit unit = Unit.f87273a;
            boolean zI = i0Var2.i(lVar) | i0Var2.i(d0Var) | i0Var2.i(bVar) | i0Var2.i(bVar2);
            Object objU5 = i0Var2.U();
            if (zI || objU5 == w0Var) {
                benefitTrackerItemKt$BenefitTrackerItem$1$1 = new BenefitTrackerItemKt$BenefitTrackerItem$1$1(lVar, d0Var, h1Var, bVar, bVar2, null);
                i0Var2.t0(benefitTrackerItemKt$BenefitTrackerItem$1$1);
            } else {
                benefitTrackerItemKt$BenefitTrackerItem$1$1 = objU5;
            }
            androidx.compose.runtime.j.g(i0Var2, unit, (Function2) benefitTrackerItemKt$BenefitTrackerItem$1$1);
            qVar2 = n.b;
            q qVarW = n2.w(n2.e(qVar2, 1.0f), null, 3);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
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
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            q qVarG = f0.g(n2.w(qVar2, null, 3), "tracker_arch_id");
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarG);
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
                objU6 = new a(bVar2, 2);
                i0Var2.t0(objU6);
            }
            Function0 function6 = (Function0) objU6;
            boolean zI3 = i0Var2.i(bVar);
            Object objU7 = i0Var2.U();
            if (zI3 || objU7 == w0Var) {
                objU7 = new a(bVar, 3);
                i0Var2.t0(objU7);
            }
            i0Var = i0Var2;
            c(strF, strE, function6, (Function0) objU7, i0Var, 6);
            q qVarG2 = f0.g(k.o(w.f3660a.a(qVar2, gVar), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 12.0f, 2), "tracker_details_id");
            int i5 = i4 & 112;
            lVar2 = lVar;
            d.d(qVarG2, lVar2, i0Var, i5);
            a(k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 60.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar2, i0Var, i5 | 6);
            i3 = 1;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            lVar2 = lVar;
            i0Var = i0Var2;
            i3 = 1;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(qVar2, lVar2, i2, i3);
        }
    }

    public static final void c(String str, String str2, Function0 function0, Function0 function1, m mVar, int i2) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(408503354);
        int i3 = i2 | (i0Var.g(str) ? 32 : 16) | (i0Var.g(str2) ? 256 : 128) | (i0Var.i(function0) ? 2048 : 1024) | (i0Var.i(function1) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Resources resources = ((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.margin_4dp);
            q qVarG = f0.g(w.f3660a.a(androidx.compose.foundation.layout.c.a(1.0f, k.o(n2.s(n.b, 90.0f), 5.0f, 10.0f, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), true), androidx.compose.ui.b.b), "tracker_arch");
            boolean zE = ((i3 & 7168) == 2048) | ((i3 & 112) == 32) | i0Var.e(dimensionPixelSize) | ((i3 & 896) == 256) | ((57344 & i3) == 16384) | i0Var.i(resources);
            Object objU = i0Var.U();
            if (zE || objU == androidx.compose.runtime.l.f6605a) {
                objU = new g(dimensionPixelSize, str, str2, function1, function0, resources);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.itemPass.a(i2, 1, str, str2, function0, function1);
        }
    }
}
