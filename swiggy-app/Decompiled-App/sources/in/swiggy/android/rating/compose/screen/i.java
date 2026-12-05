package in.swiggy.android.rating.compose.screen;

import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.composer.common.u;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.f0;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f62407a = i0.b(220079130);
    public static final float b = 16.0f;

    public static final void a(List list, boolean z, Function0 function0, d0 d0Var, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1227029994);
        int i3 = i2 | (i0Var.i(list) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.g(d0Var) ? Barcode.FORMAT_PDF417 : 1024) | 24576;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            k0 k0Var = n2.f3607c;
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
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
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, function6, 1.0f, true);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
            c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b, 7);
            boolean zI = i0Var.i(list);
            Object objU = i0Var.U();
            int i4 = 3;
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new u(list, i4);
                i0Var.t0(objU);
            }
            s.a(qVarM, d0Var, c2VarC, null, null, null, false, null, (Function1) objU, i0Var, ((i3 >> 6) & 112) | 390, 504);
            r.a(androidx.compose.foundation.p.c(n2.g(n2.e(w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), 1.0f), 32.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j), new androidx.compose.ui.graphics.a0(f62407a)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            i0Var.s(true);
            e((i3 >> 3) & 126, i0Var, null, function0, z);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(list, z, function0, d0Var, qVar2, i2, 7);
        }
    }

    public static final void b(h0 h0Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2122219792);
        int i3 = (i0Var.g(h0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            p0 p0Var = h0Var.f69889a;
            f0 f0Var = h0Var.t;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            q qVarThen = androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue()) instanceof in.swiggy.android.widget.rating.header.compose.kit.a ? b : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13).then(in.swiggy.android.widget.compose.kit.d0.a(h0Var, null, null, 7));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            in.swiggy.android.widget.compose.kit.c2 c2Var = (in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue();
            if (c2Var instanceof in.swiggy.android.widget.rating.header.compose.kit.a) {
                i0Var.j0(2005025548);
                in.swiggy.android.widget.multisizemxn.item.n.b(0, i0Var, null, ((in.swiggy.android.widget.rating.header.compose.kit.a) c2Var).f76567d);
                i0Var.s(false);
            } else if (c2Var instanceof in.swiggy.android.widget.delivery.rating.compose.kit.d) {
                i0Var.j0(2005027936);
                in.swiggy.android.widget.delivery.rating.compose.a.a((in.swiggy.android.widget.delivery.rating.compose.kit.d) c2Var, f0Var, null, i0Var, 0);
                i0Var.s(false);
            } else if (c2Var instanceof in.swiggy.android.widget.rating.item.compose.kit.d) {
                i0Var.j0(2005030812);
                in.swiggy.android.widget.rating.item.compose.b.a((in.swiggy.android.widget.rating.item.compose.kit.d) c2Var, f0Var, null, i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(2005033038);
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(h0Var, i2, 9);
        }
    }

    public static final void c(p pVar, Function0 function0, Function0 function1, q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        q qVar2;
        pVar.getClass();
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1970550919);
        int i3 = i2 | (i0Var2.i(pVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | 3072;
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(pVar.o, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(pVar.q, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(pVar.s, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(pVar.u, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            i0Var = i0Var2;
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var.k(i1.f8067i);
            f2 f2Var = (f2) i0Var.k(i1.q);
            d0 d0VarA = g0.a(0, 0, i0Var, 3);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = t.p("idle");
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zG = i0Var.g(d0VarA);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new RatingScreenKt$rememberLazyListScrollDirection$1$1(d0VarA, h1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, d0VarA, (Function2) objU2);
            String str = (String) h1Var.getValue();
            boolean zG2 = i0Var.g((m) y2VarCollectAsStateWithLifecycle.getValue()) | i0Var.g(d0VarA);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = t.h(new in.swiggy.android.payment.utility.placeorder.e(2, d0VarA, y2VarCollectAsStateWithLifecycle));
                i0Var.t0(objU3);
            }
            com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(145885820, new h(pVar, str, jVar, f2Var, (y2) objU3, function0, y2VarCollectAsStateWithLifecycle2, function1, d0VarA, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle3, y2VarCollectAsStateWithLifecycle4, 0), i0Var), i0Var, 54);
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(pVar, function0, function1, qVar2, i2, 19);
        }
    }

    public static final void d(c cVar, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(326481530);
        int i3 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.layout.z2.m(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), i0.b)), 16.0f, 16.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_close_20dp, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.graphics.q qVar3 = new androidx.compose.ui.graphics.q(wVar2.B(), 5);
            function0.getClass();
            androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.ui.j.a(nVar, t1.a(), new e0(5, function0)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, i0Var, 56, 56);
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            x.g(cVar.f62376a, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            x.g(cVar.b, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(cVar, function0, qVar2, i2, 4);
        }
    }

    public static final void e(int i2, androidx.compose.runtime.m mVar, q qVar, Function0 function0, boolean z) {
        int i3;
        q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1480546992);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.layout.z2.k(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), i0.b)), 16.0f, 16.0f, 16.0f, 24.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
            in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.Legacy, androidx.compose.runtime.internal.g.d(-1063869133, new in.swiggy.android.composer.feature.deliveryInstructions.ui.e(z, function0, i5), i0Var), i0Var, 54, 0);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.selection.g(z, function0, qVar2, i2, 1);
        }
    }
}
