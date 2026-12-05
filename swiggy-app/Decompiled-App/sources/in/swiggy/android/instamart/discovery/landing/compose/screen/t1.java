package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.e4;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import in.swiggy.android.compose.screen.host.qa;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.InstamartDiscoveryLandingHeaderMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public abstract class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f53896a = LazyKt.lazy(new in.swiggy.android.instamart.config.s(4));

    public static final void a(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, androidx.compose.runtime.internal.f fVar, Function0 function0, Function1 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-582579234);
        int i3 = i2 | (i0Var.i(aVar) ? 4 : 2) | (i0Var.i(fVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i4 = i3 >> 3;
            fVar.invoke(i0Var, Integer.valueOf(i4 & 14));
            i0Var.j0(-1525653202);
            v0.d(aVar, function0, function1, function2, null, null, null, i0Var, i4 & 8176, 112);
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(aVar, fVar, function0, function1, function2, i2, 17);
        }
    }

    public static final void b(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function1 function1, Function1 function2, androidx.compose.ui.q qVar, boolean z, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1697691836);
        int i3 = i2 | (i0Var.i(aVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | 221184 | (i0Var.h(z) ? 1048576 : 524288) | (i0Var.h(z2) ? 8388608 : 4194304);
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            if (z) {
                i0Var.j0(-1596993936);
                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                if (aVar == null) {
                    i0Var.j0(-1023864406);
                } else {
                    i0Var.j0(-1023864405);
                    v0.d(aVar, function0, function1, function2, null, null, null, i0Var, i3 & 8176, 112);
                }
                i0Var.s(false);
                d0.d(aVar == null, z2, new androidx.compose.foundation.layout.r1(1.0f, true), i0Var, ((i3 >> 18) & 112) | 3072);
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var.j0(-1596400472);
                androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, k0Var2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function4 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function4);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                in.swiggy.android.commons.utils.c.j(null, i0Var, 48);
                if (aVar == null) {
                    i0Var.j0(2120392291);
                } else {
                    i0Var.j0(2120392292);
                    v0.d(aVar, function0, function1, function2, null, null, null, i0Var, i3 & 8176, 112);
                }
                i0Var.s(false);
                i0Var.s(true);
                i0Var.s(false);
            }
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e4(aVar, function0, function1, function2, qVar2, z, z2, i2);
        }
    }

    public static final void c(final w1 w1Var, final in.swiggy.android.widget.list.paging.j jVar, final boolean z, final in.swiggy.android.widget.compose.factory.a aVar, final Function0 function0, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final kotlinx.coroutines.flow.g gVar, kotlinx.coroutines.flow.g gVar2, final boolean z2, final boolean z3, final boolean z4, final androidx.compose.foundation.lazy.grid.y yVar, final Function1 function5, final Function2 function6, final int i2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i3) {
        androidx.compose.runtime.i0 i0Var;
        Iterable iterable;
        Iterable iterable2;
        Object next;
        androidx.compose.foundation.lazy.grid.y yVar2;
        androidx.compose.runtime.i0 i0Var2;
        c0 c0Var;
        androidx.compose.material.pullrefresh.g gVar3;
        Object obj;
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        Object next2;
        d dVar;
        boolean z5;
        final boolean z6;
        d dVar2;
        Object next3;
        Object next4;
        final in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar2;
        final kotlinx.coroutines.flow.g gVar4 = gVar2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-310898379);
        int i4 = i3 | (i0Var3.i(w1Var) ? 4 : 2) | (i0Var3.g(jVar) ? 32 : 16) | (i0Var3.h(z) ? 256 : 128) | (i0Var3.i(aVar) ? 2048 : 1024) | (i0Var3.i(function0) ? 16384 : 8192) | (i0Var3.i(function1) ? 131072 : 65536) | (i0Var3.i(function2) ? 1048576 : 524288) | (i0Var3.i(function3) ? 8388608 : 4194304) | (i0Var3.i(function4) ? 67108864 : 33554432) | (i0Var3.i(gVar) ? 536870912 : 268435456);
        int i5 = (i0Var3.i(gVar4) ? (char) 4 : (char) 2) | (i0Var3.h(z2) ? SafeJsonPrimitive.NULL_CHAR : (char) 16) | (i0Var3.h(z3) ? (char) 256 : (char) 128) | (i0Var3.h(z4) ? (char) 2048 : (char) 1024) | (i0Var3.g(yVar) ? (char) 16384 : (char) 8192) | (i0Var3.i(function5) ? (char) 0 : (char) 0) | (i0Var3.i(function6) ? (char) 0 : (char) 0) | (i0Var3.e(i2) ? (char) 0 : (char) 0) | (i0Var3.i(fVar) ? (char) 0 : (char) 0);
        if (i0Var3.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (38347923 & i5) == 38347922) ? false : true)) {
            d dVar3 = w1Var.f53915f;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(jVar.f74685c, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            if (dVar3 == null || (iterable = dVar3.f53647c) == null) {
                iterable = (kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle.getValue();
            }
            Iterable iterable3 = iterable;
            Iterator it = iterable3.iterator();
            while (true) {
                iterable2 = iterable3;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((in.swiggy.android.widget.compose.kit.h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l) {
                    break;
                } else {
                    iterable3 = iterable2;
                }
            }
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) next;
            final y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(jVar.f74686d, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            androidx.compose.foundation.lazy.grid.y yVar3 = dVar3 != null ? yVar : jVar.b;
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(dVar3, i0Var3);
            Iterable iterable4 = iterable;
            androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w(function6, i0Var3);
            Integer numValueOf = dVar3 != null ? Integer.valueOf(dVar3.b) : null;
            Integer numValueOf2 = dVar3 != null ? Integer.valueOf(dVar3.f53649e) : null;
            boolean zI = i0Var3.i(dVar3) | ((i5 & 57344) == 16384);
            Object objU = i0Var3.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$1$1(dVar3, yVar, null);
                i0Var3.t0(objU);
            }
            androidx.compose.runtime.j.i(numValueOf, numValueOf2, (Function2) objU, i0Var3);
            boolean zG = i0Var3.g(yVar3) | i0Var3.g(h1VarW) | i0Var3.g(h1VarW2);
            Object objU2 = i0Var3.U();
            if (zG || objU2 == w0Var) {
                objU2 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$2$1(yVar3, h1VarW, h1VarW2, null);
                i0Var3.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var3, yVar3, (Function2) objU2);
            boolean zBooleanValue = ((Boolean) y2VarCollectAsStateWithLifecycle2.getValue()).booleanValue();
            boolean z7 = (i4 & 112) == 32;
            Object objU3 = i0Var3.U();
            if (z7 || objU3 == w0Var) {
                yVar2 = yVar3;
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$pullRefreshState$1$1 instamartDiscoveryLandingScreenKt$CollectionSuccessContent$pullRefreshState$1$1 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$pullRefreshState$1$1(0, jVar, in.swiggy.android.widget.list.paging.j.class, "refresh", "refresh()V", 0);
                i0Var4.t0(instamartDiscoveryLandingScreenKt$CollectionSuccessContent$pullRefreshState$1$1);
                objU3 = instamartDiscoveryLandingScreenKt$CollectionSuccessContent$pullRefreshState$1$1;
                i0Var2 = i0Var4;
            } else {
                yVar2 = yVar3;
                i0Var2 = i0Var3;
            }
            androidx.compose.material.pullrefresh.g gVarT = in.swiggy.android.commons.utils.c.T(zBooleanValue, (Function0) ((kotlin.reflect.f) objU3), i0Var2, 0);
            androidx.compose.runtime.h1 h1VarW3 = androidx.compose.runtime.t.w(function4, i0Var2);
            boolean zG2 = i0Var2.g(yVar2) | i0Var2.g(h1VarW3);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$3$1(yVar2, h1VarW3, null);
                i0Var2.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var2, yVar2, (Function2) objU4);
            androidx.compose.runtime.h1 h1VarW4 = androidx.compose.runtime.t.w(function3, i0Var2);
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = new c0(new a1(1, h1VarW4));
                i0Var2.t0(objU5);
            }
            c0 c0Var2 = (c0) objU5;
            androidx.compose.runtime.h1 h1VarW5 = androidx.compose.runtime.t.w(iterable4, i0Var2);
            boolean zI2 = i0Var2.i(gVar) | i0Var2.g(h1VarW5) | i0Var2.g(yVar2) | i0Var2.i(c0Var2);
            Object objU6 = i0Var2.U();
            if (zI2 || objU6 == w0Var) {
                InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1 instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1(gVar, yVar2, c0Var2, h1VarW5, null);
                i0Var2.t0(instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1);
                objU6 = instamartDiscoveryLandingScreenKt$CollectionSuccessContent$4$1;
            }
            androidx.compose.runtime.j.i(yVar2, gVar, (Function2) objU6, i0Var2);
            in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar3 = w1Var.b.f53856a;
            final in.swiggy.android.widget.compose.kit.h0 h0Var3 = w1Var.f53912c;
            boolean zG3 = i0Var2.g(iterable4);
            Object objU7 = i0Var2.U();
            if (zG3 || objU7 == w0Var) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterable iterable5 = iterable2;
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(iterable5, 10));
                int i6 = 0;
                for (Object obj2 : iterable5) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    Iterable iterable6 = iterable5;
                    in.swiggy.android.widget.compose.kit.h0 h0Var4 = (in.swiggy.android.widget.compose.kit.h0) obj2;
                    c0 c0Var3 = c0Var2;
                    String strI = h0Var4.f69900m;
                    androidx.compose.material.pullrefresh.g gVar5 = gVarT;
                    int iIntValue = ((Number) linkedHashMap.getOrDefault(strI, 0)).intValue();
                    linkedHashMap.put(strI, Integer.valueOf(iIntValue + 1));
                    strI.getClass();
                    if (!strI.equals("paging_append_loading") && !strI.equals("paging_append_error") && !strI.equals("paging_terminal_footer") && iIntValue != 0) {
                        strI = androidx.compose.ui.unit.a.i(iIntValue, strI, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
                    }
                    arrayList.add(new b0(h0Var4, strI, i6));
                    i6 = i7;
                    c0Var2 = c0Var3;
                    gVarT = gVar5;
                    iterable5 = iterable6;
                }
                iterable2 = iterable5;
                c0Var = c0Var2;
                gVar3 = gVarT;
                i0Var2.t0(arrayList);
                obj = arrayList;
            } else {
                c0Var = c0Var2;
                gVar3 = gVarT;
                obj = objU7;
            }
            final List list = (List) obj;
            List<b0> list2 = list;
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    h0Var = h0Var2;
                    next2 = null;
                    break;
                } else {
                    next2 = it2.next();
                    h0Var = h0Var2;
                    if (((b0) next2).f53632a == h0Var) {
                        break;
                    } else {
                        h0Var2 = h0Var;
                    }
                }
            }
            b0 b0Var = (b0) next2;
            if (dVar3 == 0 || b0Var == null) {
                dVar = dVar3;
                z5 = false;
                i0Var2.j0(-2020319845);
                i0Var2.s(false);
                z6 = false;
            } else {
                dVar = dVar3;
                if (dVar.f53650f) {
                    i0Var2.j0(-2020097637);
                    i0Var2.s(false);
                    z5 = false;
                    z6 = false;
                } else {
                    i0Var2.j0(-2020056867);
                    boolean zG4 = i0Var2.g(yVar2) | i0Var2.g(b0Var);
                    Object objU8 = i0Var2.U();
                    if (zG4 || objU8 == w0Var) {
                        objU8 = androidx.compose.runtime.t.h(new b2(2, yVar2, b0Var));
                        i0Var2.t0(objU8);
                    }
                    boolean zBooleanValue2 = ((Boolean) ((y2) objU8).getValue()).booleanValue();
                    z5 = false;
                    i0Var2.s(false);
                    z6 = zBooleanValue2;
                }
            }
            if ((aVar3 != null ? aVar3.f53854h : null) == InstamartDiscoveryLandingHeaderMode.Masthead && h0Var3 != null) {
                z5 = true;
            }
            boolean zG5 = i0Var2.g(list) | i0Var2.g(h0Var3);
            Object objU9 = i0Var2.U();
            if (zG5 || objU9 == w0Var) {
                MapBuilder mapBuilder = new MapBuilder();
                for (b0 b0Var2 : list2) {
                    List list3 = list2;
                    mapBuilder.put(b0Var2.b, b0Var2.f53632a);
                    list2 = list3;
                    dVar = dVar;
                }
                List list4 = list2;
                dVar2 = dVar;
                if (h0Var3 != null) {
                    Iterator it3 = list4.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                    } while (((b0) next3).f53632a != h0Var3);
                    b0 b0Var3 = (b0) next3;
                    mapBuilder.put(b0Var3 != null ? b0Var3.b : defpackage.w.k("masthead_", h0Var3.f69900m), h0Var3);
                }
                objU9 = mapBuilder.b();
                i0Var2.t0(objU9);
            } else {
                dVar2 = dVar;
            }
            androidx.compose.runtime.h1 h1VarW6 = androidx.compose.runtime.t.w((Map) objU9, i0Var2);
            Iterator it4 = iterable2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it4.next();
                String str = ((in.swiggy.android.widget.compose.kit.h0) next4).f69900m;
                str.getClass();
                if (!str.equals("paging_append_loading") && !str.equals("paging_append_error") && !str.equals("paging_terminal_footer")) {
                    break;
                }
            }
            androidx.compose.runtime.h1 h1VarW7 = androidx.compose.runtime.t.w(next4, i0Var2);
            boolean zG6 = i0Var2.g(yVar2);
            Object objU10 = i0Var2.U();
            if (zG6 || objU10 == w0Var) {
                objU10 = new a0();
                i0Var2.t0(objU10);
            }
            a0 a0Var = (a0) objU10;
            Object objU11 = i0Var2.U();
            if (objU11 == w0Var) {
                objU11 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU11);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU11;
            gVar4 = gVar2;
            boolean zI3 = i0Var2.i(gVar4);
            Object objU12 = i0Var2.U();
            if (zI3 || objU12 == w0Var) {
                objU12 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$5$1(gVar4, h1Var, null);
                i0Var2.t0(objU12);
            }
            androidx.compose.runtime.j.g(i0Var2, gVar4, (Function2) objU12);
            boolean zG7 = i0Var2.g(yVar2) | i0Var2.g(h1VarW7) | i0Var2.i(a0Var) | i0Var2.g(h1VarW6);
            Object objU13 = i0Var2.U();
            if (zG7 || objU13 == w0Var) {
                objU13 = new InstamartDiscoveryLandingScreenKt$CollectionSuccessContent$6$1(yVar2, h1VarW7, a0Var, h1VarW6, null);
                i0Var2.t0(objU13);
            }
            androidx.compose.runtime.j.i(yVar2, a0Var, (Function2) objU13, i0Var2);
            if ((aVar3 != null ? aVar3.f53854h : null) == InstamartDiscoveryLandingHeaderMode.Masthead && h0Var3 == null) {
                InstamartDiscoveryLandingHeaderMode instamartDiscoveryLandingHeaderMode = InstamartDiscoveryLandingHeaderMode.Split;
                String str2 = aVar3.f53848a;
                String str3 = aVar3.b;
                String str4 = aVar3.f53849c;
                String str5 = aVar3.f53850d;
                String str6 = aVar3.f53851e;
                String str7 = aVar3.f53852f;
                AnalyticsData analyticsData = aVar3.f53853g;
                AnalyticsData analyticsData2 = aVar3.f53855i;
                str2.getClass();
                str3.getClass();
                instamartDiscoveryLandingHeaderMode.getClass();
                aVar2 = new in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a(str2, str3, str4, str5, str6, str7, analyticsData, instamartDiscoveryLandingHeaderMode, analyticsData2);
            } else {
                aVar2 = aVar3;
            }
            final boolean z8 = z5;
            final in.swiggy.android.widget.compose.kit.h0 h0Var5 = h0Var;
            final androidx.compose.foundation.lazy.grid.y yVar4 = yVar2;
            final d dVar4 = dVar2;
            final c0 c0Var4 = c0Var;
            final androidx.compose.material.pullrefresh.g gVar6 = gVar3;
            androidx.compose.runtime.j.a(in.swiggy.android.widget.compose.kit.z.f70004a.a((in.swiggy.android.widget.compose.kit.m0) h1Var.getValue()), androidx.compose.runtime.internal.g.d(-275413515, new Function2() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.h1
                /* JADX WARN: Code duplicated, block: B:100:0x0445  */
                /* JADX WARN: Code duplicated, block: B:105:0x048d  */
                /* JADX WARN: Code duplicated, block: B:107:0x0495  */
                /* JADX WARN: Code duplicated, block: B:109:0x04a0  */
                /* JADX WARN: Code duplicated, block: B:111:0x04b2  */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Function2 function7;
                    Function0 function8;
                    androidx.compose.ui.g gVar7;
                    androidx.compose.material.pullrefresh.g gVar8;
                    in.swiggy.android.widget.compose.factory.a aVar4;
                    Function2 function9;
                    androidx.compose.runtime.i0 i0Var5;
                    boolean z9;
                    boolean z10;
                    Integer num;
                    androidx.compose.foundation.layout.k0 k0Var;
                    int i8;
                    boolean z11;
                    androidx.compose.runtime.w0 w0Var2;
                    boolean zI4;
                    Object fVar2;
                    int i9;
                    androidx.compose.runtime.i0 i0Var6;
                    in.swiggy.android.widget.compose.factory.a aVar5;
                    androidx.compose.foundation.lazy.grid.y yVar5;
                    in.swiggy.android.widget.compose.factory.a aVar6;
                    boolean z12;
                    androidx.compose.foundation.lazy.grid.y yVar6;
                    boolean z13;
                    boolean z14;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var7.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
                        d dVar5 = dVar4;
                        boolean z15 = dVar5 == null;
                        androidx.compose.material.pullrefresh.g gVar9 = gVar6;
                        androidx.compose.ui.q qVarA = androidx.compose.material.pullrefresh.e.a(k0Var2, gVar9, z15);
                        androidx.compose.ui.g gVar10 = androidx.compose.ui.b.f6879a;
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar10, false);
                        int iHashCode = Long.hashCode(i0Var7.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var7.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var7, qVarA);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function10 = androidx.compose.ui.node.f.b;
                        i0Var7.n0();
                        if (i0Var7.S) {
                            i0Var7.l(function10);
                        } else {
                            i0Var7.w0();
                        }
                        Function2 function11 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var7, z0VarD, function11);
                        Function2 function12 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var7, kVarM, function12);
                        Integer numValueOf3 = Integer.valueOf(iHashCode);
                        Function2 function13 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var7, numValueOf3, function13);
                        Function1 function14 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var7, function14);
                        Function2 function15 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var7, qVarD, function15);
                        boolean z16 = z8;
                        final c0 c0Var5 = c0Var4;
                        androidx.compose.foundation.lazy.grid.y yVar7 = yVar4;
                        List list5 = list;
                        in.swiggy.android.widget.compose.factory.a aVar7 = aVar;
                        boolean z17 = z;
                        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar8 = aVar2;
                        Function0 function16 = function0;
                        Function1 function17 = function1;
                        Function1 function18 = function2;
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        if (z16) {
                            i0Var7.j0(360440394);
                            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar10, false);
                            int iHashCode2 = Long.hashCode(i0Var7.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var7, k0Var2);
                            i0Var7.n0();
                            if (i0Var7.S) {
                                i0Var7.l(function10);
                            } else {
                                i0Var7.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var7, z0VarD2, function11);
                            androidx.compose.runtime.j.r(i0Var7, kVarM2, function12);
                            androidx.activity.a.u(iHashCode2, i0Var7, function13, i0Var7, function14);
                            androidx.compose.runtime.j.r(i0Var7, qVarD2, function15);
                            androidx.compose.foundation.lazy.grid.a aVar9 = new androidx.compose.foundation.lazy.grid.a(1);
                            boolean zI5 = i0Var7.i(c0Var5);
                            Object objU14 = i0Var7.U();
                            if (zI5 || objU14 == w0Var3) {
                                final int i10 = 0;
                                objU14 = new Function1() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.j1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) {
                                        int i11 = i10;
                                        c0 c0Var6 = c0Var5;
                                        androidx.compose.ui.layout.c0 c0Var7 = (androidx.compose.ui.layout.c0) obj5;
                                        switch (i11) {
                                            case 0:
                                                c0Var7.getClass();
                                                c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                break;
                                            case 1:
                                                c0Var7.getClass();
                                                androidx.compose.ui.geometry.c cVarQ = com.facebook.internal.x.q(c0Var7, true);
                                                c0Var6.getClass();
                                                float f2 = c0Var6.f53640c;
                                                float f3 = cVarQ.f6995d;
                                                if (f2 != f3) {
                                                    c0Var6.f53640c = f3;
                                                    c0Var6.b();
                                                }
                                                break;
                                            case 2:
                                                c0Var7.getClass();
                                                c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                break;
                                            default:
                                                c0Var7.getClass();
                                                c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var7.t0(objU14);
                            }
                            androidx.compose.ui.q qVarB = androidx.compose.ui.layout.j1.b(k0Var2, (Function1) objU14);
                            in.swiggy.android.widget.compose.kit.h0 h0Var6 = h0Var3;
                            boolean zG8 = i0Var7.g(h0Var6) | i0Var7.i(list5) | i0Var7.i(aVar7) | i0Var7.g(yVar7) | i0Var7.h(z17);
                            Object objU15 = i0Var7.U();
                            if (zG8 || objU15 == w0Var3) {
                                objU15 = new androidx.navigation.internal.f(h0Var6, list5, aVar7, yVar7, z17, 3);
                                yVar6 = yVar7;
                                i0Var7.t0(objU15);
                            } else {
                                yVar6 = yVar7;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar9, qVarB, yVar6, null, null, null, null, false, null, (Function1) objU15, i0Var7, 0, 1016);
                            androidx.compose.foundation.lazy.grid.y yVar8 = yVar6;
                            i0Var5 = i0Var7;
                            if (aVar8 == null) {
                                i0Var5.j0(-1240055458);
                                i0Var5.s(false);
                                z14 = false;
                                z13 = true;
                            } else {
                                i0Var5.j0(-1240055457);
                                boolean zI6 = i0Var5.i(c0Var5);
                                Object objU16 = i0Var5.U();
                                if (zI6 || objU16 == w0Var3) {
                                    final int i11 = 1;
                                    objU16 = new Function1() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.j1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj5) {
                                            int i12 = i11;
                                            c0 c0Var6 = c0Var5;
                                            androidx.compose.ui.layout.c0 c0Var7 = (androidx.compose.ui.layout.c0) obj5;
                                            switch (i12) {
                                                case 0:
                                                    c0Var7.getClass();
                                                    c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                    break;
                                                case 1:
                                                    c0Var7.getClass();
                                                    androidx.compose.ui.geometry.c cVarQ = com.facebook.internal.x.q(c0Var7, true);
                                                    c0Var6.getClass();
                                                    float f2 = c0Var6.f53640c;
                                                    float f3 = cVarQ.f6995d;
                                                    if (f2 != f3) {
                                                        c0Var6.f53640c = f3;
                                                        c0Var6.b();
                                                    }
                                                    break;
                                                case 2:
                                                    c0Var7.getClass();
                                                    c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                    break;
                                                default:
                                                    c0Var7.getClass();
                                                    c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var5.t0(objU16);
                                }
                                androidx.compose.ui.q qVarB2 = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU16);
                                boolean zG9 = i0Var5.g(yVar8);
                                Object objU17 = i0Var5.U();
                                if (zG9 || objU17 == w0Var3) {
                                    objU17 = new k1(yVar8, 0);
                                    i0Var5.t0(objU17);
                                }
                                Function0 function19 = (Function0) objU17;
                                boolean zG10 = i0Var5.g(yVar8);
                                Object objU18 = i0Var5.U();
                                if (zG10 || objU18 == w0Var3) {
                                    z13 = true;
                                    objU18 = new k1(yVar8, 1);
                                    i0Var5.t0(objU18);
                                } else {
                                    z13 = true;
                                }
                                v0.d(aVar8, function16, function17, function18, qVarB2, function19, (Function0) objU18, i0Var5, 0, 0);
                                z14 = false;
                                i0Var5.s(false);
                            }
                            i0Var5.s(z13);
                            i0Var5.s(z14);
                        } else {
                            i0Var7.j0(362780925);
                            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                            androidx.compose.foundation.layout.d dVar6 = androidx.compose.foundation.layout.k.f3587c;
                            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar6, eVar, i0Var7, 0);
                            int iHashCode3 = Long.hashCode(i0Var7.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var7.m();
                            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var7, k0Var2);
                            i0Var7.n0();
                            if (i0Var7.S) {
                                i0Var7.l(function10);
                            } else {
                                i0Var7.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var7, a0VarA, function11);
                            androidx.compose.runtime.j.r(i0Var7, kVarM3, function12);
                            androidx.activity.a.u(iHashCode3, i0Var7, function13, i0Var7, function14);
                            androidx.compose.runtime.j.r(i0Var7, qVarD3, function15);
                            if (aVar8 == null) {
                                i0Var7.j0(-1898133216);
                                i0Var7.s(false);
                                function8 = function10;
                                aVar4 = aVar7;
                                gVar8 = gVar9;
                                gVar7 = gVar10;
                                function7 = function13;
                                function9 = function11;
                            } else {
                                i0Var7.j0(-1898133215);
                                function7 = function13;
                                function8 = function10;
                                gVar7 = gVar10;
                                gVar8 = gVar9;
                                aVar4 = aVar7;
                                function9 = function11;
                                v0.d(aVar8, function16, function17, function18, null, null, null, i0Var7, 0, 112);
                                i0Var7.s(false);
                            }
                            boolean z18 = z2;
                            boolean z19 = z3;
                            boolean z20 = z4;
                            if (dVar5 != null) {
                                boolean z21 = dVar5.f53648d;
                                i0Var7.j0(-1897736291);
                                androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.b0.a(nVar);
                                androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var7, 0);
                                int iHashCode4 = Long.hashCode(i0Var7.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var7.m();
                                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var7, qVarA2);
                                i0Var7.n0();
                                if (i0Var7.S) {
                                    i0Var7.l(function8);
                                } else {
                                    i0Var7.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var7, i2VarA, function9);
                                androidx.compose.runtime.j.r(i0Var7, kVarM4, function12);
                                androidx.activity.a.u(iHashCode4, i0Var7, function7, i0Var7, function14);
                                androidx.compose.runtime.j.r(i0Var7, qVarD4, function15);
                                ArrayList arrayList2 = dVar5.f53646a;
                                int i12 = dVar5.b;
                                float f2 = i2;
                                r.c(arrayList2, i12, function5, null, f2, i0Var7, 0);
                                androidx.compose.foundation.layout.r1 r1Var = new androidx.compose.foundation.layout.r1(1.0f, true);
                                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar7, false);
                                int iHashCode5 = Long.hashCode(i0Var7.T);
                                androidx.compose.runtime.internal.k kVarM5 = i0Var7.m();
                                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var7, r1Var);
                                i0Var7.n0();
                                if (i0Var7.S) {
                                    i0Var7.l(function8);
                                } else {
                                    i0Var7.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var7, z0VarD3, function9);
                                androidx.compose.runtime.j.r(i0Var7, kVarM5, function12);
                                androidx.activity.a.u(iHashCode5, i0Var7, function7, i0Var7, function14);
                                androidx.compose.runtime.j.r(i0Var7, qVarD5, function15);
                                in.swiggy.android.widget.compose.kit.h0 h0Var7 = h0Var5;
                                androidx.compose.runtime.internal.f fVar3 = fVar;
                                if (z21 || !dVar5.f53651g) {
                                    num = 0;
                                    k0Var = k0Var2;
                                    in.swiggy.android.widget.compose.factory.a aVar10 = aVar4;
                                    if (z21) {
                                        i0Var5 = i0Var7;
                                        fVar3 = fVar3;
                                        k0Var = k0Var;
                                        i8 = 474498504;
                                        z11 = false;
                                        i0Var5.j0(474498504);
                                    } else {
                                        i0Var7.j0(500674532);
                                        androidx.compose.foundation.lazy.grid.a aVar11 = new androidx.compose.foundation.lazy.grid.a(1);
                                        boolean zI7 = i0Var7.i(c0Var5);
                                        Object objU19 = i0Var7.U();
                                        if (zI7) {
                                            w0Var2 = w0Var3;
                                        } else {
                                            w0Var2 = w0Var3;
                                            if (objU19 == w0Var2) {
                                            }
                                            androidx.compose.ui.q qVarB3 = androidx.compose.ui.layout.j1.b(k0Var, (Function1) objU19);
                                            androidx.compose.foundation.layout.c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7);
                                            zI4 = i0Var7.i(list5) | i0Var7.i(aVar10) | i0Var7.g(yVar7) | i0Var7.h(z17) | i0Var7.i(dVar5);
                                            Object objU20 = i0Var7.U();
                                            if (!zI4 || objU20 == w0Var2) {
                                                i9 = 64;
                                                i0Var6 = i0Var7;
                                                fVar2 = new androidx.navigation.internal.f(list5, aVar10, yVar7, z17, dVar5, 4);
                                                aVar5 = aVar10;
                                                yVar5 = yVar7;
                                                i0Var6.t0(fVar2);
                                            } else {
                                                i0Var6 = i0Var7;
                                                yVar5 = yVar7;
                                                aVar5 = aVar10;
                                                i9 = 64;
                                                fVar2 = objU20;
                                            }
                                            androidx.compose.runtime.i0 i0Var8 = i0Var6;
                                            aVar6 = aVar5;
                                            in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar11, qVarB3, yVar5, c2VarC, null, null, null, false, null, (Function1) fVar2, i0Var8, 0, 1008);
                                            i0Var5 = i0Var8;
                                            if (z6) {
                                                i0Var5.j0(-1369260989);
                                                if (h0Var7 == 0) {
                                                    i0Var5.j0(502582302);
                                                    z11 = false;
                                                } else {
                                                    z11 = false;
                                                    i0Var5.j0(502582303);
                                                    t1.e(h0Var7, aVar6, i0Var5, i9);
                                                }
                                                i0Var5.s(z11);
                                                i0Var5.s(z11);
                                                i8 = 474498504;
                                            } else {
                                                i8 = 474498504;
                                                z11 = false;
                                                i0Var5.j0(474498504);
                                                i0Var5.s(false);
                                            }
                                        }
                                        final int i13 = 2;
                                        objU19 = new Function1() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.j1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj5) {
                                                int i14 = i13;
                                                c0 c0Var6 = c0Var5;
                                                androidx.compose.ui.layout.c0 c0Var7 = (androidx.compose.ui.layout.c0) obj5;
                                                switch (i14) {
                                                    case 0:
                                                        c0Var7.getClass();
                                                        c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                        break;
                                                    case 1:
                                                        c0Var7.getClass();
                                                        androidx.compose.ui.geometry.c cVarQ = com.facebook.internal.x.q(c0Var7, true);
                                                        c0Var6.getClass();
                                                        float f3 = c0Var6.f53640c;
                                                        float f4 = cVarQ.f6995d;
                                                        if (f3 != f4) {
                                                            c0Var6.f53640c = f4;
                                                            c0Var6.b();
                                                        }
                                                        break;
                                                    case 2:
                                                        c0Var7.getClass();
                                                        c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                        break;
                                                    default:
                                                        c0Var7.getClass();
                                                        c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var7.t0(objU19);
                                        androidx.compose.ui.q qVarB4 = androidx.compose.ui.layout.j1.b(k0Var, (Function1) objU19);
                                        androidx.compose.foundation.layout.c2 c2VarC2 = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7);
                                        zI4 = i0Var7.i(list5) | i0Var7.i(aVar10) | i0Var7.g(yVar7) | i0Var7.h(z17) | i0Var7.i(dVar5);
                                        Object objU21 = i0Var7.U();
                                        if (zI4) {
                                            i9 = 64;
                                            i0Var6 = i0Var7;
                                            fVar2 = new androidx.navigation.internal.f(list5, aVar10, yVar7, z17, dVar5, 4);
                                            aVar5 = aVar10;
                                            yVar5 = yVar7;
                                            i0Var6.t0(fVar2);
                                        } else {
                                            i9 = 64;
                                            i0Var6 = i0Var7;
                                            fVar2 = new androidx.navigation.internal.f(list5, aVar10, yVar7, z17, dVar5, 4);
                                            aVar5 = aVar10;
                                            yVar5 = yVar7;
                                            i0Var6.t0(fVar2);
                                        }
                                        androidx.compose.runtime.i0 i0Var9 = i0Var6;
                                        aVar6 = aVar5;
                                        in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar11, qVarB4, yVar5, c2VarC2, null, null, null, false, null, (Function1) fVar2, i0Var9, 0, 1008);
                                        i0Var5 = i0Var9;
                                        if (z6) {
                                            i0Var5.j0(-1369260989);
                                            if (h0Var7 == 0) {
                                                i0Var5.j0(502582302);
                                                z11 = false;
                                            } else {
                                                z11 = false;
                                                i0Var5.j0(502582303);
                                                t1.e(h0Var7, aVar6, i0Var5, i9);
                                            }
                                            i0Var5.s(z11);
                                            i0Var5.s(z11);
                                            i8 = 474498504;
                                        } else {
                                            i8 = 474498504;
                                            z11 = false;
                                            i0Var5.j0(474498504);
                                            i0Var5.s(false);
                                        }
                                    }
                                    i0Var5.s(z11);
                                } else {
                                    i0Var7.j0(499978024);
                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar6, eVar, i0Var7, 0);
                                    int iHashCode6 = Long.hashCode(i0Var7.T);
                                    androidx.compose.runtime.internal.k kVarM6 = i0Var7.m();
                                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var7, k0Var2);
                                    i0Var7.n0();
                                    if (i0Var7.S) {
                                        i0Var7.l(function8);
                                    } else {
                                        i0Var7.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var7, a0VarA2, function9);
                                    androidx.compose.runtime.j.r(i0Var7, kVarM6, function12);
                                    androidx.activity.a.u(iHashCode6, i0Var7, function7, i0Var7, function14);
                                    androidx.compose.runtime.j.r(i0Var7, qVarD6, function15);
                                    if (h0Var7 == null) {
                                        i0Var7.j0(96086189);
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                        i0Var7.j0(96086190);
                                        t1.e(h0Var7, aVar4, i0Var7, 64);
                                    }
                                    i0Var7.s(z12);
                                    androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.b0.a(nVar), 1.0f);
                                    androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar7, z12);
                                    int iHashCode7 = Long.hashCode(i0Var7.T);
                                    androidx.compose.runtime.internal.k kVarM7 = i0Var7.m();
                                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var7, qVarE);
                                    i0Var7.n0();
                                    if (i0Var7.S) {
                                        i0Var7.l(function8);
                                    } else {
                                        i0Var7.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var7, z0VarD4, function9);
                                    androidx.compose.runtime.j.r(i0Var7, kVarM7, function12);
                                    androidx.activity.a.u(iHashCode7, i0Var7, function7, i0Var7, function14);
                                    androidx.compose.runtime.j.r(i0Var7, qVarD7, function15);
                                    num = 0;
                                    fVar3.invoke(i0Var7, null);
                                    i0Var7.s(true);
                                    i0Var7.s(true);
                                    i0Var7.s(false);
                                    i0Var5 = i0Var7;
                                    fVar3 = fVar3;
                                    k0Var = k0Var2;
                                    i8 = 474498504;
                                    z11 = false;
                                }
                                if (z18) {
                                    i0Var5.j0(502951234);
                                    d0.j(z19, z20, k0Var, i0Var5, 384);
                                } else {
                                    i0Var5.j0(i8);
                                }
                                i0Var5.s(z11);
                                if (z21) {
                                    i0Var5.j0(503325218);
                                    fVar3.invoke(i0Var5, num);
                                } else {
                                    i0Var5.j0(i8);
                                }
                                i0Var5.s(z11);
                                androidx.appcompat.widget.a1.x(i0Var5, true, true, z11);
                                z10 = true;
                            } else {
                                in.swiggy.android.widget.compose.factory.a aVar12 = aVar4;
                                i0Var7.j0(-1893801678);
                                androidx.compose.ui.q qVarA3 = androidx.compose.foundation.layout.b0.a(nVar);
                                androidx.compose.ui.layout.z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar7, false);
                                int iHashCode8 = Long.hashCode(i0Var7.T);
                                androidx.compose.runtime.internal.k kVarM8 = i0Var7.m();
                                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var7, qVarA3);
                                i0Var7.n0();
                                if (i0Var7.S) {
                                    i0Var7.l(function8);
                                } else {
                                    i0Var7.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var7, z0VarD5, function9);
                                androidx.compose.runtime.j.r(i0Var7, kVarM8, function12);
                                androidx.activity.a.u(iHashCode8, i0Var7, function7, i0Var7, function14);
                                androidx.compose.runtime.j.r(i0Var7, qVarD8, function15);
                                androidx.compose.foundation.lazy.grid.a aVar13 = new androidx.compose.foundation.lazy.grid.a(1);
                                boolean zI8 = i0Var7.i(c0Var5);
                                Object objU22 = i0Var7.U();
                                if (zI8 || objU22 == w0Var3) {
                                    final int i14 = 3;
                                    objU22 = new Function1() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.j1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj5) {
                                            int i15 = i14;
                                            c0 c0Var6 = c0Var5;
                                            androidx.compose.ui.layout.c0 c0Var7 = (androidx.compose.ui.layout.c0) obj5;
                                            switch (i15) {
                                                case 0:
                                                    c0Var7.getClass();
                                                    c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                    break;
                                                case 1:
                                                    c0Var7.getClass();
                                                    androidx.compose.ui.geometry.c cVarQ = com.facebook.internal.x.q(c0Var7, true);
                                                    c0Var6.getClass();
                                                    float f3 = c0Var6.f53640c;
                                                    float f4 = cVarQ.f6995d;
                                                    if (f3 != f4) {
                                                        c0Var6.f53640c = f4;
                                                        c0Var6.b();
                                                    }
                                                    break;
                                                case 2:
                                                    c0Var7.getClass();
                                                    c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                    break;
                                                default:
                                                    c0Var7.getClass();
                                                    c0Var6.a(com.facebook.internal.x.q(c0Var7, true));
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var7.t0(objU22);
                                }
                                androidx.compose.ui.q qVarB5 = androidx.compose.ui.layout.j1.b(k0Var2, (Function1) objU22);
                                boolean zI9 = i0Var7.i(r22) | i0Var7.i(aVar12) | i0Var7.g(yVar7) | i0Var7.h(r19);
                                Object objU23 = i0Var7.U();
                                if (zI9 || objU23 == w0Var3) {
                                    objU23 = new androidx.compose.foundation.text.selection.a((List) r22, aVar12, yVar7, r19);
                                    i0Var7.t0(objU23);
                                }
                                in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar13, qVarB5, yVar7, null, null, null, null, false, null, (Function1) objU23, i0Var7, 0, 1016);
                                i0Var5 = i0Var7;
                                if (z18) {
                                    i0Var5.j0(438541540);
                                    d0.j(z19, z20, androidx.compose.foundation.layout.k.o(k0Var2, 76.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), i0Var5, 384);
                                    z9 = false;
                                } else {
                                    z9 = false;
                                    i0Var5.j0(408785539);
                                }
                                i0Var5.s(z9);
                                z10 = true;
                                i0Var5.s(true);
                                i0Var5.s(z9);
                            }
                            i0Var5.s(z10);
                            boolean zBooleanValue3 = ((Boolean) y2VarCollectAsStateWithLifecycle2.getValue()).booleanValue();
                            androidx.compose.ui.q qVarM = z2.m(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.b));
                            i0Var5.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var5.s(false);
                            androidx.compose.material.pullrefresh.d.b(zBooleanValue3, gVar8, qVarM, 0L, wVar.I(), i0Var5, 64);
                            i0Var5.s(false);
                        }
                        i0Var5.s(true);
                    } else {
                        i0Var7.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var2, 56);
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var5 = i0Var3;
            i0Var5.c0();
            i0Var = i0Var5;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(jVar, z, aVar, function0, function1, function2, function3, function4, gVar, gVar4, z2, z3, z4, yVar, function5, function6, i2, fVar, i3) { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.i1
                public final /* synthetic */ in.swiggy.android.widget.list.paging.j b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f53746c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f53747d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f53748e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function1 f53749f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function1 f53750g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function1 f53751h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function1 f53752i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ kotlinx.coroutines.flow.g f53753j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ kotlinx.coroutines.flow.g f53754k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ boolean f53755l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ boolean f53756m;
                public final /* synthetic */ boolean n;
                public final /* synthetic */ androidx.compose.foundation.lazy.grid.y o;
                public final /* synthetic */ Function1 p;
                public final /* synthetic */ Function2 q;
                public final /* synthetic */ int r;
                public final /* synthetic */ androidx.compose.runtime.internal.f s;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iT = androidx.compose.runtime.j.t(4097);
                    t1.c(this.f53745a, this.b, this.f53746c, this.f53747d, this.f53748e, this.f53749f, this.f53750g, this.f53751h, this.f53752i, this.f53753j, this.f53754k, this.f53755l, this.f53756m, this.n, this.o, this.p, this.q, this.r, this.s, (androidx.compose.runtime.m) obj3, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final in.swiggy.android.widget.compose.kit.h0 h0Var, final in.swiggy.android.widget.compose.factory.a aVar, final androidx.compose.foundation.lazy.grid.y yVar, final boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        final androidx.compose.ui.q qVar3;
        androidx.compose.runtime.y1 y1VarW;
        Function2 function2;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-364009763);
        int i5 = 2;
        int i6 = i2 | (i0Var.g(h0Var) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16) | (i0Var.g(yVar) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024);
        int i7 = i3 & 16;
        if (i7 != 0) {
            i4 = i6 | 24576;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i6 | (i0Var.g(qVar2) ? 16384 : 8192);
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            androidx.compose.ui.q qVar4 = i7 != 0 ? androidx.compose.ui.n.b : qVar2;
            kotlinx.coroutines.flow.p0 p0Var = h0Var.f69889a;
            String str = h0Var.f69891d;
            boolean z2 = h0Var.f69892e;
            final androidx.compose.ui.q qVar5 = qVar4;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            int i8 = i4 & 14;
            boolean z3 = i8 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z3 || objU == w0Var) {
                objU = new in.swiggy.android.widget.compose.kit.y(h0Var.t, null, null, 14);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new k1(yVar, i5));
                i0Var.t0(objU2);
            }
            y2 y2Var = (y2) objU2;
            boolean z4 = i8 == 4;
            Object objU3 = i0Var.U();
            if (z4 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.compose.kit.k0(null, y2Var, 15);
                i0Var.t0(objU3);
            }
            in.swiggy.android.widget.compose.kit.k0 k0Var = (in.swiggy.android.widget.compose.kit.k0) objU3;
            if ((((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue()) instanceof in.swiggy.android.widget.im.cross.sell.compose.kit.d) || !z2) {
                i0Var.j0(578350907);
                androidx.compose.ui.q qVarE = n2.e(qVar5, 1.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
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
                aVar.a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var, yVar2, i0Var, 4096 | ((i4 << 6) & 7168));
                i0Var.s(true);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i9 = 0;
                function2 = new Function2(h0Var, aVar, yVar, z, qVar5, i2, i3, i9) { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.n1

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f53813a;
                    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f53814c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f53815d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ boolean f53816e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.q f53817f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ int f53818g;

                    {
                        this.f53813a = i9;
                        this.f53818g = i3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f53813a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(65);
                                t1.d(this.b, this.f53814c, this.f53815d, this.f53816e, this.f53817f, (androidx.compose.runtime.m) obj, iT, this.f53818g);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(65);
                                t1.d(this.b, this.f53814c, this.f53815d, this.f53816e, this.f53817f, (androidx.compose.runtime.m) obj, iT2, this.f53818g);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(541678341);
                i0Var.s(false);
                boolean zG = i0Var.g(str);
                Object objU4 = i0Var.U();
                if (zG || objU4 == w0Var) {
                    objU4 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU4);
                }
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU4;
                Boolean boolValueOf = Boolean.valueOf(z2);
                boolean zG2 = i0Var.g(h1Var);
                Object objU5 = i0Var.U();
                if (zG2 || objU5 == w0Var) {
                    objU5 = new InstamartDiscoveryLandingScreenKt$CollectionWidgetSlot$3$1(h1Var, null);
                    i0Var.t0(objU5);
                }
                androidx.compose.runtime.j.i(boolValueOf, str, (Function2) objU5, i0Var);
                boolean z5 = ((Boolean) h1Var.getValue()).booleanValue() && !z;
                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, androidx.compose.animation.core.a0.b, 2);
                androidx.compose.ui.q qVarE2 = n2.e(qVar5, 1.0f);
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                androidx.compose.animation.o.d(z5, null, androidx.compose.animation.c0.d(w1VarI, 12), androidx.compose.animation.c0.n(w1VarI, 12), null, androidx.compose.runtime.internal.g.d(-1502773189, new androidx.compose.foundation.contextmenu.e(aVar, k0Var, yVar2, y2VarCollectAsStateWithLifecycle, 5), i0Var), i0Var, 196608, 18);
                i0Var = i0Var;
                i0Var.s(true);
                qVar3 = qVar5;
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        qVar3 = qVar2;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i10 = 1;
            function2 = new Function2(h0Var, aVar, yVar, z, qVar3, i2, i3, i10) { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.n1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f53813a;
                public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f53814c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f53815d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f53816e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f53817f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f53818g;

                {
                    this.f53813a = i10;
                    this.f53818g = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f53813a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(65);
                            t1.d(this.b, this.f53814c, this.f53815d, this.f53816e, this.f53817f, (androidx.compose.runtime.m) obj, iT, this.f53818g);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(65);
                            t1.d(this.b, this.f53814c, this.f53815d, this.f53816e, this.f53817f, (androidx.compose.runtime.m) obj, iT2, this.f53818g);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void e(in.swiggy.android.widget.compose.kit.h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.compose.factory.a aVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-693842435);
        int i3 = (i0Var.g(h0Var) ? 4 : 2) | i2 | (i0Var.i(aVar) ? 32 : 16);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.compose.kit.y(h0Var.t, null, null, 14);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) objU;
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            aVar2 = aVar;
            aVar2.a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), new in.swiggy.android.widget.compose.kit.k0(null, null, 31), yVar, i0Var, 4096 | ((i3 << 6) & 7168));
            i0Var.s(true);
        } else {
            aVar2 = aVar;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(h0Var, aVar2, i2, i4);
        }
    }

    public static final void f(g2 g2Var, x1 x1Var, boolean z, androidx.compose.foundation.lazy.grid.y yVar, List list, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2069994337);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(g2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var.g(x1Var) : i0Var.i(x1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(yVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(list) ? 16384 : 8192;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            int i5 = i4 >> 9;
            boolean z2 = (((i5 & 14) ^ 6) > 4 && i0Var.g(yVar)) || (i5 & 6) == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var2) {
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.f87429a = "idle";
                w0Var = w0Var2;
                objU = androidx.compose.runtime.t.h(new g1(yVar, ref$IntRef, ref$IntRef2, ref$ObjectRef, 0));
                i0Var.t0(objU);
            } else {
                w0Var = w0Var2;
            }
            String str = (String) ((y2) objU).getValue();
            boolean zG = ((i4 & 112) == 32 || ((i4 & 64) != 0 && i0Var.g(x1Var))) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | i0Var.g(list);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new qa(x1Var, z, yVar, list, 4));
                i0Var.t0(objU2);
            }
            in.swiggy.android.perfmetrics.i.a(g2Var.S, g2Var.T, (String) ((y2) objU2).getValue(), str, null, i0Var, 0, 16);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.y(g2Var, x1Var, z, yVar, list, i2);
        }
    }

    public static final void g(g2 g2Var, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.q qVar2;
        List list;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1302589738);
        int i3 = i2 | (i0Var2.i(g2Var) ? 4 : 2) | (i0Var2.i(aVar) ? 32 : 16) | 384;
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            x1 x1Var = (x1) FlowExtKt.collectAsStateWithLifecycle(g2Var.V, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7).getValue();
            in.swiggy.android.widget.cart.crouton.compose.kit.l lVar = (in.swiggy.android.widget.cart.crouton.compose.kit.l) FlowExtKt.collectAsStateWithLifecycle(g2Var.A1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7).getValue();
            in.swiggy.android.widget.tooltip.compose.kit.e eVar = (in.swiggy.android.widget.tooltip.compose.kit.e) FlowExtKt.collectAsStateWithLifecycle(g2Var.U3().f53939h, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7).getValue();
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = Executors.newSingleThreadExecutor();
                i0Var2.t0(objU);
            }
            ExecutorService executorService = (ExecutorService) objU;
            boolean zI = i0Var2.i(executorService);
            Object objU2 = i0Var2.U();
            int i4 = 5;
            if (zI || objU2 == w0Var) {
                objU2 = new j0(executorService, i4);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.e(executorService, (Function1) objU2, i0Var2);
            in.swiggy.android.widget.list.paging.c0 c0Var = g2Var.T1;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.instamart.config.s(i4);
                i0Var2.t0(objU3);
            }
            in.swiggy.android.widget.list.paging.j jVarB = in.swiggy.android.widget.list.paging.m.b(c0Var, null, null, (Function0) objU3, null, null, i0Var2, 3080, 59);
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(jVarB.f74685c, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(jVarB.f74686d, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(g2Var.U1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            androidx.compose.foundation.lazy.grid.y yVar = jVarB.b;
            androidx.compose.foundation.lazy.grid.y yVarA = androidx.compose.foundation.lazy.grid.z.a(i0Var2);
            in.swiggy.android.widget.im.cross.sell.compose.factory.k kVar = g2Var.D;
            boolean zI2 = i0Var2.i(g2Var);
            Object objU4 = i0Var2.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new a2(g2Var, 3);
                i0Var2.t0(objU4);
            }
            kVar.a(yVarA, (Function0) objU4, i0Var2, 512);
            w1 w1Var = x1Var instanceof w1 ? (w1) x1Var : null;
            d dVar = w1Var != null ? w1Var.f53915f : null;
            if (dVar == null || (list = dVar.f53647c) == null) {
                list = (kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle.getValue();
            }
            List list2 = list;
            androidx.compose.foundation.lazy.grid.y yVar2 = dVar != null ? yVarA : yVar;
            int iIntValue = ((Number) FlowExtKt.collectAsStateWithLifecycle(g2Var.A0, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7).getValue()).intValue();
            f(g2Var, x1Var, ((Boolean) y2VarCollectAsStateWithLifecycle2.getValue()).booleanValue(), yVar2, list2, i0Var2, i3 & 14);
            i0Var = i0Var2;
            com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-500886911, new o1(executorService, eVar, g2Var, x1Var, jVarB, aVar, yVarA, iIntValue, fVar, lVar, y2VarCollectAsStateWithLifecycle3, 0), i0Var), i0Var, 54);
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(g2Var, aVar, qVar2, fVar, i2);
        }
    }

    public static final void h(androidx.compose.foundation.lazy.grid.h hVar, final List list, final in.swiggy.android.widget.compose.factory.a aVar, final androidx.compose.foundation.lazy.grid.y yVar, final boolean z, final int i2) {
        int size = list.size() - i2;
        final int i3 = 0;
        if (size < 0) {
            size = 0;
        }
        final int i4 = 1;
        hVar.n(size, new Function1() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.l1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i3;
                int i6 = i2;
                List list2 = list;
                int iIntValue = ((Integer) obj).intValue();
                switch (i5) {
                    case 0:
                        return ((b0) list2.get(iIntValue + i6)).b;
                    default:
                        return ((b0) list2.get(iIntValue + i6)).f53632a.n;
                }
            }
        }, null, new Function1() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.l1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                int i6 = i2;
                List list2 = list;
                int iIntValue = ((Integer) obj).intValue();
                switch (i5) {
                    case 0:
                        return ((b0) list2.get(iIntValue + i6)).b;
                    default:
                        return ((b0) list2.get(iIntValue + i6)).f53632a.n;
                }
            }
        }, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.m1
            @Override // kotlin.jvm.functions.d
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                int i5;
                androidx.compose.foundation.lazy.grid.j jVar = (androidx.compose.foundation.lazy.grid.j) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                jVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    i5 = (((androidx.compose.runtime.i0) mVar).g(jVar) ? 4 : 2) | iIntValue2;
                } else {
                    i5 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i5 |= ((androidx.compose.runtime.i0) mVar).e(iIntValue) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(i5 & 1, (i5 & 147) != 146)) {
                    in.swiggy.android.widget.compose.kit.h0 h0Var = ((b0) list.get(i2 + iIntValue)).f53632a;
                    boolean z2 = h0Var.f69892e;
                    androidx.compose.ui.q qVarA = androidx.compose.ui.n.b;
                    if (z2) {
                        qVarA = androidx.compose.foundation.lazy.grid.j.a(qVarA, null, androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6));
                    }
                    t1.d(h0Var, aVar, yVar, z, qVarA, i0Var, 64, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            }
        }, true, -1725344469));
    }
}
