package in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose;

import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.e0;
import androidx.compose.ui.text.s0;
import com.facebook.internal.x;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.dish.compose.factory.j;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f78317a = com.google.android.gms.dynamite.f.h0(-0.02d);

    public static final void a(c cVar, Function0 function0, q qVar, m mVar, int i2) {
        q qVar2;
        boolean z;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(288589564);
        int i3 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = cVar.f78309c;
            TextColor textColor = cVar.f78313g;
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, a.suggestion_tooltip_v2_action_search);
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            q qVarI = p.i(k.o(qVarE, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 2), lVar, null, false, null, null, function0, 28);
            boolean zG2 = ((i3 & 112) == 32) | ((i3 & 14) == 4) | i0Var.g(strA);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new j(20, cVar, strA, function0);
                i0Var.t0(objU2);
            }
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(r.a(qVarI, (Function1) objU2), "layout_tooltip");
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarB = n1.b();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.h.d(n2.o(qVarB, 16.0f), 45.0f), "rotate_view");
            long j2 = in.swiggy.android.dls.compose.theme.a.g0;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.foundation.layout.r.a(p.d(qVarJ2, j2, u0Var), i0Var, 0);
            q qVarE2 = n2.e(nVar, 1.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO = k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            q qVarD2 = p.d(androidx.compose.ui.draw.n.a(qVarO, androidx.compose.foundation.shape.g.b(12.0f)), j2, u0Var);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarK = k.k(qVarD2, 16.0f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            float fS0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).s0();
            long jE = androidx.compose.ui.text.android.k.e(cVar.f78312f, i0Var);
            long jE2 = androidx.compose.ui.text.android.k.e(textColor, i0Var);
            b1 b1VarF = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_REGULAR, i0Var);
            b1 b1VarF2 = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_BOLD, i0Var);
            b1 b1VarF3 = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_MEDIUM, i0Var);
            s0 s0Var = b1VarF.f8379a;
            long j3 = s0Var.b;
            com.google.android.gms.dynamite.f.M(j3);
            long jB = com.google.android.gms.internal.ads.a.b(fS0, j3, j3 & 1095216660480L);
            long j4 = f78317a;
            s0 s0VarA = s0.a(s0Var, jE, jB, null, null, j4, null, 65404);
            s0 s0Var2 = b1VarF2.f8379a;
            long j5 = s0Var2.b;
            com.google.android.gms.dynamite.f.M(j5);
            s0 s0VarA2 = s0.a(s0Var2, jE, com.google.android.gms.internal.ads.a.b(fS0, j5, j5 & 1095216660480L), null, null, j4, null, 65404);
            s0 s0Var3 = b1VarF3.f8379a;
            long j6 = s0Var3.b;
            com.google.android.gms.dynamite.f.M(j6);
            s0 s0VarA3 = s0.a(s0Var3, jE2, com.google.android.gms.internal.ads.a.b(fS0, j6, j6 & 1095216660480L), null, null, j4, null, 65404);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            for (b bVar : cVar.f78310d) {
                int i4 = dVar.i(bVar.b ? s0VarA2 : s0VarA);
                try {
                    dVar.c(bVar.f78308a);
                    dVar.f(i4);
                } catch (Throwable th) {
                    dVar.f(i4);
                    throw th;
                }
            }
            int i5 = dVar.i(s0VarA3);
            try {
                dVar.c("  ");
                dVar.c(cVar.f78311e);
                dVar.c(" ");
                dVar.f(i5);
                int i6 = dVar.i(s0VarA);
                try {
                    dVar.c(" ");
                    dVar.f(i6);
                    d1.a(dVar, "suggestion_tooltip_v2_chevron", "�");
                    androidx.compose.ui.text.h hVarJ = dVar.j();
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                    TextColor textColor2 = cVar.f78312f;
                    float fS1 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).s0();
                    long jF0 = com.google.android.gms.dynamite.f.F0(4294967296L, 6.0f / fS1);
                    long jF1 = com.google.android.gms.dynamite.f.F0(4294967296L, 10.0f / fS1);
                    long jE3 = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                    boolean zD = i0Var.d(fS1) | i0Var.e(textColor.ordinal()) | i0Var.f(jE3);
                    Object objU3 = i0Var.U();
                    if (zD || objU3 == w0Var) {
                        z = true;
                        objU3 = o0.b(new Pair("suggestion_tooltip_v2_chevron", new androidx.compose.foundation.text.b1(new e0(7, jF0, jF1), new androidx.compose.runtime.internal.f(new in.swiggy.android.compose.screen.host.composable.c(jE3, 2), true, 831992541))));
                        i0Var.t0(objU3);
                    } else {
                        z = true;
                    }
                    Map map = (Map) objU3;
                    q qVarE3 = n2.e(nVar, 1.0f);
                    Object objU4 = i0Var.U();
                    if (objU4 == w0Var) {
                        objU4 = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(5);
                        i0Var.t0(objU4);
                    }
                    boolean z2 = z;
                    x.d(in.swiggy.android.widget.compose.kit.e.j(r.a(qVarE3, (Function1) objU4), EntityTileTextContainer.TITLE), hVarJ, textStyleV2, textColor2, 0, null, 0, true, null, map, false, i0Var, 12583296, 1392);
                    i0Var.s(z2);
                    i0Var.s(z2);
                    qVar2 = nVar;
                } catch (Throwable th2) {
                    dVar.f(i6);
                    throw th2;
                }
            } catch (Throwable th3) {
                dVar.f(i5);
                throw th3;
            }
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(cVar, function0, qVar2, i2, 25);
        }
    }
}
