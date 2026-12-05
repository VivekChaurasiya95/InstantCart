package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.renderer.compose.view.u;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class k {
    public static final void a(in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h hVar, Function0 function0, Function1 function1, q qVar, m mVar, int i2) {
        q qVar2;
        in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h hVar2 = hVar;
        hVar2.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1594639285);
        int i3 = i2 | (i0Var.i(hVar2) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | 3072;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.e eVar = (in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.e) FlowExtKt.collectAsStateWithLifecycle(hVar2.f33480m, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
            in.swiggy.android.compose.instamart.error.j jVar = (in.swiggy.android.compose.instamart.error.j) FlowExtKt.collectAsStateWithLifecycle(((in.swiggy.android.compose.instamart.error.b) hVar2.o.getF87262a()).f33145d, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
            in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) ((in.swiggy.android.viewmodelfactoryutils.error.j) hVar2.n.getF87262a()).r.getF87262a();
            boolean zI = i0Var.i(hVar2);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zI || objU == w0Var) {
                GiftCardOrdersScreenKt$GiftCardOrdersScreen$1$1 giftCardOrdersScreenKt$GiftCardOrdersScreen$1$1 = new GiftCardOrdersScreenKt$GiftCardOrdersScreen$1$1(1, hVar2, in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h.class, "onErrorAction", "onErrorAction(Lin/swiggy/android/compose/instamart/error/InstamartErrorAction;)V", 0);
                i0Var.t0(giftCardOrdersScreenKt$GiftCardOrdersScreen$1$1);
                objU = giftCardOrdersScreenKt$GiftCardOrdersScreen$1$1;
            }
            Function1 function2 = (Function1) ((kotlin.reflect.f) objU);
            boolean zI2 = i0Var.i(hVar2);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                GiftCardOrdersScreenKt$GiftCardOrdersScreen$2$1 giftCardOrdersScreenKt$GiftCardOrdersScreen$2$1 = new GiftCardOrdersScreenKt$GiftCardOrdersScreen$2$1(0, hVar2, in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h.class, "fetchNextPageIfNeeded", "fetchNextPageIfNeeded()V", 0);
                i0Var.t0(giftCardOrdersScreenKt$GiftCardOrdersScreen$2$1);
                objU2 = giftCardOrdersScreenKt$GiftCardOrdersScreen$2$1;
            }
            Function0 function3 = (Function0) ((kotlin.reflect.f) objU2);
            boolean zI3 = i0Var.i(hVar2);
            Object objU3 = i0Var.U();
            if (zI3 || objU3 == w0Var) {
                GiftCardOrdersScreenKt$GiftCardOrdersScreen$3$1 giftCardOrdersScreenKt$GiftCardOrdersScreen$3$1 = new GiftCardOrdersScreenKt$GiftCardOrdersScreen$3$1(1, hVar2, in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h.class, "shareGiftCard", "shareGiftCard(Lin/swiggy/android/compose/instamart/giftcard/orders/data/OrderAction;)V", 0);
                i0Var.t0(giftCardOrdersScreenKt$GiftCardOrdersScreen$3$1);
                objU3 = giftCardOrdersScreenKt$GiftCardOrdersScreen$3$1;
            }
            b(eVar, function0, function1, jVar, aVar, function2, function3, (Function1) ((kotlin.reflect.f) objU3), hVar2.f33474g, i0Var, (i3 & 1008) | 805306368);
            i0Var = i0Var;
            qVar2 = n.b;
        } else {
            hVar2 = hVar2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(hVar2, function0, function1, qVar2, i2, 6);
        }
    }

    public static final void b(in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.e eVar, Function0 function0, Function1 function1, in.swiggy.android.compose.instamart.error.j jVar, in.swiggy.android.dls.imageloading.a aVar, Function1 function2, Function0 function3, Function1 function4, t tVar, m mVar, int i2) {
        int i3;
        Function0 function5;
        Function1 function6;
        Function0 function7;
        Function1 function8;
        t tVar2;
        eVar.getClass();
        function0.getClass();
        function1.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-312766290);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(eVar) : i0Var.i(eVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function5 = function0;
            i3 |= i0Var.i(function5) ? 32 : 16;
        } else {
            function5 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? i0Var.g(jVar) : i0Var.i(jVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            function6 = function2;
            i3 |= i0Var.i(function6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            function6 = function2;
        }
        if ((1572864 & i2) == 0) {
            function7 = function3;
            i3 |= i0Var.i(function7) ? 1048576 : 524288;
        } else {
            function7 = function3;
        }
        if ((12582912 & i2) == 0) {
            function8 = function4;
            i3 |= i0Var.i(function8) ? 8388608 : 4194304;
        } else {
            function8 = function4;
        }
        if ((100663296 & i2) == 0) {
            tVar2 = tVar;
            i3 |= i0Var.i(tVar2) ? 67108864 : 33554432;
        } else {
            tVar2 = tVar;
        }
        if ((805306368 & i2) == 0) {
            i3 |= i0Var.g(n.b) ? 536870912 : 268435456;
        }
        if (i0Var.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-865148647, new f(eVar, function5, jVar, aVar, function6, function1, function7, function8, tVar2), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(eVar, function0, function1, jVar, aVar, function2, function3, function4, tVar, i2);
        }
    }

    public static final void c(q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1678790067);
        int i3 = i2 | 6;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            q qVarL = androidx.compose.foundation.layout.k.l(n2.f3607c, 16.0f, 4.0f);
            a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(16.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            i0Var.j0(313203786);
            for (int i4 = 0; i4 < 2; i4++) {
                f(null, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar = n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 3);
        }
    }

    public static final void d(in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a aVar, d0 d0Var, Function1 function1, Function0 function0, Function1 function2, t tVar, q qVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1088953194);
        int i3 = i2 | (i0Var.i(aVar) ? 4 : 2) | (i0Var.g(d0Var) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function0) ? 2048 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(tVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | 1572864;
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            h1 h1VarW = androidx.compose.runtime.t.w(aVar, i0Var);
            int i4 = i3 & 112;
            boolean zG = (i4 == 32) | i0Var.g(h1VarW) | ((i3 & 7168) == 2048);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new GiftCardOrdersScreenKt$OrdersList$1$1(d0Var, function0, h1VarW, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, d0Var, (Function2) objU);
            k0 k0Var = n2.f3607c;
            c2 c2Var = new c2(16.0f, 12.0f, 16.0f, 40.0f);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(16.0f, true, new c0(false));
            boolean zI = i0Var.i(aVar) | ((i3 & 896) == 256) | ((i3 & 57344) == 16384) | i0Var.i(tVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.animation.core.a(aVar, function1, function2, tVar);
                i0Var.t0(objU2);
            }
            s.a(k0Var, d0Var, c2Var, hVar, null, null, false, null, (Function1) objU2, i0Var, i4 | 24576, 488);
            qVar2 = n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(aVar, d0Var, function1, function0, function2, tVar, qVar2, i2);
        }
    }

    public static final void e(float f2, Float f3, androidx.compose.ui.unit.g gVar, q qVar, m mVar, int i2, int i3) {
        int i4;
        int i5;
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1544395554);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i2 | 48;
        } else if ((i2 & 48) == 0) {
            i4 = (i0Var.g(f3) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(gVar) ? 256 : 128;
        }
        int i8 = i3 & 8;
        if (i8 != 0) {
            i5 = i4 | 3072;
        } else {
            i5 = i4 | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        }
        if (i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            if (i6 != 0) {
                f3 = null;
            }
            if (i7 != 0) {
                gVar = null;
            }
            q qVarE = n.b;
            q qVar3 = i8 != 0 ? qVarE : qVar;
            if (gVar != null) {
                qVarE = n2.s(qVarE, gVar.f8729a);
            } else if (f3 != null) {
                qVarE = n2.e(qVarE, f3.floatValue());
            }
            q qVarG = n2.g(qVar3.then(qVarE), f2);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            r.a(p.d(qVarG, wVar.r0(), androidx.compose.foundation.shape.g.b(8.0f)), i0Var, 0);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        Float f4 = f3;
        androidx.compose.ui.unit.g gVar2 = gVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(f2, f4, gVar2, qVar2, i2, i3);
        }
    }

    public static final void f(q qVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-911157985);
        int i3 = i2 | 6;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            qVar2 = n.b;
            q qVarE = n2.e(qVar2, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarK = androidx.compose.foundation.layout.k.k(p.d(qVarE, wVar.Q1(), androidx.compose.foundation.shape.g.b(16.0f)), 16.0f);
            a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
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
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            e(20.0f, Float.valueOf(0.45f), null, com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function5, 1.0f, true), i0Var, 54, 4);
            e(64.0f, null, new androidx.compose.ui.unit.g(100.0f), null, i0Var, 390, 10);
            i0Var.s(true);
            e(16.0f, Float.valueOf(1.0f), null, null, i0Var, 54, 12);
            e(16.0f, Float.valueOf(0.8f), null, null, i0Var, 54, 12);
            e(44.0f, Float.valueOf(0.6f), null, null, i0Var, 54, 12);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar2, i2, 2);
        }
    }

    public static final void g(String str, Function0 function0, q qVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2138018594);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarL = androidx.compose.foundation.layout.k.l(p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f, 12.0f);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_16dp);
                in.swiggy.android.feature.egregiouscart.d.b = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.compose.instamart.giftcard.orders.d.gift_card_orders_back), p.k(nVar, false, null, null, null, function0, 15), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3072, 16);
            x.g(str, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 3504, 0, 8176);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(str, function0, qVar2, i2, 0);
        }
    }

    public static final void h(float f2, int i2, m mVar, q qVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(443926333);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            n nVar = n.b;
            q qVarG = n2.g(n2.e(nVar, 1.0f), 8.0f);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new u(f2, 1);
                i0Var.t0(objU);
            }
            r.a(androidx.compose.ui.draw.h.a(qVarG, (Function1) objU), i0Var, 0);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(f2, qVar, i2, 0);
        }
    }
}
