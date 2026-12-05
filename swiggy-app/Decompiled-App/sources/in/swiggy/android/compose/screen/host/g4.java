package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.widget.compose.kit.LazyCacheWindow;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g4 {
    public static final void a(final yh yhVar, final in.swiggy.android.widget.compose.factory.a aVar, final androidx.compose.foundation.lazy.grid.y yVar, Map map, final int i2, final int i3, final androidx.compose.ui.graphics.a0 a0Var, final androidx.compose.foundation.layout.c2 c2Var, final float f2, final Function1 function1, androidx.compose.runtime.m mVar, final int i4) {
        final Map map2;
        androidx.compose.runtime.i0 i0Var;
        Map mapC;
        long jA;
        in.swiggy.android.widget.list.paging.c0 c0Var = yhVar.f35956a;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1721036016);
        int i5 = i4 | (i0Var2.i(yhVar) ? 4 : 2) | (i0Var2.i(aVar) ? 32 : 16) | (i0Var2.g(yVar) ? 256 : 128) | 3072 | (i0Var2.e(i2) ? 16384 : 8192) | (i0Var2.e(i3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.g(a0Var) ? 1048576 : 524288) | (i0Var2.g(c2Var) ? 8388608 : 4194304) | (i0Var2.d(f2) ? 67108864 : 33554432);
        if (i0Var2.Z(i5 & 1, (306783379 & i5) != 306783378)) {
            i0Var2.e0();
            if ((i4 & 1) == 0 || i0Var2.F()) {
                mapC = kotlin.collections.p0.c();
            } else {
                i0Var2.c0();
                mapC = map;
            }
            i0Var2.t();
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
            Object objU = i0Var2.U();
            final int i6 = 0;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.p(0);
                i0Var2.t0(objU);
            }
            final androidx.compose.runtime.g1 g1Var = (androidx.compose.runtime.g1) objU;
            boolean zG = ((i5 & 57344) == 16384) | i0Var2.g(dVar);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new com.moengage.pushbase.internal.r(g1Var, i2, dVar, 3);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.k((Function0) objU2, i0Var2);
            final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(c0Var.A, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            final androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(c0Var.F, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            boolean zG2 = i0Var2.g((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle.getValue());
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = in.swiggy.android.widget.compose.kit.e.h((kotlinx.collections.immutable.b) y2VarCollectAsStateWithLifecycle.getValue());
                i0Var2.t0(objU3);
            }
            final List list = (List) objU3;
            boolean zG3 = i0Var2.g(list);
            Object objU4 = i0Var2.U();
            if (zG3 || objU4 == w0Var) {
                List list2 = list;
                int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(list2, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((in.swiggy.android.widget.compose.kit.b1) it.next()).b), androidx.compose.runtime.j.o(1.0f));
                }
                i0Var2.t0(linkedHashMap);
                objU4 = linkedHashMap;
            }
            final Map map3 = (Map) objU4;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = new LinkedHashMap();
                i0Var2.t0(objU5);
            }
            final Map map4 = (Map) objU5;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var) {
                objU6 = androidx.compose.runtime.j.p(0);
                i0Var2.t0(objU6);
            }
            final androidx.compose.runtime.g1 g1Var2 = (androidx.compose.runtime.g1) objU6;
            boolean zG4 = i0Var2.g(list);
            Object objU7 = i0Var2.U();
            Object obj = objU7;
            if (zG4 || objU7 == w0Var) {
                List<in.swiggy.android.widget.compose.kit.b1> list3 = list;
                int iA2 = kotlin.collections.o0.a(kotlin.collections.b0.q(list3, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
                for (in.swiggy.android.widget.compose.kit.b1 b1Var : list3) {
                    linkedHashMap2.put(Integer.valueOf(b1Var.b), b1Var.f69851c);
                }
                i0Var2.t0(linkedHashMap2);
                obj = linkedHashMap2;
            }
            final Map map5 = (Map) obj;
            in.swiggy.android.widget.list.paging.c0 c0Var2 = yhVar.f35956a;
            LazyCacheWindow lazyCacheWindow = LazyCacheWindow.Collection;
            Object objU8 = i0Var2.U();
            if (objU8 == w0Var) {
                objU8 = new Function0() { // from class: in.swiggy.android.compose.screen.host.t3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7;
                        int i8 = i6;
                        androidx.compose.runtime.g1 g1Var3 = g1Var;
                        switch (i8) {
                            case 0:
                                i7 = ((androidx.compose.runtime.s2) g1Var3).i();
                                break;
                            default:
                                i7 = ((androidx.compose.runtime.s2) g1Var3).i();
                                break;
                        }
                        return Integer.valueOf(i7);
                    }
                };
                i0Var2.t0(objU8);
            }
            Function0 function0 = (Function0) objU8;
            boolean zG5 = i0Var2.g(dVar);
            Object objU9 = i0Var2.U();
            if (zG5 || objU9 == w0Var) {
                objU9 = new i2(dVar, 1);
                i0Var2.t0(objU9);
            }
            Function0 function2 = (Function0) objU9;
            Object objU10 = i0Var2.U();
            if (objU10 == w0Var) {
                final int i7 = 1;
                objU10 = new Function0() { // from class: in.swiggy.android.compose.screen.host.t3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i8;
                        int i9 = i7;
                        androidx.compose.runtime.g1 g1Var3 = g1Var2;
                        switch (i9) {
                            case 0:
                                i8 = ((androidx.compose.runtime.s2) g1Var3).i();
                                break;
                            default:
                                i8 = ((androidx.compose.runtime.s2) g1Var3).i();
                                break;
                        }
                        return Integer.valueOf(i8);
                    }
                };
                i0Var2.t0(objU10);
            }
            final in.swiggy.android.widget.list.paging.j jVarB = in.swiggy.android.widget.list.paging.m.b(c0Var2, lazyCacheWindow, yVar, function0, map4, function2, i0Var2, (i5 & 896) | 1575992, 0);
            final in.swiggy.android.widget.compose.kit.k0 k0Var = new in.swiggy.android.widget.compose.kit.k0(null, null, 31);
            final float fN0 = dVar.n0(i3 < 0 ? 0 : i3);
            if (a0Var == null) {
                i0Var2.j0(353323649);
                i0Var2.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(353322471);
                i0Var2.s(false);
                jA = a0Var.f7017a;
            }
            Object objU11 = i0Var2.U();
            if (objU11 == w0Var) {
                objU11 = Executors.newSingleThreadExecutor();
                i0Var2.t0(objU11);
            }
            final long j2 = jA;
            final Map map6 = mapC;
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            androidx.compose.runtime.j.a(androidx.compose.foundation.text.s.f5033a.a((ExecutorService) objU11), androidx.compose.runtime.internal.g.d(563171376, new Function2() { // from class: in.swiggy.android.compose.screen.host.u3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    final Map map7;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.runtime.y2 y2Var = y2VarCollectAsStateWithLifecycle2;
                        boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
                        in.swiggy.android.widget.list.paging.j jVar = jVarB;
                        boolean zG6 = i0Var4.g(jVar);
                        Object objU12 = i0Var4.U();
                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zG6 || objU12 == w0Var2) {
                            objU12 = new w3(jVar, 0);
                            i0Var4.t0(objU12);
                        }
                        androidx.compose.material.pullrefresh.g gVarT = in.swiggy.android.commons.utils.c.T(zBooleanValue, (Function0) objU12, i0Var4, 0);
                        androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var4);
                        boolean zI = i0Var4.i(gVarT) | i0Var4.g(h1VarW);
                        Object objU13 = i0Var4.U();
                        if (zI || objU13 == w0Var2) {
                            objU13 = new DynamicWidgetScreenKt$DynamicWidgetScreen$3$1$1(gVarT, h1VarW, null);
                            i0Var4.t0(objU13);
                        }
                        androidx.compose.runtime.j.g(i0Var4, gVarT, (Function2) objU13);
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.material.pullrefresh.e.a(in.swiggy.android.widget.compose.kit.e.l(nVar), gVarT, true).then(androidx.compose.foundation.layout.n2.f3607c), j2, androidx.compose.ui.graphics.i0.b);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarD);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function3 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function3);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
                        final Map map8 = map6;
                        boolean zG7 = i0Var4.g(map8);
                        Object objU14 = i0Var4.U();
                        if (zG7 || objU14 == w0Var2) {
                            Collection collectionValues = map8.values();
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = collectionValues.iterator();
                            while (it2.hasNext()) {
                                it2.next();
                            }
                            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                            Iterator it3 = arrayList.iterator();
                            if (it3.hasNext()) {
                                it3.next().getClass();
                                defpackage.e.c();
                                return null;
                            }
                            Iterator it4 = arrayList2.iterator();
                            int i8 = 1;
                            while (it4.hasNext()) {
                                int iIntValue2 = ((Number) it4.next()).intValue();
                                int i9 = i8;
                                int i10 = iIntValue2;
                                while (i10 != 0) {
                                    int i11 = i9 % i10;
                                    i9 = i10;
                                    i10 = i11;
                                }
                                i8 = (i8 / i9) * iIntValue2;
                            }
                            objU14 = Integer.valueOf(i8);
                            i0Var4.t0(objU14);
                        }
                        final int iIntValue3 = ((Number) objU14).intValue();
                        androidx.compose.foundation.lazy.grid.a aVar2 = new androidx.compose.foundation.lazy.grid.a(iIntValue3);
                        androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, new androidx.appcompat.app.c0(false));
                        androidx.compose.foundation.lazy.grid.y yVar2 = jVar.b;
                        final androidx.compose.runtime.y2 y2Var2 = y2VarCollectAsStateWithLifecycle;
                        boolean zG8 = i0Var4.g(y2Var2) | i0Var4.e(iIntValue3) | i0Var4.i(map8);
                        Map map9 = map4;
                        boolean zI2 = zG8 | i0Var4.i(map9);
                        final Map map10 = map5;
                        boolean zI3 = zI2 | i0Var4.i(map10);
                        final in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                        boolean zI4 = zI3 | i0Var4.i(aVar3);
                        final in.swiggy.android.widget.compose.kit.k0 k0Var2 = k0Var;
                        boolean zG9 = zI4 | i0Var4.g(k0Var2);
                        Object objU15 = i0Var4.U();
                        if (zG9 || objU15 == w0Var2) {
                            map7 = map9;
                            objU15 = new Function1() { // from class: in.swiggy.android.compose.screen.host.x3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    androidx.compose.foundation.lazy.grid.h hVar2 = (androidx.compose.foundation.lazy.grid.h) obj4;
                                    hVar2.getClass();
                                    kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) y2Var2.getValue();
                                    hVar2.n(bVar.size(), new ne(new in.swiggy.android.accounts.components.ui.header.f(23), bVar, 1), new b4(new androidx.compose.animation.graphics.vector.n(iIntValue3, map8), bVar, 0), new a4(bVar, 1), new androidx.compose.runtime.internal.f(new c4(bVar, map10, aVar3, k0Var2, map7), true, -1942245546));
                                    return Unit.f87273a;
                                }
                            };
                            i0Var4.t0(objU15);
                        } else {
                            map7 = map9;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.c(aVar2, null, yVar2, c2Var, hVar, null, null, false, null, (Function1) objU15, i0Var4, 196608, 978);
                        Object objU16 = i0Var4.U();
                        if (objU16 == w0Var2) {
                            objU16 = new y3(g1Var2, 0);
                            i0Var4.t0(objU16);
                        }
                        androidx.compose.foundation.lazy.grid.y yVar3 = jVar.b;
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.b;
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                        g4.c(list, map3, map7, (Function1) objU16, yVar3, i2, fN0, aVar3, k0Var2, wVar.a(nVar, gVar2), i0Var4, 16780288);
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.f3607c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode2 = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarO);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function4 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function4);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, z0VarD2, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var4, kVarM2, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var4, qVarD3, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.material.pullrefresh.d.b(((Boolean) y2Var.getValue()).booleanValue(), gVarT, wVar.a(nVar, gVar2), 0L, in.swiggy.android.dls.compose.theme.a.f44644a, i0Var4, 64);
                        i0Var4.s(true);
                        i0Var4.s(true);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var3), i0Var3, 56);
            map2 = map6;
            i0Var = i0Var3;
        } else {
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            i0Var4.c0();
            map2 = map;
            i0Var = i0Var4;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(aVar, yVar, map2, i2, i3, a0Var, c2Var, f2, function1, i4) { // from class: in.swiggy.android.compose.screen.host.v3
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f35769c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Map f35770d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f35771e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f35772f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.a0 f35773g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.layout.c2 f35774h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ float f35775i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function1 f35776j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT = androidx.compose.runtime.j.t(805306433);
                    g4.a(this.f35768a, this.b, this.f35769c, this.f35770d, this.f35771e, this.f35772f, this.f35773g, this.f35774h, this.f35775i, this.f35776j, (androidx.compose.runtime.m) obj2, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(in.swiggy.android.widget.compose.kit.h0 h0Var, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.widget.compose.kit.k0 k0Var, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.compose.kit.k0 k0Var2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2021768879);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(h0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            k0Var2 = k0Var;
            i3 |= i0Var.g(k0Var2) ? 256 : 128;
        } else {
            k0Var2 = k0Var;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean z2 = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.compose.kit.y(new eg(h0Var, 2), null, null, 14);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) objU;
            androidx.compose.ui.q qVarThen = z ? qVar.then(in.swiggy.android.widget.compose.kit.d0.a(h0Var, null, null, 7)) : qVar;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            aVar.a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var2, yVar, i0Var, ((i3 >> 3) & 112) | 4096 | ((i3 << 6) & 7168));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.y(h0Var, aVar, k0Var, z, qVar, i2);
        }
    }

    public static final void c(final List list, final Map map, Map map2, final Function1 function1, final androidx.compose.foundation.lazy.grid.y yVar, final int i2, final float f2, final in.swiggy.android.widget.compose.factory.a aVar, final in.swiggy.android.widget.compose.kit.k0 k0Var, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i3) {
        Map map3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1194294973);
        int i4 = i3 | (i0Var.i(list) ? 4 : 2) | (i0Var.i(map) ? 32 : 16) | (i0Var.i(map2) ? 256 : 128) | (i0Var.g(yVar) ? 16384 : 8192) | (i0Var.e(i2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.d(f2) ? 1048576 : 524288) | (i0Var.i(aVar) ? 8388608 : 4194304) | (i0Var.g(k0Var) ? 67108864 : 33554432) | (i0Var.g(qVar) ? 536870912 : 268435456);
        if (i0Var.Z(i4 & 1, (i4 & 306783379) != 306783378)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(EmptyList.f87280a);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new o3(function1, h1Var, 0);
                i0Var.t0(objU2);
            }
            int i5 = i4 >> 9;
            int i6 = i4 << 6;
            d(list, yVar, i2, map, map2, (Function1) objU2, i0Var, (i6 & 7168) | (i4 & 14) | (i5 & 112) | (i5 & 896) | (i6 & 57344));
            map3 = map2;
            i0Var = i0Var;
            if (((List) h1Var.getValue()).isEmpty()) {
                i0Var.j0(255916159);
                i0Var.s(false);
            } else {
                i0Var.j0(268723778);
                int size = ((List) h1Var.getValue()).size();
                b bVar = (b) CollectionsKt.p0((List) h1Var.getValue());
                float f3 = size == 1 ? bVar != null ? bVar.f34656d : 0.0f : 0.0f;
                androidx.compose.runtime.w0 w0Var2 = w0Var;
                boolean z = false;
                androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
                androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
                androidx.compose.ui.q qVarE2 = androidx.compose.ui.draw.n.e(qVarE, 8.0f, u0Var, false, 0L, 0L, 24);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE2, wVar.Q1(), u0Var);
                Object objU3 = i0Var.U();
                if (objU3 == w0Var2) {
                    objU3 = new p3(0, function1);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.layout.k.o(androidx.compose.ui.layout.f0.h(qVarD, (Function1) objU3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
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
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(2007997342);
                for (b bVar2 : (List) h1Var.getValue()) {
                    in.swiggy.android.widget.compose.kit.h0 h0Var = bVar2.f34654a;
                    in.swiggy.android.widget.compose.kit.a1 a1Var = bVar2.f34657e;
                    boolean z2 = k0Var.f69917a;
                    String str = k0Var.b;
                    List list2 = k0Var.f69918c;
                    androidx.compose.runtime.y2 y2Var = k0Var.f69920e;
                    list2.getClass();
                    y2Var.getClass();
                    in.swiggy.android.widget.compose.kit.k0 k0Var2 = new in.swiggy.android.widget.compose.kit.k0(z2, str, list2, a1Var, y2Var);
                    boolean zI = i0Var.i(map3) | i0Var.g(bVar2);
                    Object objU4 = i0Var.U();
                    if (zI || objU4 == w0Var2) {
                        objU4 = new t7(5, map3, bVar2);
                        i0Var.t0(objU4);
                    }
                    b(h0Var, aVar, k0Var2, false, androidx.compose.ui.layout.f0.h(androidx.compose.ui.n.b, (Function1) objU4), i0Var, 3136 | ((i4 >> 18) & 112));
                    w0Var2 = w0Var2;
                    z = z;
                }
                boolean z3 = z;
                androidx.appcompat.widget.a1.x(i0Var, z3, true, z3);
            }
        } else {
            map3 = map2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final Map map4 = map3;
            y1VarW.f6839d = new Function2(list, map, map4, function1, yVar, i2, f2, aVar, k0Var, qVar, i3) { // from class: in.swiggy.android.compose.screen.host.q3

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f35438a;
                public final /* synthetic */ Map b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Map f35439c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f35440d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f35441e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f35442f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f35443g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f35444h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.kit.k0 f35445i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f35446j;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(16780289);
                    g4.c(this.f35438a, this.b, this.f35439c, this.f35440d, this.f35441e, this.f35442f, this.f35443g, this.f35444h, this.f35445i, this.f35446j, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(List list, androidx.compose.foundation.lazy.grid.y yVar, int i2, Map map, Map map2, Function1 function1, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        int i5;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(250514917);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.i(list) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 = i2;
            i4 |= i0Var.e(i5) ? 256 : 128;
        } else {
            i5 = i2;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.i(map) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.i(map2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var);
            Object[] objArr = {list, yVar, Integer.valueOf(i5), map, map2};
            boolean zI = ((i4 & 112) == 32) | i0Var.i(list) | i0Var.g(h1VarW) | ((i4 & 896) == 256) | i0Var.i(map) | i0Var.i(map2);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                DynamicWidgetScreenKt$SyncStickySlotState$1$1 dynamicWidgetScreenKt$SyncStickySlotState$1$1 = new DynamicWidgetScreenKt$SyncStickySlotState$1$1(list, h1VarW, yVar, i5, map, map2, null);
                i0Var.t0(dynamicWidgetScreenKt$SyncStickySlotState$1$1);
                objU = dynamicWidgetScreenKt$SyncStickySlotState$1$1;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU, i0Var);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r3(list, yVar, i2, map, map2, function1, i3);
        }
    }
}
