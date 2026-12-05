package in.swiggy.android.widget.loud.offer.compose;

import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.swiggy.assure.v1.x0;
import in.swiggy.address.formV2.ui.buildingPhoto.f;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.header_widget.c;
import in.swiggy.android.widget.compose.kit.e;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.android.widget.loud.offer.compose.kit.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final void a(d dVar, Function0 function0, m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1794464006);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(dVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(dVar.f74837h, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            List listJ = a0.j(dVar.f74835f, ((in.swiggy.android.widget.loud.offer.compose.kit.b) y2VarCollectAsStateWithLifecycle.getValue()).b);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
            k0 k0Var = n2.f3607c;
            k kVar = new k(0);
            boolean zI = i0Var.i(view) | ((i4 & 112) == 32);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zI || objU == w0Var) {
                objU = new f(17, view, function0);
                i0Var.t0(objU);
            }
            q qVarE = e.e(k0Var, kVar, (Function0) objU);
            boolean zG = i0Var.g(strB0);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new c(strB0, 21);
                i0Var.t0(objU2);
            }
            q qVarB = r.b(qVarE, true, (Function1) objU2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarB);
            g.N0.getClass();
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
            q qVarO = androidx.compose.foundation.layout.k.o(k0Var, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarO);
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
            b(dVar.f74836g, i0Var, 0);
            n nVar = n.b;
            n1.a(i0Var, n2.s(nVar, 8.0f));
            r1 r1Var = new r1(1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = j.d(i0Var, r1Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            String str = dVar.f74835f;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BLACK;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new b0(26);
                i0Var.t0(objU3);
            }
            x.g(str, textStyleV2, textColor, r.a(nVar, (Function1) objU3), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            if (StringsKt.T(((in.swiggy.android.widget.loud.offer.compose.kit.b) y2VarCollectAsStateWithLifecycle.getValue()).f74830a)) {
                z = false;
                i0Var.j0(-131358724);
            } else {
                x0.D(i0Var, -127560139, nVar, 2.0f, i0Var);
                String str2 = ((in.swiggy.android.widget.loud.offer.compose.kit.b) y2VarCollectAsStateWithLifecycle.getValue()).f74830a;
                TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                Object objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = new b0(27);
                    i0Var.t0(objU4);
                }
                x.g(str2, textStyleV3, textColor2, r.a(nVar, (Function1) objU4), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                z = false;
            }
            i0Var.s(z);
            a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(dVar, function0, i2, 28);
        }
    }

    public static final void b(String str, m mVar, int i2) {
        y1 y1VarW;
        in.swiggy.android.composer.feature.appUpdate.a aVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1892786315);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b.ic_loud_offer_fallback, i0Var, 0);
            boolean zT = StringsKt.T(str);
            n nVar = n.b;
            if (zT) {
                i0Var.j0(628657126);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                p.a(cVarA0, null, n2.o(nVar, 34.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.I(), 5), i0Var, 440, 56);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    aVar = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 20);
                }
            } else {
                i0Var.j0(624106605);
                i0Var.s(false);
                coil.compose.l.b((kotlin.text.x.x(str, "http://", false) || kotlin.text.x.x(str, "https://", false)) ? str : "https://media-assets.swiggy.com/swiggy/image/upload/".concat(str), null, n2.o(nVar, 34.0f), null, cVarA0, null, null, null, null, o.b, null, i0Var, 33200, 6, 15336);
            }
            y1VarW.f6839d = aVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            aVar = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 21);
            y1VarW.f6839d = aVar;
        }
    }
}
