package in.swiggy.android.compose.search.screen;

import android.view.View;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.h0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.u1;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.jc;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.compose.search.core.z0;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f37334a = i0.c(4294375161L);
    public static final float b = 28.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f37335c = 48.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f37336d = 11.25f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f37337e = 52.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f37338f = 36.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f37339g = 16.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f37340h = 16.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f37341i = 50.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f37342j = 5.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f37343k = 2.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f37344l = -4.0f;

    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    public static final void a(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1927461960);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            androidx.compose.ui.r rVar = (androidx.compose.ui.r) ((kotlinx.coroutines.d0) objU).getCoroutineContext().get(androidx.compose.ui.b.p);
            h0 h0VarB = null;
            if (((Boolean) i0Var.k(u1.f8147a)).booleanValue()) {
                i0Var.j0(1601721734);
                i0Var.s(false);
            } else {
                if (Intrinsics.c(rVar != null ? Float.valueOf(rVar.u()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    i0Var.j0(1601721734);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1601770962);
                    androidx.compose.animation.core.i0 i0VarH = androidx.compose.animation.core.u1.h("Search bar pending shimmer", i0Var, 0);
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new androidx.compose.animation.core.x(24);
                        i0Var.t0(objU2);
                    }
                    h0VarB = androidx.compose.animation.core.u1.b(i0VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, (androidx.compose.animation.core.w) objU2, 2), RepeatMode.Restart), "Search bar pending shimmer progress", i0Var, 29112, 0);
                    i0Var.s(false);
                }
            }
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.compose.search.result.overlays.x(8);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.semantics.r.a(qVar, (Function1) objU3), f37334a, i0.b);
            boolean zG = i0Var.g(h0VarB);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new in.swiggy.address.requestAddress.ui.d(h0VarB, 5);
                i0Var.t0(objU4);
            }
            Function0 function0 = (Function0) objU4;
            long j2 = androidx.compose.ui.graphics.a0.f7009e;
            qVarD.getClass();
            function0.getClass();
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.h.b(i0.h(qVarD, new le(14)), new jc(j2, function0, i4)), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 5);
        }
    }

    public static final void b(final z0 z0Var, final in.swiggy.android.search.query.compose.q qVar, final androidx.compose.ui.focus.r rVar, final Function1 function1, final Function0 function0, final Function1 function2, final in.swiggy.android.compose.search.result.overlays.o oVar, final Function0 function3, final Function0 function4, final in.swiggy.android.compose.search.result.veg.f fVar, final Function0 function5, final Function1 function6, final Function0 function7, final boolean z, final boolean z2, final boolean z3, final boolean z4, final androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        androidx.compose.runtime.i0 i0Var;
        String str;
        in.swiggy.android.search.query.compose.q qVarA;
        boolean z5;
        z0Var.getClass();
        qVar.getClass();
        rVar.getClass();
        function1.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1326066840);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(z0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.g(rVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.i(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var2.i(function0) ? 16384 : 8192;
        }
        int i6 = i2 & 196608;
        int i7 = Streams.DEFAULT_BUFFER_SIZE;
        if (i6 == 0) {
            i4 |= i0Var2.i(function2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var2.g(oVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var2.i(function3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= i0Var2.i(function4) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var2.g(fVar) ? 536870912 : 268435456;
        }
        int i8 = i4;
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.i(function5) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.i(function6) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.i(function7) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.h(z) ? 2048 : 1024;
        }
        int i9 = i5 | (i0Var2.h(z2) ? 16384 : 8192);
        if (i0Var2.h(z3)) {
            i7 = 131072;
        }
        int i10 = i9 | i7 | (i0Var2.h(z4) ? 1048576 : 524288);
        if (i0Var2.Z(i8 & 1, ((i8 & 306783379) == 306783378 && (i10 & 4793491) == 4793490) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) != 0 && !i0Var2.F()) {
                i0Var2.c0();
            }
            i0Var2.t();
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.search.a.search_back);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.search.a.search_input_hint);
            if (StringsKt.T(qVar.f63471a)) {
                str = strA;
                qVarA = in.swiggy.android.search.query.compose.q.a(qVar, strA2, false, 0L, 30);
            } else {
                str = strA;
                qVarA = qVar;
            }
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new g();
                i0Var2.t0(objU);
            }
            final g gVar = (g) objU;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function0, i0Var2);
            boolean zG = i0Var2.g(view);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new in.swiggy.android.compose.search.result.veg.a(view, h1VarW2, h1VarW, 1);
                i0Var2.t0(objU2);
            }
            Function0 function8 = (Function0) objU2;
            boolean zG2 = i0Var2.g(view);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.commonapp.search.compose.result.r(23, view, h1VarW);
                i0Var2.t0(objU3);
            }
            Function0 function9 = (Function0) objU3;
            final int i11 = 1;
            androidx.compose.ui.q qVarM = z2.m(androidx.compose.ui.input.pointer.f0.b(j1.b(in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar2, 1.0f), "search_header"), new Function1() { // from class: in.swiggy.android.compose.search.screen.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i12 = i11;
                    g gVar2 = gVar;
                    androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                    switch (i12) {
                        case 0:
                            c0Var.getClass();
                            gVar2.b = com.facebook.internal.x.O(c0Var).G(c0Var, true);
                            break;
                        default:
                            c0Var.getClass();
                            gVar2.f37332a = c0Var;
                            break;
                    }
                    return Unit.f87273a;
                }
            }), gVar, function0, new f0(gVar, function0)));
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function10 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function10);
            } else {
                i0Var2.w0();
            }
            Function2 function11 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function12);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function13 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function13);
            Function1 function14 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function14);
            Function2 function15 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function15);
            float f2 = f37339g;
            float f3 = b;
            float f4 = f3 + f2;
            float f5 = ((!fVar.f37198f || fVar.f37194a) ? 58.0f : f37341i) + f4 + f37342j;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), f5);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
            String str2 = str;
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarG);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function10);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function11);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function12);
            androidx.activity.a.u(iHashCode2, i0Var2, function13, i0Var2, function14);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function15);
            androidx.compose.ui.q qVarG2 = n2.g(n2.e(nVar, 1.0f), f3);
            androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarG2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function10);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD3, function11);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function12);
            androidx.activity.a.u(iHashCode3, i0Var2, function13, i0Var2, function14);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function15);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "header_box"), f37337e, f37336d, f37338f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            final int i12 = 0;
            androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.b, false);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function10);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD4, function11);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function12);
            androidx.activity.a.u(iHashCode4, i0Var2, function13, i0Var2, function14);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function15);
            in.swiggy.android.compose.search.result.overlays.l.c(oVar, function3, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.search.a.search_select_category), function4, null, null, i0Var2, ((i8 >> 18) & 126) | ((i8 >> 15) & 7168));
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "search_query_layout");
            float f6 = f37340h;
            int i13 = i10 << 3;
            in.swiggy.android.compose.search.result.veg.d.a(fVar, function5, function6, function7, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, 1, androidx.compose.foundation.layout.k.o(qVarJ, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10)), androidx.compose.runtime.internal.g.d(-1302693860, new in.swiggy.address.searchLocation.ui.common.e(z0Var, qVarA, gVar, function2, rVar, function1, z4, z2, z3), i0Var), i0Var, ((i8 >> 27) & 14) | 196608 | (i13 & 112) | (i13 & 896) | (i13 & 7168));
            androidx.compose.ui.q qVarO2 = n2.o(n1.g(nVar, f37343k, f37344l), f37335c);
            boolean zI = i0Var.i(gVar);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var) {
                objU4 = new Function1() { // from class: in.swiggy.android.compose.search.screen.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i14 = i12;
                        g gVar3 = gVar;
                        androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                        switch (i14) {
                            case 0:
                                c0Var.getClass();
                                gVar3.b = com.facebook.internal.x.O(c0Var).G(c0Var, true);
                                break;
                            default:
                                c0Var.getClass();
                                gVar3.f37332a = c0Var;
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarB = j1.b(qVarO2, (Function1) objU4);
            boolean zG3 = i0Var.g(function8);
            Object objU5 = i0Var.U();
            if (zG3 || objU5 == w0Var) {
                objU5 = new b0(1, function8);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.input.pointer.f0.a(qVarB, function8, (PointerInputEventHandler) objU5);
            boolean zG4 = i0Var.g(str2) | i0Var.g(function9);
            Object objU6 = i0Var.U();
            if (zG4 || objU6 == w0Var) {
                objU6 = new l0(12, str2, function9);
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarA2, (Function1) objU6), "back_icon");
            androidx.compose.ui.layout.z0 z0VarD5 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarJ2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function10);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD5, function11);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function12);
            androidx.activity.a.u(iHashCode5, i0Var, function13, i0Var, function14);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function15);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, com.google.android.gms.ads.y.j(nVar, 0.6f), IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var, 3504, 16);
            i0Var.s(true);
            if (z) {
                i0Var.j0(-896777562);
                z5 = false;
                com.facebook.internal.x.g("C", TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_BLUE_YONDER_700, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, true, null, false, null, null, null, i0Var, 12583350, 0, 8048);
            } else {
                z5 = false;
                i0Var.j0(-908420170);
            }
            i0Var.s(z5);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.screen.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    g0.b(z0Var, qVar, rVar, function1, function0, function2, oVar, function3, function4, fVar, function5, function6, function7, z, z2, z3, z4, qVar2, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }
}
