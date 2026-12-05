package in.swiggy.android.feature.chatbubble.v2.ui;

import androidx.compose.animation.graphics.res.e;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import coil.compose.l;
import com.facebook.internal.x;
import in.swiggy.android.commonsFeature.utils.FloatyOrderType;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f47953a = new f(new e(7), false, 1667778604);

    public static final void a(q qVar, p0 p0Var, Function1 function1, m mVar, int i2) {
        q qVar2;
        Function0 function0;
        String strI;
        Function1 function2 = function1;
        p0Var.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1841524795);
        int i3 = i2 | 6 | (i0Var.i(p0Var) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            h1 h1VarD = t.d(p0Var, i0Var, (i3 >> 3) & 14);
            n nVar = n.b;
            q qVarW = n2.w(n2.e(nVar, 1.0f), null, 3);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jR0 = wVar.r0();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarM = k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(qVarW, jR0, u0Var));
            a0 a0VarA = z.a(k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarM);
            g.N0.getClass();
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
            q qVarO = k.o(n2.w(n2.e(nVar, 1.0f), null, 3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                function0 = function3;
                i0Var.l(function0);
            } else {
                function0 = function3;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            q qVarI = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 65.0f, 1, nVar);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6880c;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            l.a("https://media-assets.swiggy.com/android/static-assets/images/chat_bg_illustration.png", "bgIllus", n1.h(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, wVar2.a(qVarI, gVar2)), null, null, null, null, i0Var, 54, 1016);
            int i4 = 256;
            x.g("Active Conversations", TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.COLOR_BACKGROUND_PRIMARY_INVERSE, k.o(wVar2.a(nVar, gVar), 4.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1, null, 2, false, null, false, null, null, null, i0Var, 1597878, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
            q qVarD3 = p.d(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -6.0f, 1, n2.w(n2.e(nVar, 1.0f), null, 3)), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.foundation.shape.g.b(16.0f));
            a0 a0VarA2 = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD4 = j.d(i0Var, qVarD3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
            n1.a(i0Var, n2.g(nVar, 6.0f));
            i0Var.j0(651841266);
            int i5 = 0;
            for (Object obj : (Iterable) h1VarD.getValue()) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.feature.chathead.models.v2.f fVar = (in.swiggy.android.tejas.feature.chathead.models.v2.f) obj;
                in.swiggy.android.tejas.feature.chathead.models.v2.g gVarF = fVar.f();
                if ((gVarF == null || (strI = gVarF.getText()) == null) && (strI = fVar.i()) == null) {
                    strI = "";
                }
                String strE = fVar.e();
                if (strE == null) {
                    strE = "";
                }
                String strB = fVar.b();
                if (strB == null) {
                    strB = "https://media-assets.swiggy.com/android/static-assets/images/dechaticon.png";
                }
                Integer numJ = fVar.j();
                int iIntValue = numJ != null ? numJ.intValue() : 0;
                boolean z = i5 != ((List) h1VarD.getValue()).size() - 1;
                int i7 = in.swiggy.android.feature.chatbubble.v2.util.b.f47960d;
                String strH = fVar.h();
                if (strH == null) {
                    strH = "";
                }
                FloatyOrderType floatyOrderTypeB = in.swiggy.android.feature.chatbubble.v2.util.b.b(strH);
                boolean zI = ((i3 & 896) == i4) | i0Var.i(fVar);
                Object objU = i0Var.U();
                if (zI || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.dash.tracking.cards.viewmodels.l(27, function1, fVar);
                    i0Var.t0(objU);
                }
                i0 i0Var2 = i0Var;
                c.b(strI, strE, strB, iIntValue, z, null, floatyOrderTypeB, (Function0) objU, i0Var2, 0);
                i0Var = i0Var2;
                i5 = i6;
                i4 = 256;
            }
            function2 = function1;
            i0Var.s(false);
            i0Var.s(true);
            n1.a(i0Var, p.d(n2.g(nVar, 24.0f), androidx.compose.ui.graphics.a0.f7012h, u0Var));
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(qVar2, p0Var, function2, i2, 27);
        }
    }
}
