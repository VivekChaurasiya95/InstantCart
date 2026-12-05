package in.swiggy.android.compose.screen.host;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f35161a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(17), false, -129171355);
    public static final androidx.compose.runtime.internal.f b = new androidx.compose.runtime.internal.f(new in.swiggy.android.accounts.components.ui.header.f(20), false, 185037031);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f35162c = new androidx.compose.animation.core.x(8);

    public static final void a(String str, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1867893496);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(str == null ? "" : str);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            boolean z = (i3 & 14) == 4;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new MenuStickyCategoryHeaderKt$AnimatedMenuStickyCategoryHeader$1$1(h1Var, str, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU2);
            boolean z2 = str != null;
            androidx.compose.animation.f0 f0VarA = androidx.compose.animation.c0.d(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 12).a(androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2));
            androidx.compose.animation.g0 g0VarA = androidx.compose.animation.c0.n(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 12).a(androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2));
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(2060037936, new y6(9, function1, h1Var), i0Var);
            qVar2 = androidx.compose.ui.n.b;
            androidx.compose.animation.o.d(z2, qVar2, f0VarA, g0VarA, null, fVarD, i0Var, 196656, 16);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ja(str, function1, qVar2, i2, 4);
        }
    }

    public static final void b(androidx.compose.ui.graphics.m0 m0Var, float f2, float f3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(728148610);
        int i3 = i2 | (i0Var.g(m0Var) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.d(f3) ? 256 : 128) | 24576;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.f2.g(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), f3), androidx.compose.foundation.f2.f(i0Var), false));
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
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
            i0Var.j0(-1537560196);
            for (int i4 = 0; i4 < 3; i4++) {
                j(m0Var, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, f2), f3), i0Var, i3 & 14);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u4(m0Var, f2, f3, qVar2, i2, 0);
        }
    }

    public static final void c(androidx.compose.ui.graphics.m0 m0Var, int i2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1544883391);
        int i4 = (i0Var.g(m0Var) ? 4 : 2) | i3 | (i0Var.e(i2) ? 32 : 16) | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.f2.g(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 96.0f), androidx.compose.foundation.f2.f(i0Var), false));
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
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
            i0Var.j0(-1445583006);
            for (int i5 = 0; i5 < i2; i5++) {
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                int i6 = (i4 & 14) | 48;
                j(m0Var, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, 75.0f), 75.0f), i0Var, i6);
                androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.g(nVar, 10.0f));
                j(m0Var, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, 75.0f), 9.0f), i0Var, i6);
                i0Var.s(true);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t4(m0Var, i2, qVar, i3);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(764964367);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarThen = qVar.then(androidx.compose.foundation.layout.n2.f3607c);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarThen, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.commonsui.ui.arch.b(24);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.layout.z2.a(androidx.compose.ui.semantics.r.a(qVarD, (Function1) objU), null, false, f35161a, i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p4(qVar, i2, i4);
        }
    }

    public static final void e(boolean z, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(248832637);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object[] objArr = new Object[0];
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new r1(18);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU, i0Var, 48);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new androidx.compose.animation.core.n0(h1Var.getValue());
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.n0 n0Var = (androidx.compose.animation.core.n0) objU2;
            n0Var.x(Boolean.valueOf(!z));
            Boolean boolValueOf = Boolean.valueOf(n0Var.w());
            boolean zI = i0Var.i(n0Var) | i0Var.g(h1Var);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new MenuCrossSellFxKt$MenuCrossSellEnterExitAnimation$1$1(n0Var, h1Var, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU3);
            androidx.compose.animation.o.b(n0Var, null, androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(200, 0, null, 6), 2).a(androidx.compose.animation.c0.d(androidx.compose.animation.core.c.i(150, 0, androidx.compose.animation.core.a0.b, 2), 14)), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(150, 0, null, 6), 2).a(androidx.compose.animation.c0.n(androidx.compose.animation.core.c.i(150, 0, null, 6), 14)), null, androidx.compose.runtime.internal.g.d(1736770725, new m0(fVar, 5), i0Var), i0Var, 199680, 18);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.activeOrder.a(z, fVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    public static final void f(fa faVar, ub ubVar, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        boolean z;
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-216768084);
        int i3 = 2;
        int i4 = i2 | (i0Var.g(faVar) ? 4 : 2) | (i0Var.g(ubVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? 2048 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            if (faVar instanceof da) {
                in.swiggy.android.tejas.commons.error.s sVar = ((da) faVar).f34819a;
                if ((sVar instanceof in.swiggy.android.tejas.commons.error.b) || (sVar instanceof in.swiggy.android.tejas.commons.error.j) || (sVar instanceof in.swiggy.android.tejas.commons.error.e)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            String str = ubVar.b;
            String str2 = ubVar.f35718c;
            String str3 = ubVar.f35719d;
            if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
            in.swiggy.android.widget.menu.error.state.compose.b bVar = new in.swiggy.android.widget.menu.error.state.compose.b(str, str2, str3, ubVar.f35717a);
            boolean zH = ((i4 & 7168) == 2048) | i0Var.h(z) | ((i4 & 896) == 256);
            Object objU = i0Var.U();
            if (zH || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.address.v5.ui.map.j(z, function1, function0, i3);
                i0Var.t0(objU);
            }
            qVar2 = qVar;
            in.swiggy.android.feature.home.bookinghud.f.d(bVar, (Function0) objU, qVar2, i0Var, 384);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new zd(faVar, ubVar, function0, function1, qVar2, i2, 2);
        }
    }

    public static final void g(Map map, Map map2, final androidx.compose.foundation.lazy.grid.y yVar, final List list, final boolean z, final boolean z2, final boolean z3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        yVar.getClass();
        list.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(77281815);
        int i3 = (i0Var2.h(z3) ? 1048576 : 524288) | i2 | (i0Var2.i(map) ? 4 : 2) | (i0Var2.i(map2) ? 32 : 16) | (i0Var2.g(yVar) ? 256 : 128) | (i0Var2.i(list) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z) ? 16384 : 8192) | (i0Var2.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 >> 6;
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p("idle");
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            boolean z4 = (((i4 & 14) ^ 6) > 4 && i0Var2.g(yVar)) || (i4 & 6) == 4;
            Object objU2 = i0Var2.U();
            if (z4 || objU2 == w0Var) {
                objU2 = new MenuJankStatsKt$rememberLazyGridScrollDirection$1$1(yVar, h1Var, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, yVar, (Function2) objU2);
            String str = (String) h1Var.getValue();
            boolean zG = ((i3 & 896) == 256) | i0Var2.g(list) | ((i3 & 57344) == 16384) | ((458752 & i3) == 131072) | ((3670016 & i3) == 1048576);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new Function0() { // from class: in.swiggy.android.compose.screen.host.md
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean zA = yVar.f3886h.a();
                        List list2 = list;
                        List list3 = list2;
                        boolean z5 = false;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it = list3.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue()).k(), "paging_append_loading")) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        boolean zIsEmpty = list2.isEmpty();
                        if (z2) {
                            return "error";
                        }
                        if (z3) {
                            return "pull_refresh";
                        }
                        if (z) {
                            return "shimmer";
                        }
                        if (zA) {
                            return "scrolling";
                        }
                        if (z5) {
                            return "pagination";
                        }
                        return !zIsEmpty ? FirebaseAnalytics.Param.CONTENT : "launch";
                    }
                });
                i0Var2.t0(objU3);
            }
            i0Var = i0Var2;
            in.swiggy.android.perfmetrics.i.a("compose-menu", map, (String) ((androidx.compose.runtime.y2) objU3).getValue(), str, map2, i0Var, ((i3 << 3) & 112) | 6 | ((i3 << 9) & 57344), 0);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.e(map, map2, yVar, list, z, z2, z3, i2);
        }
    }

    public static final void h(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-585802354);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), 6.0f);
            i0Var.j0(468356887);
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.125f, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 29);
        }
    }

    public static final void i(float f2, float f3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1860001651);
        if (i0Var.Z(i2 & 1, (i2 & 19) != 18)) {
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(2.0f, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(androidx.compose.ui.n.b, f2), f3), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarI, wVar.r0(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.g(i2, f2, f3, 1);
        }
    }

    public static final void j(androidx.compose.ui.graphics.m0 m0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(717917635);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVar, m0Var, null, 6), i0Var, 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t4(m0Var, qVar, i2);
        }
    }

    public static androidx.compose.ui.q k(androidx.compose.animation.core.w1 w1Var) {
        return new rh(w1Var, androidx.compose.ui.b.f6884g);
    }

    public static final boolean l(Ref$IntRef ref$IntRef, List list) {
        return ref$IntRef.f87427a + 2 < list.size();
    }

    public static final f2 m(Set set) {
        return new f2(set);
    }

    public static final ComposeHostRoute n(Intent intent) {
        intent.getClass();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            return (ComposeHostRoute) com.bumptech.glide.e.v(extras, "compose_host_initial_route", ComposeHostRoute.class);
        }
        return null;
    }

    public static final String o(String str, List list) {
        return defpackage.w.m(str, "_", CollectionsKt.b0(list, "_", null, null, new le(3), 30));
    }

    public static final boolean p(in.swiggy.android.widget.compose.kit.c2 c2Var, String str) {
        c2Var.getClass();
        str.getClass();
        if (c2Var instanceof in.swiggy.android.widget.dish.compose.kit.b0) {
            return Intrinsics.e(((in.swiggy.android.widget.dish.compose.kit.b0) c2Var).f70854d, str);
        }
        if (c2Var instanceof in.swiggy.android.widget.grid.compose.i1) {
            return Intrinsics.e(((in.swiggy.android.widget.grid.compose.i1) c2Var).f71619c, str);
        }
        if (c2Var instanceof in.swiggy.android.widget.menu.vertical.item.compose.kit.e) {
            return Intrinsics.e(((in.swiggy.android.widget.menu.vertical.item.compose.kit.e) c2Var).f75854c, str);
        }
        return Intrinsics.e(c2Var.i(), "MenuReorderUiItem") && Intrinsics.e(c2Var.k(), str);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x0024, please report this as an issue */
    public static final String q(in.swiggy.android.widget.compose.kit.h0 h0Var) {
        h0Var.getClass();
        kotlinx.coroutines.flow.p0 p0Var = h0Var.f69889a;
        String str = h0Var.f69896i;
        if (p0Var.getValue() instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r) {
            return defpackage.w.k("menu_cross_sell:", str);
        }
        String str2 = h0Var.f69891d;
        if (str2 == null) {
            str2 = str + ":" + ((in.swiggy.android.widget.compose.kit.c2) h0Var.f69889a.getValue()).i();
        } else {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = str + ":" + ((in.swiggy.android.widget.compose.kit.c2) h0Var.f69889a.getValue()).i();
            }
        }
        return "menu_slot:".concat(str2);
    }

    public static final void r(Intent intent, ComposeHostRoute composeHostRoute) {
        intent.putExtra("compose_host_initial_route", composeHostRoute);
    }

    public static final void s(Bundle bundle, ComposeHostRoute composeHostRoute) {
        composeHostRoute.getClass();
        bundle.putParcelable("compose_host_initial_route", composeHostRoute);
    }

    public static final in.swiggy.android.widget.compose.kit.y t(in.swiggy.android.widget.compose.kit.h0 h0Var, androidx.compose.runtime.m mVar) {
        h0Var.getClass();
        androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(h0Var.t, mVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Object objU = i0Var.U();
        if (objU == androidx.compose.runtime.l.f6605a) {
            objU = new in.swiggy.android.widget.compose.kit.y(new t6(8, h1VarW), null, null, 14);
            i0Var.t0(objU);
        }
        return (in.swiggy.android.widget.compose.kit.y) objU;
    }

    public static final int u(List list) {
        list.getClass();
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            in.swiggy.android.widget.compose.kit.c2 c2Var = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue();
            c2Var.getClass();
            if ((c2Var instanceof in.swiggy.android.widget.restaurant.card.compose.v0) || (c2Var instanceof in.swiggy.android.widget.restaurant.card.compose.x1) || (c2Var instanceof in.swiggy.android.widget.restaurant.card.compose.m)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:58:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0177  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0199, code lost:
    
        if (r12.j(r8, r2, r3) == r4) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object v(androidx.compose.foundation.lazy.grid.y yVar, int i2, j2 j2Var, lc lcVar, ContinuationImpl continuationImpl) {
        MenuFabNavigationKt$scrollToMenuFabItem$1 menuFabNavigationKt$scrollToMenuFabItem$1;
        int i3;
        Function0 function0;
        androidx.compose.foundation.lazy.grid.y yVar2;
        int i4;
        Function0 function1;
        int i5;
        int i6;
        androidx.compose.foundation.lazy.grid.y yVar3;
        int i7;
        int i8;
        int i9;
        int i10;
        int iIntValue;
        int i11;
        int i12;
        Function0 function2;
        Function0 function3;
        int i13;
        int i14;
        int iIntValue2;
        int i15;
        int i16;
        int i17 = i2;
        if (continuationImpl instanceof MenuFabNavigationKt$scrollToMenuFabItem$1) {
            menuFabNavigationKt$scrollToMenuFabItem$1 = (MenuFabNavigationKt$scrollToMenuFabItem$1) continuationImpl;
            int i18 = menuFabNavigationKt$scrollToMenuFabItem$1.f34427j;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = i18 - Integer.MIN_VALUE;
            } else {
                menuFabNavigationKt$scrollToMenuFabItem$1 = new MenuFabNavigationKt$scrollToMenuFabItem$1(continuationImpl);
            }
        } else {
            menuFabNavigationKt$scrollToMenuFabItem$1 = new MenuFabNavigationKt$scrollToMenuFabItem$1(continuationImpl);
        }
        Object obj = menuFabNavigationKt$scrollToMenuFabItem$1.f34426i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i19 = menuFabNavigationKt$scrollToMenuFabItem$1.f34427j;
        if (i19 == 0) {
            kotlin.l.b(obj);
            androidx.compose.foundation.lazy.grid.p pVarH = yVar.h();
            i3 = pVarH.p;
            if (i3 == 0 || i17 < 0 || i17 >= i3) {
                return Unit.f87273a;
            }
            int iA = yVar.f3882d.a();
            int size = pVarH.f3849m.size();
            if (((size == 0 || Math.abs(i17 - iA) > size) ? MenuFabScrollMode.JumpThenAlign : MenuFabScrollMode.Animate) == MenuFabScrollMode.JumpThenAlign) {
                i5 = pVarH.o - pVarH.n;
                if (iA <= i17 || i17 <= 3) {
                    i6 = 0;
                } else {
                    i6 = -(i5 < 0 ? 0 : i5);
                }
                menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = yVar;
                function0 = j2Var;
                menuFabNavigationKt$scrollToMenuFabItem$1.b = function0;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = lcVar;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i17;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = iA;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i5;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34425h = i6;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 1;
                if (yVar.j(i17, i6, menuFabNavigationKt$scrollToMenuFabItem$1) != coroutineSingletons) {
                    yVar3 = yVar;
                    i4 = iA;
                    i7 = i17;
                    i8 = i6;
                    function1 = lcVar;
                }
            } else {
                function0 = j2Var;
                yVar2 = yVar;
                i4 = iA;
                function1 = lcVar;
                iIntValue = ((Number) function0.invoke()).intValue() - ((Number) function1.invoke()).intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                i11 = -iIntValue;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = yVar2;
                menuFabNavigationKt$scrollToMenuFabItem$1.b = function0;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = function1;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i17;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i4;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i11;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 3;
                if (yVar2.f(i17, i11, menuFabNavigationKt$scrollToMenuFabItem$1) != coroutineSingletons) {
                    i12 = i17;
                    function2 = function1;
                    function3 = function0;
                    i13 = i4;
                    i14 = i11;
                    iIntValue2 = ((Number) function3.invoke()).intValue() - ((Number) function2.invoke()).intValue();
                    if (iIntValue2 < 0) {
                        i15 = 0;
                    } else {
                        i15 = iIntValue2;
                    }
                    i16 = -i15;
                    if (yVar2.f3882d.a() != i12) {
                    }
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = null;
                    menuFabNavigationKt$scrollToMenuFabItem$1.b = null;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = null;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i12;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i13;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i14;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34425h = i16;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 4;
                }
            }
            return coroutineSingletons;
        }
        if (i19 == 1) {
            int i20 = menuFabNavigationKt$scrollToMenuFabItem$1.f34425h;
            int i21 = menuFabNavigationKt$scrollToMenuFabItem$1.f34424g;
            int i22 = menuFabNavigationKt$scrollToMenuFabItem$1.f34423f;
            int i23 = menuFabNavigationKt$scrollToMenuFabItem$1.f34422e;
            i7 = menuFabNavigationKt$scrollToMenuFabItem$1.f34421d;
            function1 = menuFabNavigationKt$scrollToMenuFabItem$1.f34420c;
            function0 = menuFabNavigationKt$scrollToMenuFabItem$1.b;
            yVar3 = menuFabNavigationKt$scrollToMenuFabItem$1.f34419a;
            kotlin.l.b(obj);
            i5 = i21;
            i8 = i20;
            i4 = i22;
            i3 = i23;
        } else {
            if (i19 == 2) {
                i4 = menuFabNavigationKt$scrollToMenuFabItem$1.f34423f;
                i9 = menuFabNavigationKt$scrollToMenuFabItem$1.f34422e;
                i10 = menuFabNavigationKt$scrollToMenuFabItem$1.f34421d;
                Function0 function4 = menuFabNavigationKt$scrollToMenuFabItem$1.f34420c;
                Function0 function5 = menuFabNavigationKt$scrollToMenuFabItem$1.b;
                yVar2 = menuFabNavigationKt$scrollToMenuFabItem$1.f34419a;
                kotlin.l.b(obj);
                function1 = function4;
                function0 = function5;
                int i24 = i10;
                i3 = i9;
                i17 = i24;
                iIntValue = ((Number) function0.invoke()).intValue() - ((Number) function1.invoke()).intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                i11 = -iIntValue;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = yVar2;
                menuFabNavigationKt$scrollToMenuFabItem$1.b = function0;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = function1;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i17;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i4;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i11;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 3;
                if (yVar2.f(i17, i11, menuFabNavigationKt$scrollToMenuFabItem$1) != coroutineSingletons) {
                    i12 = i17;
                    function2 = function1;
                    function3 = function0;
                    i13 = i4;
                    i14 = i11;
                    iIntValue2 = ((Number) function3.invoke()).intValue() - ((Number) function2.invoke()).intValue();
                    if (iIntValue2 < 0) {
                        i15 = 0;
                    } else {
                        i15 = iIntValue2;
                    }
                    i16 = -i15;
                    if (yVar2.f3882d.a() != i12) {
                    }
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = null;
                    menuFabNavigationKt$scrollToMenuFabItem$1.b = null;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = null;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i12;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i13;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i14;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34425h = i16;
                    menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 4;
                }
                return coroutineSingletons;
            }
            if (i19 == 3) {
                i14 = menuFabNavigationKt$scrollToMenuFabItem$1.f34424g;
                i13 = menuFabNavigationKt$scrollToMenuFabItem$1.f34423f;
                i3 = menuFabNavigationKt$scrollToMenuFabItem$1.f34422e;
                i12 = menuFabNavigationKt$scrollToMenuFabItem$1.f34421d;
                function2 = menuFabNavigationKt$scrollToMenuFabItem$1.f34420c;
                function3 = menuFabNavigationKt$scrollToMenuFabItem$1.b;
                yVar2 = menuFabNavigationKt$scrollToMenuFabItem$1.f34419a;
                kotlin.l.b(obj);
                iIntValue2 = ((Number) function3.invoke()).intValue() - ((Number) function2.invoke()).intValue();
                if (iIntValue2 < 0) {
                    i15 = 0;
                } else {
                    i15 = iIntValue2;
                }
                i16 = -i15;
                if (yVar2.f3882d.a() != i12 && yVar2.f3882d.b() == i16) {
                    return Unit.f87273a;
                }
                menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = null;
                menuFabNavigationKt$scrollToMenuFabItem$1.b = null;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = null;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i12;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i13;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i14;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34425h = i16;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 4;
            } else {
                if (i19 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        }
        return Unit.f87273a;
        a8 a8Var = new a8(23);
        menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = yVar3;
        menuFabNavigationKt$scrollToMenuFabItem$1.b = function0;
        menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = function1;
        menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i7;
        menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
        menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i4;
        menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i5;
        menuFabNavigationKt$scrollToMenuFabItem$1.f34425h = i8;
        menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 2;
        if (androidx.compose.runtime.j.m(menuFabNavigationKt$scrollToMenuFabItem$1.getContext()).v(a8Var, menuFabNavigationKt$scrollToMenuFabItem$1) != coroutineSingletons) {
            i9 = i3;
            i10 = i7;
            yVar2 = yVar3;
            int i25 = i10;
            i3 = i9;
            i17 = i25;
            iIntValue = ((Number) function0.invoke()).intValue() - ((Number) function1.invoke()).intValue();
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            i11 = -iIntValue;
            menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = yVar2;
            menuFabNavigationKt$scrollToMenuFabItem$1.b = function0;
            menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = function1;
            menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i17;
            menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
            menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i4;
            menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i11;
            menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 3;
            if (yVar2.f(i17, i11, menuFabNavigationKt$scrollToMenuFabItem$1) != coroutineSingletons) {
                i12 = i17;
                function2 = function1;
                function3 = function0;
                i13 = i4;
                i14 = i11;
                iIntValue2 = ((Number) function3.invoke()).intValue() - ((Number) function2.invoke()).intValue();
                if (iIntValue2 < 0) {
                    i15 = 0;
                } else {
                    i15 = iIntValue2;
                }
                i16 = -i15;
                if (yVar2.f3882d.a() != i12) {
                }
                menuFabNavigationKt$scrollToMenuFabItem$1.f34419a = null;
                menuFabNavigationKt$scrollToMenuFabItem$1.b = null;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34420c = null;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34421d = i12;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34422e = i3;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34423f = i13;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34424g = i14;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34425h = i16;
                menuFabNavigationKt$scrollToMenuFabItem$1.f34427j = 4;
            }
        }
        return coroutineSingletons;
    }

    public static final Bundle w(LandingCollectionRoute landingCollectionRoute) {
        landingCollectionRoute.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("landingActivity", "fusion-landing");
        bundle.putString("show_location", landingCollectionRoute.f34039a);
        bundle.putString("page_type", landingCollectionRoute.b);
        bundle.putString("header_title", landingCollectionRoute.f34040c);
        bundle.putString("source_page", landingCollectionRoute.f34041d);
        bundle.putString("id", landingCollectionRoute.f34042e);
        bundle.putString("collection_id", landingCollectionRoute.f34043f);
        bundle.putBoolean("is_collection_deeplink", landingCollectionRoute.f34044g);
        bundle.putBoolean("is_landing_page", landingCollectionRoute.f34045h);
        bundle.putBoolean("is_favourites", landingCollectionRoute.f34046i);
        bundle.putBoolean("fetch_hidden", landingCollectionRoute.f34047j);
        bundle.putString("layout_type", landingCollectionRoute.f34048k);
        bundle.putString(CollectionLinkProcessor.THEME, landingCollectionRoute.f34049l);
        bundle.putBoolean("launched_from_deeplink_activity", landingCollectionRoute.f34050m);
        bundle.putString("launchReferrer", landingCollectionRoute.n);
        bundle.putString("source_widget_type", landingCollectionRoute.o);
        bundle.putString("source_banner_id", landingCollectionRoute.p);
        bundle.putBoolean("IS_LAUNCHED_FROM_HOME", landingCollectionRoute.q);
        bundle.putBoolean("showAsRootController", landingCollectionRoute.r);
        bundle.putString("redirectionLink", landingCollectionRoute.s);
        bundle.putString("IS_HALF_CARD_OPEN", landingCollectionRoute.t);
        bundle.putString("type", landingCollectionRoute.u);
        bundle.putString("landing_deeplink_tags", landingCollectionRoute.v);
        bundle.putString(CollectionLinkProcessor.QUERY_PARAM_REST_ID, landingCollectionRoute.w);
        bundle.putString("menu_item_id", landingCollectionRoute.x);
        bundle.putString("menu_scroll_identifier_id", landingCollectionRoute.y);
        bundle.putString("delivery_date", landingCollectionRoute.z);
        bundle.putString("bg_color", landingCollectionRoute.A);
        bundle.putString("bl_id", landingCollectionRoute.B);
        bundle.putString("aan", landingCollectionRoute.C);
        bundle.putString("category", landingCollectionRoute.D);
        bundle.putBoolean("collectionComparisonChrome", landingCollectionRoute.E);
        bundle.putString("deeplink", landingCollectionRoute.F);
        bundle.putBoolean("disableScreenshot", landingCollectionRoute.G);
        bundle.putString("flow", landingCollectionRoute.H);
        Long l2 = landingCollectionRoute.I;
        if (l2 != null) {
            bundle.putLong("start_time", l2.longValue());
        }
        Long l3 = landingCollectionRoute.J;
        if (l3 != null) {
            bundle.putLong("end_time", l3.longValue());
        }
        Long l4 = landingCollectionRoute.K;
        if (l4 != null) {
            bundle.putLong("offset_time", l4.longValue());
        }
        return bundle;
    }

    public static final Integer x(int i2, Integer num) {
        if (num == null) {
            return Integer.valueOf(i2);
        }
        if (i2 == num.intValue()) {
            return null;
        }
        return i2 > num.intValue() ? Integer.valueOf(i2 - 1) : Integer.valueOf(i2);
    }

    public static final String y(ComposeHostRoute composeHostRoute, String str) {
        Object failure;
        composeHostRoute.getClass();
        String l2 = composeHostRoute.getL();
        if (l2 == null || str == null || StringsKt.T(str)) {
            return str;
        }
        try {
            kotlin.k kVar = Result.b;
            Uri uri = Uri.parse(str);
            if (uri != null) {
                if (uri.getQueryParameter("extra_mro_cart_scope") == null && uri.getQueryParameter(AuthorizationResponseParser.SCOPE) == null) {
                    String string = uri.buildUpon().appendQueryParameter("extra_mro_cart_scope", l2).build().toString();
                    string.getClass();
                    failure = string;
                } else {
                    failure = str;
                }
                Object obj = str;
                if (!(failure instanceof Result.Failure)) {
                    obj = failure;
                }
                return (String) obj;
            }
            return str;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    public static final MenuRoute z(MenuRoute menuRoute, String str) {
        return MenuRoute.a(menuRoute, null, null, str, 33554431);
    }
}
