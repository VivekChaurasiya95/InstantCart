package in.swiggy.android.compose.search.screen;

import android.content.Context;
import androidx.compose.animation.core.d1;
import androidx.compose.animation.core.j0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.result.filters.n0;
import in.swiggy.android.compose.search.result.filters.q0;
import in.swiggy.android.compose.search.result.filters.s0;
import in.swiggy.android.compose.search.result.filters.t0;
import in.swiggy.android.compose.search.result.overlays.p0;
import in.swiggy.android.widget.compose.kit.a1;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.y0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.x f37435a = new androidx.compose.runtime.x(new m(0));

    public static final void a(in.swiggy.android.compose.search.result.f0 f0Var, w wVar, in.swiggy.android.compose.search.result.overlays.f fVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.compose.search.result.overlays.f fVar2;
        boolean z;
        Object j0Var;
        kotlinx.coroutines.d0 d0Var;
        in.swiggy.android.compose.search.result.b0 b0Var;
        final Function0 function0;
        fVar.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-864096807);
        int i4 = i2 & 6;
        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
        if (i4 == 0) {
            i3 = (i0Var.g(wVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(f0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(wVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            fVar2 = fVar;
            i3 |= i0Var.g(fVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            fVar2 = fVar;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z2 = wVar.f37438d;
            final androidx.compose.foundation.lazy.d0 d0Var2 = wVar.f37436a;
            final f fVar3 = wVar.b;
            h1 h1VarW = androidx.compose.runtime.t.w(f0Var, i0Var);
            h1 h1VarW2 = androidx.compose.runtime.t.w(Boolean.valueOf(z2), i0Var);
            final h1 h1VarW3 = androidx.compose.runtime.t.w(function1, i0Var);
            y2 y2Var = (y2) i0Var.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            kotlinx.coroutines.d0 d0Var3 = (kotlinx.coroutines.d0) objU;
            if (!z2 || f0Var == null) {
                z = false;
                i0Var.j0(1692611113);
            } else {
                i0Var.j0(1726714244);
                in.swiggy.android.compose.search.result.b0 b0Var2 = f0Var.f36592c;
                boolean zG = i0Var.g(y2Var) | i0Var.g(h1VarW2) | i0Var.g(h1VarW) | i0Var.i(b0Var2);
                int i5 = i3;
                Object objU2 = i0Var.U();
                if (zG || objU2 == w0Var) {
                    d0Var = d0Var3;
                    j0Var = new j0(y2Var, b0Var2, h1VarW2, h1VarW, 17);
                    b0Var = b0Var2;
                    i0Var.t0(j0Var);
                } else {
                    b0Var = b0Var2;
                    d0Var = d0Var3;
                    j0Var = objU2;
                }
                Function0 function2 = (Function0) j0Var;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(wVar2.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h), "back_to_top_container"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) i0Var.k(f37435a)).f8729a, 7);
                boolean zI = i0Var.i(d0Var) | i0Var.g(function2) | i0Var.g(d0Var2) | i0Var.g(h1VarW3) | i0Var.i(b0Var) | i0Var.i(fVar3);
                Object objU3 = i0Var.U();
                if (zI || objU3 == w0Var) {
                    function0 = function2;
                    final kotlinx.coroutines.d0 d0Var4 = d0Var;
                    final in.swiggy.android.compose.search.result.b0 b0Var3 = b0Var;
                    Function0 function3 = new Function0() { // from class: in.swiggy.android.compose.search.screen.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            kotlinx.coroutines.n.w(d0Var4, null, null, new SearchResultContentKt$SearchResultBackToTop$1$1$1(function0, d0Var2, b0Var3, fVar3, h1VarW3, null), 3);
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(function3);
                    objU3 = function3;
                } else {
                    function0 = function2;
                }
                p0.e(fVar2, (Function0) objU3, qVarO, function0, i0Var, (i5 >> 9) & 14);
                z = false;
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 15, f0Var, wVar, fVar, function1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:164:0x020b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0213  */
    /* JADX WARN: Code duplicated, block: B:174:0x027f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0283  */
    /* JADX WARN: Code duplicated, block: B:183:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:188:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x02d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:230:0x0425  */
    /* JADX WARN: Code duplicated, block: B:232:0x042b  */
    /* JADX WARN: Code duplicated, block: B:288:0x0560  */
    /* JADX WARN: Code duplicated, block: B:309:0x0591  */
    /* JADX WARN: Code duplicated, block: B:346:0x0790  */
    /* JADX WARN: Code duplicated, block: B:348:0x079c  */
    /* JADX WARN: Code duplicated, block: B:351:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:353:? A[RETURN, SYNTHETIC] */
    public static final void b(final in.swiggy.android.compose.search.result.f0 f0Var, final boolean z, final List list, final in.swiggy.android.compose.search.result.loading.g gVar, final boolean z2, final float f2, final w wVar, final float f3, final androidx.compose.foundation.lazy.d0 d0Var, final in.swiggy.android.widget.compose.factory.a aVar, final h0 h0Var, final boolean z3, final boolean z4, final boolean z5, final in.swiggy.android.compose.search.result.filters.a aVar2, final boolean z6, final Function0 function0, final Function1 function1, final androidx.compose.ui.q qVar, final Function2 function2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.foundation.lazy.d0 d0Var2;
        int i5;
        boolean z7;
        i0 i0Var;
        y1 y1VarW;
        final float f4;
        k0 k0Var;
        boolean z8;
        long jA;
        Function0 function3;
        boolean z9;
        boolean z10;
        boolean z11;
        i0 i0Var2;
        boolean z12;
        boolean z13;
        boolean z14;
        Set setE;
        y2 y2VarCollectAsStateWithLifecycle;
        y2 y2VarCollectAsStateWithLifecycle2;
        boolean z15;
        boolean z16;
        float f5;
        in.swiggy.android.compose.search.result.filters.i0 i0Var3;
        w wVar2;
        boolean z17;
        androidx.compose.ui.n nVar;
        int i6;
        in.swiggy.android.compose.search.result.filters.h0 h0Var2;
        Map map;
        in.swiggy.android.compose.search.result.filters.h0 h0Var3;
        boolean z18;
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(-1598078849);
        if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var4.i(f0Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var4.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var4.i(list) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? i0Var4.g(gVar) : i0Var4.i(gVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var4.h(z2) ? 16384 : 8192;
        }
        int i7 = i2 & 196608;
        int i8 = Streams.DEFAULT_BUFFER_SIZE;
        if (i7 == 0) {
            i4 |= i0Var4.d(f2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var4.i(wVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var4.d(f3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            d0Var2 = d0Var;
            i4 |= i0Var4.g(d0Var2) ? 67108864 : 33554432;
        } else {
            d0Var2 = d0Var;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var4.i(aVar) ? 536870912 : 268435456;
        }
        int i9 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var4.g(h0Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var4.h(z3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var4.h(z4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var4.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var4.h(z5) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if ((262144 & i3) == 0 ? i0Var4.g(aVar2) : i0Var4.i(aVar2)) {
                i8 = 131072;
            }
            i5 |= i8;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= i0Var4.h(z6) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= i0Var4.i(function0) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= i0Var4.i(function1) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= i0Var4.g(qVar) ? 536870912 : 268435456;
        }
        int i10 = i5;
        int i11 = i0Var4.i(function2) ? 4 : 2;
        if ((i9 & 306783379) == 306783378 && (i10 & 306783379) == 306783378) {
            if ((i11 & 3) == 2) {
                z7 = false;
            }
            if (i0Var4.Z(i9 & 1, z7)) {
                f4 = f2 + f3;
                k0Var = n2.f3607c;
                androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar.then(k0Var), "search_results");
                if (f0Var == null && f0Var.f36595f) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (!z8 || z) {
                    i0Var4.j0(1346602719);
                    i0Var4.j0(468356887);
                    jA = com.airbnb.lottie.compose.a.a(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else {
                    i0Var4.j0(1346676189);
                    i0Var4.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var4.s(false);
                    jA = wVar3.r0();
                    i0Var4.s(false);
                }
                long j2 = jA;
                u0 u0Var = androidx.compose.ui.graphics.i0.b;
                androidx.compose.ui.q qVarJ2 = a.j(androidx.compose.foundation.p.d(qVarJ, j2, u0Var), function0);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarJ2);
                androidx.compose.ui.node.g.N0.getClass();
                function3 = androidx.compose.ui.node.f.b;
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function3);
                } else {
                    i0Var4.w0();
                }
                Function2 function4 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var4, z0VarD, function4);
                Function2 function5 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var4, kVarM, function5);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function6 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var4, numValueOf, function6);
                Function1 function7 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var4, function7);
                Function2 function8 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var4, qVarD, function8);
                if (f0Var == null && f0Var.f36595f && f0Var.f36592c.E) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (f0Var != null) {
                    z10 = z9;
                    z11 = f0Var.f36595f;
                    if ((z11 || z10) && !z) {
                        i0Var2 = i0Var4;
                        z12 = true;
                        if (f0Var == null && (f0Var.f36594e != null || f0Var.f36600k)) {
                            i0Var2.j0(517741447);
                            h0 h0Var4 = (h0) CollectionsKt.p0(list);
                            if (h0Var4 == null) {
                                i0Var2.j0(-1129884326);
                            } else {
                                i0Var2.j0(-1129884325);
                                in.swiggy.android.widget.slot.list.compose.b.a(h0Var4, aVar, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "no_results_found_tv"), null, i0Var2, (i9 >> 24) & 112, 8);
                            }
                            i0Var2.s(false);
                            i0Var2.s(false);
                        } else if (z10) {
                            i0Var2.j0(-1129393688);
                            final androidx.compose.foundation.lazy.d0 d0Var3 = d0Var2;
                            i0Var = i0Var2;
                            z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(1116118526, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.screen.q
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Set setE2;
                                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    yVar.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                                    }
                                    i0 i0Var5 = (i0) mVar2;
                                    if (i0Var5.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        float fC = yVar.c() / 2.0f;
                                        k0 k0Var2 = n2.f3607c;
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var5, 0);
                                        int iHashCode2 = Long.hashCode(i0Var5.T);
                                        androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, k0Var2);
                                        androidx.compose.ui.node.g.N0.getClass();
                                        Function0 function9 = androidx.compose.ui.node.f.b;
                                        i0Var5.n0();
                                        if (i0Var5.S) {
                                            i0Var5.l(function9);
                                        } else {
                                            i0Var5.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var5, a0VarA, androidx.compose.ui.node.f.f7797g);
                                        androidx.compose.runtime.j.r(i0Var5, kVarM2, androidx.compose.ui.node.f.f7796f);
                                        androidx.compose.runtime.j.r(i0Var5, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                        androidx.compose.runtime.j.q(i0Var5, androidx.compose.ui.node.f.f7801k);
                                        androidx.compose.runtime.j.r(i0Var5, qVarD2, androidx.compose.ui.node.f.f7794d);
                                        if (z4) {
                                            h0 h0Var5 = h0Var;
                                            setE2 = y0.e(h0Var5 != null ? h0Var5.f69896i : null);
                                        } else {
                                            setE2 = EmptySet.f87282a;
                                        }
                                        Set set = setE2;
                                        c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                        androidx.compose.ui.q qVarI = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 1, n2.e(nVar2, 1.0f));
                                        Object objU = i0Var5.U();
                                        if (objU == androidx.compose.runtime.l.f6605a) {
                                            objU = new yf(7);
                                            i0Var5.t0(objU);
                                        }
                                        List list2 = list;
                                        in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                        com.google.android.gms.ads.y.f(list2, aVar3, qVarI, d0Var3, (Function2) objU, c2VarC, set, i0Var5, 24576, 0);
                                        in.swiggy.android.compose.search.result.loading.g gVar2 = gVar;
                                        if (gVar2 == null) {
                                            i0Var5.j0(-1494860184);
                                        } else {
                                            i0Var5.j0(-1494860183);
                                            if (gVar2 instanceof in.swiggy.android.compose.search.result.loading.e) {
                                                i0Var5.j0(-296031752);
                                                in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar2).f36914a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar2, 1.0f)), "post_shimmer_anim_view"), null, i0Var5, 0, 8);
                                                i0Var5.s(false);
                                            } else if (gVar2 instanceof in.swiggy.android.compose.search.result.loading.d) {
                                                i0Var5.j0(-296020232);
                                                in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar2).f36913a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar2, 1.0f)), "post_shimmer_anim_view"), null, i0Var5, 0, 8);
                                                i0Var5.s(false);
                                            } else {
                                                if (!(gVar2 instanceof in.swiggy.android.compose.search.result.loading.f)) {
                                                    throw defpackage.w.y(-296033227, i0Var5, false);
                                                }
                                                i0Var5.j0(-296008883);
                                                coil3.svg.internal.a.d(((in.swiggy.android.compose.search.result.loading.f) gVar2).f36915a, androidx.compose.foundation.layout.b0.a(n2.e(nVar2, 1.0f)), i0Var5, 0);
                                                i0Var5.s(false);
                                            }
                                        }
                                        i0Var5.s(false);
                                        i0Var5.s(true);
                                    } else {
                                        i0Var5.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var2), i0Var, 3078, 6);
                            i0Var.s(false);
                            z14 = z12;
                        } else {
                            i0Var = i0Var2;
                            if (f0Var != null || list.isEmpty() || f0Var.f36595f) {
                                z13 = false;
                                z14 = true;
                                i0Var.j0(-1168744995);
                            } else {
                                i0Var.j0(-1126874194);
                                if (z4) {
                                    setE = y0.e(h0Var != null ? h0Var.f69896i : null);
                                } else {
                                    setE = EmptySet.f87282a;
                                }
                                Set set = setE;
                                c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_180dp), 5);
                                Object objU = i0Var.U();
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (objU == w0Var) {
                                    objU = new yf(6);
                                    i0Var.t0(objU);
                                }
                                int i12 = (i9 >> 24) & 112;
                                com.google.android.gms.ads.y.f(list, aVar, k0Var, d0Var, (Function2) objU, c2VarC, set, i0Var, ((i9 >> 6) & 14) | 24960 | i12 | ((i9 >> 15) & 7168), 0);
                                i0Var = i0Var;
                                if (function2 == null) {
                                    i0Var.j0(-1125483628);
                                } else {
                                    i0Var.j0(517883405);
                                    function2.invoke(i0Var, Integer.valueOf(i11 & 14));
                                }
                                i0Var.s(false);
                                if (z3) {
                                    i0Var.j0(517891383);
                                    if (h0Var == null) {
                                        i0Var.j0(-1125236310);
                                        i0Var.s(false);
                                        z13 = false;
                                        z14 = true;
                                    } else {
                                        i0Var.j0(-1125236309);
                                        in.swiggy.android.compose.search.result.filters.i0 i0Var5 = f0Var.f36601l;
                                        in.swiggy.android.compose.search.result.filters.i0 i0Var6 = f0Var.f36602m;
                                        kotlinx.coroutines.flow.e0 e0Var = i0Var5 != null ? i0Var5.f36747i : null;
                                        if (e0Var == null) {
                                            i0Var.j0(-1058458944);
                                            i0Var.s(false);
                                            y2VarCollectAsStateWithLifecycle = null;
                                        } else {
                                            i0Var.j0(2044066145);
                                            y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                                            i0Var.s(false);
                                        }
                                        kotlinx.coroutines.flow.e0 e0Var2 = i0Var6 != null ? i0Var6.f36747i : null;
                                        if (e0Var2 == null) {
                                            i0Var.j0(-1058361728);
                                            i0Var.s(false);
                                            y2VarCollectAsStateWithLifecycle2 = null;
                                        } else {
                                            i0Var.j0(2044069281);
                                            y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(e0Var2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                                            i0Var.s(false);
                                        }
                                        boolean z19 = ((Boolean) wVar.f37444j.b.getValue()).booleanValue() && !z5;
                                        if (z19) {
                                            if ((y2VarCollectAsStateWithLifecycle == null || (h0Var3 = (in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle.getValue()) == null || !h0Var3.f36734j) ? false : true) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                        } else {
                                            z15 = false;
                                        }
                                        if (z19) {
                                            in.swiggy.android.compose.search.result.b0 b0Var = f0Var.f36592c;
                                            if ((b0Var == null || (map = b0Var.D) == null || !(map.isEmpty() ^ true)) ? false : true) {
                                                if (!((y2VarCollectAsStateWithLifecycle2 == null || (h0Var2 = (in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle2.getValue()) == null || !h0Var2.f36734j) ? false : true) || z6) {
                                                    z16 = false;
                                                } else {
                                                    z16 = true;
                                                }
                                            } else {
                                                z16 = false;
                                            }
                                        } else {
                                            z16 = false;
                                        }
                                        androidx.compose.ui.graphics.z0 z0VarD2 = (z15 || z16) ? androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 3) : u0Var;
                                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.b;
                                        androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3660a;
                                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.o(n2.e(wVar4.a(nVar2, gVar2), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 6.0f, z0VarD2, false, 0L, 0L, 28), z0VarD2);
                                        i0Var.j0(468356887);
                                        in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var.s(false);
                                        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, wVar5.Q1(), u0Var);
                                        Object objU2 = i0Var.U();
                                        if (objU2 == w0Var) {
                                            objU2 = androidx.camera.camera2.internal.l.e(i0Var);
                                        }
                                        androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                                        Object objU3 = i0Var.U();
                                        if (objU3 == w0Var) {
                                            objU3 = new m(1);
                                            i0Var.t0(objU3);
                                        }
                                        androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarD2, lVar, null, false, null, null, (Function0) objU3, 28);
                                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                                        int iHashCode2 = Long.hashCode(i0Var.T);
                                        androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarI);
                                        i0Var.n0();
                                        if (i0Var.S) {
                                            i0Var.l(function3);
                                        } else {
                                            i0Var.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
                                        androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
                                        androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
                                        androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
                                        in.swiggy.android.widget.slot.list.compose.b.a(h0Var, aVar, n2.e(nVar2, 1.0f), new in.swiggy.android.widget.compose.kit.k0(new a1(wVar.f37444j.f37287c, 2), null, 23), i0Var, i12 | 384, 0);
                                        if (i0Var5 == null || !z15) {
                                            f5 = 0.0f;
                                            i0Var3 = i0Var6;
                                            wVar2 = wVar;
                                            z17 = false;
                                            nVar = nVar2;
                                            i6 = -1915874732;
                                            i0Var.j0(-1915874732);
                                            i0Var.s(false);
                                        } else {
                                            i0Var.j0(-1868993122);
                                            int i13 = i10 >> 3;
                                            nVar = nVar2;
                                            wVar2 = wVar;
                                            i0Var3 = i0Var6;
                                            f5 = 0.0f;
                                            e(f0Var, i0Var5, wVar2, aVar2, true, z6, true, function1, (y2) i0Var.k(in.swiggy.android.widget.compose.kit.d0.f69864a), f0Var, wVar.f37438d, wVar.b, "controller_facets_bar", nVar, new Pair(Float.valueOf(8.0f), Float.valueOf(z16 ? 8.0f : 12.0f)), i0Var, (i9 & 14) | 1572864 | ((i9 >> 12) & 896) | 4096 | ((i10 >> 6) & 7168) | (i13 & 458752) | (i13 & 29360128) | ((i9 << 27) & 1879048192), 3456, 0);
                                            i0Var = i0Var;
                                            z17 = false;
                                            i0Var.s(false);
                                            i6 = -1915874732;
                                        }
                                        if (i0Var3 == null || !z16) {
                                            z13 = z17;
                                            i0Var.j0(i6);
                                        } else {
                                            i0Var.j0(-1867827274);
                                            int i14 = i10 >> 3;
                                            i0 i0Var7 = i0Var;
                                            e(f0Var, i0Var3, wVar2, aVar2, true, z6, true, function1, (y2) i0Var.k(in.swiggy.android.widget.compose.kit.d0.f69864a), f0Var, wVar2.f37438d, wVar2.b, "controller_facets_bar_secondary", nVar, new Pair(Float.valueOf(f5), Float.valueOf(12.0f)), i0Var7, (i9 & 14) | 1572864 | ((i9 >> 12) & 896) | 4096 | ((i10 >> 6) & 7168) | (i14 & 458752) | (i14 & 29360128) | ((i9 << 27) & 1879048192), 3456, 0);
                                            i0Var = i0Var7;
                                            z13 = false;
                                        }
                                        i0Var.s(z13);
                                        z14 = true;
                                        i0Var.s(true);
                                        i0Var.s(z13);
                                    }
                                } else {
                                    z13 = false;
                                    z14 = true;
                                    i0Var.j0(-1168744995);
                                }
                                i0Var.s(z13);
                            }
                            i0Var.s(z13);
                        }
                        i0Var.s(z14);
                    } else {
                        i0Var4.j0(-1131067564);
                        if (gVar instanceof in.swiggy.android.compose.search.result.loading.e) {
                            i0Var4.j0(-1168744995);
                            i0Var4.g0(517704514, gVar);
                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar).f36914a, aVar, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "post_shimmer_anim_view"), null, i0Var4, (i9 >> 24) & 112, 8);
                            z18 = false;
                            i0Var4.s(false);
                            i0Var4.s(false);
                            i0Var2 = i0Var4;
                        } else {
                            if (gVar instanceof in.swiggy.android.compose.search.result.loading.d) {
                                i0Var4.j0(-1168744995);
                                i0Var4.g0(517717026, gVar);
                                in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar).f36913a, aVar, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "post_shimmer_anim_view"), null, i0Var4, (i9 >> 24) & 112, 8);
                                i0Var2 = i0Var4;
                                z18 = false;
                                i0Var2.s(false);
                                i0Var2.s(false);
                            } else {
                                i0Var2 = i0Var4;
                                i0Var2.j0(-1168744995);
                                i0Var2.g0(517728781, gVar);
                                in.swiggy.android.compose.search.result.loading.f fVar = gVar instanceof in.swiggy.android.compose.search.result.loading.f ? (in.swiggy.android.compose.search.result.loading.f) gVar : null;
                                boolean z20 = (fVar == null || fVar.f36915a) ? false : true;
                                z12 = true;
                                z18 = false;
                                coil3.svg.internal.a.d(!z20, androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, 0);
                                i0Var2.s(false);
                                i0Var2.s(false);
                            }
                            i0Var2.s(z18);
                        }
                        z12 = true;
                        i0Var2.s(z18);
                    }
                    i0Var = i0Var2;
                    z14 = z12;
                    i0Var.s(z14);
                } else {
                    z10 = z9;
                }
                if (z11) {
                    i0Var2 = i0Var4;
                    z12 = true;
                    if (f0Var == null) {
                    }
                    if (z10) {
                        i0Var2.j0(-1129393688);
                        final androidx.compose.foundation.lazy.d0 d0Var4 = d0Var2;
                        i0Var = i0Var2;
                        z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(1116118526, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.screen.q
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Set setE2;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                i0 i0Var8 = (i0) mVar2;
                                if (i0Var8.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    float fC = yVar.c() / 2.0f;
                                    k0 k0Var2 = n2.f3607c;
                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                                    int iHashCode3 = Long.hashCode(i0Var8.T);
                                    androidx.compose.runtime.internal.k kVarM3 = i0Var8.m();
                                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var8, k0Var2);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function9 = androidx.compose.ui.node.f.b;
                                    i0Var8.n0();
                                    if (i0Var8.S) {
                                        i0Var8.l(function9);
                                    } else {
                                        i0Var8.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var8, a0VarA2, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var8, kVarM3, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var8, qVarD4, androidx.compose.ui.node.f.f7794d);
                                    if (z4) {
                                        h0 h0Var5 = h0Var;
                                        setE2 = y0.e(h0Var5 != null ? h0Var5.f69896i : null);
                                    } else {
                                        setE2 = EmptySet.f87282a;
                                    }
                                    Set set2 = setE2;
                                    c2 c2VarC2 = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                    androidx.compose.ui.q qVarI2 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 1, n2.e(nVar3, 1.0f));
                                    Object objU4 = i0Var8.U();
                                    if (objU4 == androidx.compose.runtime.l.f6605a) {
                                        objU4 = new yf(7);
                                        i0Var8.t0(objU4);
                                    }
                                    List list2 = list;
                                    in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                    com.google.android.gms.ads.y.f(list2, aVar3, qVarI2, d0Var4, (Function2) objU4, c2VarC2, set2, i0Var8, 24576, 0);
                                    in.swiggy.android.compose.search.result.loading.g gVar3 = gVar;
                                    if (gVar3 == null) {
                                        i0Var8.j0(-1494860184);
                                    } else {
                                        i0Var8.j0(-1494860183);
                                        if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.e) {
                                            i0Var8.j0(-296031752);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar3).f36914a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.d) {
                                            i0Var8.j0(-296020232);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar3).f36913a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else {
                                            if (!(gVar3 instanceof in.swiggy.android.compose.search.result.loading.f)) {
                                                throw defpackage.w.y(-296033227, i0Var8, false);
                                            }
                                            i0Var8.j0(-296008883);
                                            coil3.svg.internal.a.d(((in.swiggy.android.compose.search.result.loading.f) gVar3).f36915a, androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), i0Var8, 0);
                                            i0Var8.s(false);
                                        }
                                    }
                                    i0Var8.s(false);
                                    i0Var8.s(true);
                                } else {
                                    i0Var8.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var2), i0Var, 3078, 6);
                        i0Var.s(false);
                        z14 = z12;
                    } else {
                        i0Var = i0Var2;
                        if (f0Var != null) {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        } else {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        }
                        i0Var.s(z13);
                    }
                } else {
                    i0Var2 = i0Var4;
                    z12 = true;
                    if (f0Var == null) {
                    }
                    if (z10) {
                        i0Var2.j0(-1129393688);
                        final androidx.compose.foundation.lazy.d0 d0Var5 = d0Var2;
                        i0Var = i0Var2;
                        z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(1116118526, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.screen.q
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Set setE2;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                i0 i0Var8 = (i0) mVar2;
                                if (i0Var8.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    float fC = yVar.c() / 2.0f;
                                    k0 k0Var2 = n2.f3607c;
                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                                    int iHashCode3 = Long.hashCode(i0Var8.T);
                                    androidx.compose.runtime.internal.k kVarM3 = i0Var8.m();
                                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var8, k0Var2);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function9 = androidx.compose.ui.node.f.b;
                                    i0Var8.n0();
                                    if (i0Var8.S) {
                                        i0Var8.l(function9);
                                    } else {
                                        i0Var8.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var8, a0VarA2, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var8, kVarM3, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var8, qVarD4, androidx.compose.ui.node.f.f7794d);
                                    if (z4) {
                                        h0 h0Var5 = h0Var;
                                        setE2 = y0.e(h0Var5 != null ? h0Var5.f69896i : null);
                                    } else {
                                        setE2 = EmptySet.f87282a;
                                    }
                                    Set set2 = setE2;
                                    c2 c2VarC2 = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                    androidx.compose.ui.q qVarI2 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 1, n2.e(nVar3, 1.0f));
                                    Object objU4 = i0Var8.U();
                                    if (objU4 == androidx.compose.runtime.l.f6605a) {
                                        objU4 = new yf(7);
                                        i0Var8.t0(objU4);
                                    }
                                    List list2 = list;
                                    in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                    com.google.android.gms.ads.y.f(list2, aVar3, qVarI2, d0Var5, (Function2) objU4, c2VarC2, set2, i0Var8, 24576, 0);
                                    in.swiggy.android.compose.search.result.loading.g gVar3 = gVar;
                                    if (gVar3 == null) {
                                        i0Var8.j0(-1494860184);
                                    } else {
                                        i0Var8.j0(-1494860183);
                                        if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.e) {
                                            i0Var8.j0(-296031752);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar3).f36914a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.d) {
                                            i0Var8.j0(-296020232);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar3).f36913a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else {
                                            if (!(gVar3 instanceof in.swiggy.android.compose.search.result.loading.f)) {
                                                throw defpackage.w.y(-296033227, i0Var8, false);
                                            }
                                            i0Var8.j0(-296008883);
                                            coil3.svg.internal.a.d(((in.swiggy.android.compose.search.result.loading.f) gVar3).f36915a, androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), i0Var8, 0);
                                            i0Var8.s(false);
                                        }
                                    }
                                    i0Var8.s(false);
                                    i0Var8.s(true);
                                } else {
                                    i0Var8.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var2), i0Var, 3078, 6);
                        i0Var.s(false);
                        z14 = z12;
                    } else {
                        i0Var = i0Var2;
                        if (f0Var != null) {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        } else {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        }
                        i0Var.s(z13);
                    }
                }
                i0Var.s(z14);
            } else {
                i0Var = i0Var4;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.screen.r
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        v.b(f0Var, z, list, gVar, z2, f2, wVar, f3, d0Var, aVar, h0Var, z3, z4, z5, aVar2, z6, function0, function1, qVar, function2, (androidx.compose.runtime.m) obj, iT, iT2);
                        return Unit.f87273a;
                    }
                };
            }
        }
        z7 = true;
        if (i0Var4.Z(i9 & 1, z7)) {
            f4 = f2 + f3;
            k0Var = n2.f3607c;
            androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(qVar.then(k0Var), "search_results");
            if (f0Var == null) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i0Var4.j0(1346602719);
                i0Var4.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var4.j0(1346602719);
                i0Var4.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var4, false, (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            }
            long j3 = jA;
            u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarJ4 = a.j(androidx.compose.foundation.p.d(qVarJ3, j3, u0Var2), function0);
            z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarJ4);
            androidx.compose.ui.node.g.N0.getClass();
            function3 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function3);
            } else {
                i0Var4.w0();
            }
            Function2 function9 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, z0VarD3, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function10);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            Function2 function11 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf2, function11);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD4, function13);
            if (f0Var == null) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (f0Var != null) {
                z10 = z9;
                if (f0Var.f36595f) {
                }
                if (z11) {
                    i0Var2 = i0Var4;
                    z12 = true;
                    if (f0Var == null) {
                    }
                    if (z10) {
                        i0Var2.j0(-1129393688);
                        final androidx.compose.foundation.lazy.d0 d0Var6 = d0Var2;
                        i0Var = i0Var2;
                        z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(1116118526, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.screen.q
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Set setE2;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                i0 i0Var8 = (i0) mVar2;
                                if (i0Var8.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    float fC = yVar.c() / 2.0f;
                                    k0 k0Var2 = n2.f3607c;
                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                                    int iHashCode4 = Long.hashCode(i0Var8.T);
                                    androidx.compose.runtime.internal.k kVarM4 = i0Var8.m();
                                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var8, k0Var2);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function14 = androidx.compose.ui.node.f.b;
                                    i0Var8.n0();
                                    if (i0Var8.S) {
                                        i0Var8.l(function14);
                                    } else {
                                        i0Var8.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var8, a0VarA2, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var8, kVarM4, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var8, qVarD5, androidx.compose.ui.node.f.f7794d);
                                    if (z4) {
                                        h0 h0Var5 = h0Var;
                                        setE2 = y0.e(h0Var5 != null ? h0Var5.f69896i : null);
                                    } else {
                                        setE2 = EmptySet.f87282a;
                                    }
                                    Set set2 = setE2;
                                    c2 c2VarC2 = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                    androidx.compose.ui.q qVarI2 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 1, n2.e(nVar3, 1.0f));
                                    Object objU4 = i0Var8.U();
                                    if (objU4 == androidx.compose.runtime.l.f6605a) {
                                        objU4 = new yf(7);
                                        i0Var8.t0(objU4);
                                    }
                                    List list2 = list;
                                    in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                    com.google.android.gms.ads.y.f(list2, aVar3, qVarI2, d0Var6, (Function2) objU4, c2VarC2, set2, i0Var8, 24576, 0);
                                    in.swiggy.android.compose.search.result.loading.g gVar3 = gVar;
                                    if (gVar3 == null) {
                                        i0Var8.j0(-1494860184);
                                    } else {
                                        i0Var8.j0(-1494860183);
                                        if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.e) {
                                            i0Var8.j0(-296031752);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar3).f36914a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.d) {
                                            i0Var8.j0(-296020232);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar3).f36913a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else {
                                            if (!(gVar3 instanceof in.swiggy.android.compose.search.result.loading.f)) {
                                                throw defpackage.w.y(-296033227, i0Var8, false);
                                            }
                                            i0Var8.j0(-296008883);
                                            coil3.svg.internal.a.d(((in.swiggy.android.compose.search.result.loading.f) gVar3).f36915a, androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), i0Var8, 0);
                                            i0Var8.s(false);
                                        }
                                    }
                                    i0Var8.s(false);
                                    i0Var8.s(true);
                                } else {
                                    i0Var8.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var2), i0Var, 3078, 6);
                        i0Var.s(false);
                        z14 = z12;
                    } else {
                        i0Var = i0Var2;
                        if (f0Var != null) {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        } else {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        }
                        i0Var.s(z13);
                    }
                } else {
                    i0Var2 = i0Var4;
                    z12 = true;
                    if (f0Var == null) {
                    }
                    if (z10) {
                        i0Var2.j0(-1129393688);
                        final androidx.compose.foundation.lazy.d0 d0Var7 = d0Var2;
                        i0Var = i0Var2;
                        z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(1116118526, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.screen.q
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Set setE2;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                i0 i0Var8 = (i0) mVar2;
                                if (i0Var8.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    float fC = yVar.c() / 2.0f;
                                    k0 k0Var2 = n2.f3607c;
                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                                    int iHashCode4 = Long.hashCode(i0Var8.T);
                                    androidx.compose.runtime.internal.k kVarM4 = i0Var8.m();
                                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var8, k0Var2);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function14 = androidx.compose.ui.node.f.b;
                                    i0Var8.n0();
                                    if (i0Var8.S) {
                                        i0Var8.l(function14);
                                    } else {
                                        i0Var8.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var8, a0VarA2, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var8, kVarM4, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var8, qVarD5, androidx.compose.ui.node.f.f7794d);
                                    if (z4) {
                                        h0 h0Var5 = h0Var;
                                        setE2 = y0.e(h0Var5 != null ? h0Var5.f69896i : null);
                                    } else {
                                        setE2 = EmptySet.f87282a;
                                    }
                                    Set set2 = setE2;
                                    c2 c2VarC2 = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                    androidx.compose.ui.q qVarI2 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 1, n2.e(nVar3, 1.0f));
                                    Object objU4 = i0Var8.U();
                                    if (objU4 == androidx.compose.runtime.l.f6605a) {
                                        objU4 = new yf(7);
                                        i0Var8.t0(objU4);
                                    }
                                    List list2 = list;
                                    in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                    com.google.android.gms.ads.y.f(list2, aVar3, qVarI2, d0Var7, (Function2) objU4, c2VarC2, set2, i0Var8, 24576, 0);
                                    in.swiggy.android.compose.search.result.loading.g gVar3 = gVar;
                                    if (gVar3 == null) {
                                        i0Var8.j0(-1494860184);
                                    } else {
                                        i0Var8.j0(-1494860183);
                                        if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.e) {
                                            i0Var8.j0(-296031752);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar3).f36914a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.d) {
                                            i0Var8.j0(-296020232);
                                            in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar3).f36913a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                            i0Var8.s(false);
                                        } else {
                                            if (!(gVar3 instanceof in.swiggy.android.compose.search.result.loading.f)) {
                                                throw defpackage.w.y(-296033227, i0Var8, false);
                                            }
                                            i0Var8.j0(-296008883);
                                            coil3.svg.internal.a.d(((in.swiggy.android.compose.search.result.loading.f) gVar3).f36915a, androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), i0Var8, 0);
                                            i0Var8.s(false);
                                        }
                                    }
                                    i0Var8.s(false);
                                    i0Var8.s(true);
                                } else {
                                    i0Var8.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var2), i0Var, 3078, 6);
                        i0Var.s(false);
                        z14 = z12;
                    } else {
                        i0Var = i0Var2;
                        if (f0Var != null) {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        } else {
                            z13 = false;
                            z14 = true;
                            i0Var.j0(-1168744995);
                        }
                        i0Var.s(z13);
                    }
                }
                i0Var.s(z14);
            } else {
                z10 = z9;
            }
            if (z11) {
                i0Var2 = i0Var4;
                z12 = true;
                if (f0Var == null) {
                }
                if (z10) {
                    i0Var2.j0(-1129393688);
                    final androidx.compose.foundation.lazy.d0 d0Var8 = d0Var2;
                    i0Var = i0Var2;
                    z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(1116118526, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.screen.q
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Set setE2;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            i0 i0Var8 = (i0) mVar2;
                            if (i0Var8.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                float fC = yVar.c() / 2.0f;
                                k0 k0Var2 = n2.f3607c;
                                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                                int iHashCode4 = Long.hashCode(i0Var8.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var8.m();
                                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var8, k0Var2);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function14 = androidx.compose.ui.node.f.b;
                                i0Var8.n0();
                                if (i0Var8.S) {
                                    i0Var8.l(function14);
                                } else {
                                    i0Var8.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var8, a0VarA2, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var8, kVarM4, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var8, qVarD5, androidx.compose.ui.node.f.f7794d);
                                if (z4) {
                                    h0 h0Var5 = h0Var;
                                    setE2 = y0.e(h0Var5 != null ? h0Var5.f69896i : null);
                                } else {
                                    setE2 = EmptySet.f87282a;
                                }
                                Set set2 = setE2;
                                c2 c2VarC2 = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarI2 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 1, n2.e(nVar3, 1.0f));
                                Object objU4 = i0Var8.U();
                                if (objU4 == androidx.compose.runtime.l.f6605a) {
                                    objU4 = new yf(7);
                                    i0Var8.t0(objU4);
                                }
                                List list2 = list;
                                in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                com.google.android.gms.ads.y.f(list2, aVar3, qVarI2, d0Var8, (Function2) objU4, c2VarC2, set2, i0Var8, 24576, 0);
                                in.swiggy.android.compose.search.result.loading.g gVar3 = gVar;
                                if (gVar3 == null) {
                                    i0Var8.j0(-1494860184);
                                } else {
                                    i0Var8.j0(-1494860183);
                                    if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.e) {
                                        i0Var8.j0(-296031752);
                                        in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar3).f36914a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                        i0Var8.s(false);
                                    } else if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.d) {
                                        i0Var8.j0(-296020232);
                                        in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar3).f36913a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                        i0Var8.s(false);
                                    } else {
                                        if (!(gVar3 instanceof in.swiggy.android.compose.search.result.loading.f)) {
                                            throw defpackage.w.y(-296033227, i0Var8, false);
                                        }
                                        i0Var8.j0(-296008883);
                                        coil3.svg.internal.a.d(((in.swiggy.android.compose.search.result.loading.f) gVar3).f36915a, androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), i0Var8, 0);
                                        i0Var8.s(false);
                                    }
                                }
                                i0Var8.s(false);
                                i0Var8.s(true);
                            } else {
                                i0Var8.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var, 3078, 6);
                    i0Var.s(false);
                    z14 = z12;
                } else {
                    i0Var = i0Var2;
                    if (f0Var != null) {
                        z13 = false;
                        z14 = true;
                        i0Var.j0(-1168744995);
                    } else {
                        z13 = false;
                        z14 = true;
                        i0Var.j0(-1168744995);
                    }
                    i0Var.s(z13);
                }
            } else {
                i0Var2 = i0Var4;
                z12 = true;
                if (f0Var == null) {
                }
                if (z10) {
                    i0Var2.j0(-1129393688);
                    final androidx.compose.foundation.lazy.d0 d0Var9 = d0Var2;
                    i0Var = i0Var2;
                    z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(1116118526, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.search.screen.q
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Set setE2;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            i0 i0Var8 = (i0) mVar2;
                            if (i0Var8.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                float fC = yVar.c() / 2.0f;
                                k0 k0Var2 = n2.f3607c;
                                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                                int iHashCode4 = Long.hashCode(i0Var8.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var8.m();
                                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var8, k0Var2);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function14 = androidx.compose.ui.node.f.b;
                                i0Var8.n0();
                                if (i0Var8.S) {
                                    i0Var8.l(function14);
                                } else {
                                    i0Var8.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var8, a0VarA2, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var8, kVarM4, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var8, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var8, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var8, qVarD5, androidx.compose.ui.node.f.f7794d);
                                if (z4) {
                                    h0 h0Var5 = h0Var;
                                    setE2 = y0.e(h0Var5 != null ? h0Var5.f69896i : null);
                                } else {
                                    setE2 = EmptySet.f87282a;
                                }
                                Set set2 = setE2;
                                c2 c2VarC2 = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4 + (z2 ? 16.0f : 0.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                androidx.compose.ui.q qVarI2 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 1, n2.e(nVar3, 1.0f));
                                Object objU4 = i0Var8.U();
                                if (objU4 == androidx.compose.runtime.l.f6605a) {
                                    objU4 = new yf(7);
                                    i0Var8.t0(objU4);
                                }
                                List list2 = list;
                                in.swiggy.android.widget.compose.factory.a aVar3 = aVar;
                                com.google.android.gms.ads.y.f(list2, aVar3, qVarI2, d0Var9, (Function2) objU4, c2VarC2, set2, i0Var8, 24576, 0);
                                in.swiggy.android.compose.search.result.loading.g gVar3 = gVar;
                                if (gVar3 == null) {
                                    i0Var8.j0(-1494860184);
                                } else {
                                    i0Var8.j0(-1494860183);
                                    if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.e) {
                                        i0Var8.j0(-296031752);
                                        in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.e) gVar3).f36914a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                        i0Var8.s(false);
                                    } else if (gVar3 instanceof in.swiggy.android.compose.search.result.loading.d) {
                                        i0Var8.j0(-296020232);
                                        in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.result.loading.d) gVar3).f36913a, aVar3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), "post_shimmer_anim_view"), null, i0Var8, 0, 8);
                                        i0Var8.s(false);
                                    } else {
                                        if (!(gVar3 instanceof in.swiggy.android.compose.search.result.loading.f)) {
                                            throw defpackage.w.y(-296033227, i0Var8, false);
                                        }
                                        i0Var8.j0(-296008883);
                                        coil3.svg.internal.a.d(((in.swiggy.android.compose.search.result.loading.f) gVar3).f36915a, androidx.compose.foundation.layout.b0.a(n2.e(nVar3, 1.0f)), i0Var8, 0);
                                        i0Var8.s(false);
                                    }
                                }
                                i0Var8.s(false);
                                i0Var8.s(true);
                            } else {
                                i0Var8.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var, 3078, 6);
                    i0Var.s(false);
                    z14 = z12;
                } else {
                    i0Var = i0Var2;
                    if (f0Var != null) {
                        z13 = false;
                        z14 = true;
                        i0Var.j0(-1168744995);
                    } else {
                        z13 = false;
                        z14 = true;
                        i0Var.j0(-1168744995);
                    }
                    i0Var.s(z13);
                }
            }
            i0Var.s(z14);
        } else {
            i0Var = i0Var4;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.screen.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    v.b(f0Var, z, list, gVar, z2, f2, wVar, f3, d0Var, aVar, h0Var, z3, z4, z5, aVar2, z6, function0, function1, qVar, function2, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:117:0x022e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0232  */
    /* JADX WARN: Code duplicated, block: B:121:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x0264  */
    /* JADX WARN: Code duplicated, block: B:125:0x0280  */
    /* JADX WARN: Code duplicated, block: B:128:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:132:0x0334  */
    /* JADX WARN: Code duplicated, block: B:134:0x035c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0377 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0379  */
    /* JADX WARN: Code duplicated, block: B:141:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:145:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:152:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:154:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:157:0x0405  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e7 A[SYNTHETIC] */
    public static final void c(final in.swiggy.android.compose.search.result.f0 f0Var, final w wVar, final List list, final in.swiggy.android.widget.compose.factory.a aVar, final Function1 function1, final in.swiggy.android.compose.search.result.filters.a aVar2, final androidx.compose.ui.q qVar, final boolean z, final h0 h0Var, final in.swiggy.android.compose.search.result.loading.g gVar, final q0 q0Var, final t0 t0Var, final in.swiggy.android.compose.search.result.overlays.f fVar, Function1 function2, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, androidx.compose.runtime.m mVar, final int i2) {
        final Function1 function3;
        final kotlin.jvm.functions.c cVar3;
        final kotlin.jvm.functions.c cVar4;
        Function1 function4;
        kotlin.jvm.functions.c cVar5;
        kotlin.jvm.functions.c cVar6;
        w0 w0Var;
        boolean z2;
        y2 y2VarCollectAsStateWithLifecycle;
        y2 y2VarCollectAsStateWithLifecycle2;
        boolean z3;
        androidx.compose.ui.focus.j jVar;
        f2 f2Var;
        boolean zH;
        Object objU;
        w0 w0Var2;
        k0 k0Var;
        boolean z4;
        Function0 function0;
        boolean zI;
        Object objU2;
        Object objU3;
        int i3;
        w0 w0Var3;
        boolean z5;
        Iterator it;
        Object next;
        h0 h0Var2;
        boolean z6;
        boolean z7;
        Object objU4;
        boolean zI2;
        Object objU5;
        boolean z8;
        in.swiggy.android.compose.search.result.filters.i0 i0Var;
        list.getClass();
        aVar.getClass();
        function1.getClass();
        aVar2.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(935461419);
        int i4 = i2 | (i0Var2.i(f0Var) ? 4 : 2) | (i0Var2.i(wVar) ? 32 : 16) | (i0Var2.i(list) ? 256 : 128) | (i0Var2.i(aVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function1) ? 16384 : 8192) | (i0Var2.i(aVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.g(qVar) ? 1048576 : 524288) | (i0Var2.h(z) ? 8388608 : 4194304) | (i0Var2.g(h0Var) ? 67108864 : 33554432) | (i0Var2.g(gVar) ? 536870912 : 268435456);
        int i5 = (i0Var2.g(q0Var) ? 4 : 2) | (i0Var2.g(t0Var) ? 32 : 16) | (i0Var2.g(fVar) ? 256 : 128) | 224256;
        if (i0Var2.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 74899) == 74898) ? false : true)) {
            i0Var2.e0();
            int i6 = i2 & 1;
            w0 w0Var4 = androidx.compose.runtime.l.f6605a;
            if (i6 == 0 || i0Var2.F()) {
                Object objU6 = i0Var2.U();
                if (objU6 == w0Var4) {
                    objU6 = new in.swiggy.android.compose.search.result.overlays.x(7);
                    i0Var2.t0(objU6);
                }
                function4 = (Function1) objU6;
                cVar5 = a.f37280a;
                cVar6 = a.b;
            } else {
                i0Var2.c0();
                function4 = function2;
                cVar5 = cVar;
                cVar6 = cVar2;
            }
            i0Var2.t();
            kotlin.jvm.functions.c cVar7 = cVar5;
            kotlinx.coroutines.flow.e0 e0Var = (f0Var == null || (i0Var = f0Var.f36602m) == null) ? null : i0Var.f36749k;
            if (e0Var == null) {
                i0Var2.j0(-1710849863);
                i0Var2.s(false);
                z2 = false;
                w0Var = w0Var4;
                y2VarCollectAsStateWithLifecycle = null;
            } else {
                i0Var2.j0(1330284616);
                w0Var = w0Var4;
                z2 = false;
                y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                i0Var2.s(false);
            }
            in.swiggy.android.compose.search.result.filters.c cVar8 = y2VarCollectAsStateWithLifecycle != null ? (in.swiggy.android.compose.search.result.filters.c) y2VarCollectAsStateWithLifecycle.getValue() : null;
            kotlinx.coroutines.flow.e0 e0Var2 = cVar8 != null ? cVar8.r : null;
            if (e0Var2 == null) {
                i0Var2.j0(-1710761575);
                i0Var2.s(z2);
                y2VarCollectAsStateWithLifecycle2 = null;
            } else {
                i0Var2.j0(1330287464);
                y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(e0Var2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                i0Var2.s(z2);
            }
            in.swiggy.android.compose.search.result.filters.d dVar = y2VarCollectAsStateWithLifecycle2 != null ? (in.swiggy.android.compose.search.result.filters.d) y2VarCollectAsStateWithLifecycle2.getValue() : null;
            if (wVar.f37438d) {
                if (dVar != null) {
                    z8 = true;
                    if (!dVar.f36697d) {
                    }
                    z3 = z8;
                    jVar = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
                    f2Var = (f2) i0Var2.k(i1.q);
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    zH = i0Var2.h(z3) | i0Var2.i(wVar);
                    objU = i0Var2.U();
                    if (zH) {
                        w0Var2 = w0Var;
                    } else {
                        w0Var2 = w0Var;
                        if (objU == w0Var2) {
                        }
                        androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU);
                        k0Var = n2.f3607c;
                        androidx.compose.ui.q qVarL = in.swiggy.android.widget.compose.kit.e.l(qVar.then(k0Var));
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                        z4 = z3;
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function5 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, function5);
                        Function2 function6 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function7 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
                        Function1 function8 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function8);
                        Function2 function9 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD, function9);
                        zI = i0Var2.i(wVar);
                        objU2 = i0Var2.U();
                        if (zI || objU2 == w0Var2) {
                            objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(n1.f(k0Var, (Function1) objU2));
                        objU3 = i0Var2.U();
                        i3 = 22;
                        if (objU3 == w0Var2) {
                            objU3 = new d1(i3, function4);
                            i0Var2.t0(objU3);
                        }
                        androidx.compose.ui.q qVarB2 = j1.b(qVarB, (Function1) objU3);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
                        Function1 function10 = function4;
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarB2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD2, function5);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
                        androidx.activity.a.u(iHashCode2, i0Var2, function7, i0Var2, function8);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, function9);
                        int i7 = i4 << 3;
                        int i8 = i7 & 896;
                        int i9 = (i4 >> 9) & 896;
                        w0Var3 = w0Var2;
                        f(f0Var, false, wVar, list, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var2, (i4 & 14) | i8 | (i7 & 7168) | (i7 & 57344) | (i7 & 458752) | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), (i5 & 126) | 512 | i9, 66);
                        i0Var2 = i0Var2;
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                        cVar7.invoke(wVar2, i0Var2, 54);
                        i0Var2.s(true);
                        if (z4) {
                            i0Var2.j0(-821084452);
                            coil3.compose.o oVar = aVar2.f36662c;
                            androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7684g;
                            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(k0Var, oVar, null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "filter_suggestions_blur_overlay");
                            objU4 = i0Var2.U();
                            if (objU4 == w0Var3) {
                                objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                            }
                            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
                            zI2 = i0Var2.i(jVar) | i0Var2.g(f2Var);
                            objU5 = i0Var2.U();
                            if (zI2 || objU5 == w0Var3) {
                                objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                                i0Var2.t0(objU5);
                            }
                            z5 = false;
                            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarJ, lVar, null, false, null, null, (Function0) objU5, 28), i0Var2, 0);
                            androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f), aVar2.f36663d, null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "blur_shadow"), i0Var2, 0);
                        } else {
                            z5 = false;
                            i0Var2.j0(-833123023);
                        }
                        i0Var2.s(z5);
                        it = list.iterator();
                        do {
                            if (it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!(((h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
                        h0Var2 = (h0) next;
                        if (h0Var2 != null) {
                            z6 = true;
                        } else {
                            z6 = z5;
                        }
                        if (h0Var2 == null && ((Boolean) wVar.f37444j.f37286a.getValue()).booleanValue()) {
                            z7 = true;
                        } else {
                            z7 = z5;
                        }
                        int i10 = i5 << 12;
                        d(f0Var, wVar, aVar2, function1, q0Var, t0Var, h0Var2, aVar, z6, z7, i0Var2, (i4 & 126) | 512 | i9 | ((i4 >> 3) & 7168) | (i10 & 57344) | (i10 & 458752) | ((i4 << 12) & 29360128));
                        kotlin.jvm.functions.c cVar9 = cVar6;
                        cVar9.invoke(wVar2, i0Var2, 54);
                        a(f0Var, wVar, fVar, function1, i0Var2, (i7 & 112) | 6 | i8 | ((i5 << 3) & 7168) | (i4 & 57344));
                        i0Var2.s(true);
                        cVar4 = cVar9;
                        cVar3 = cVar7;
                        function3 = function10;
                    }
                    objU = new SearchResultContentKt$SearchResultContent$2$1(z3, wVar, null);
                    i0Var2.t0(objU);
                    androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU);
                    k0Var = n2.f3607c;
                    androidx.compose.ui.q qVarL2 = in.swiggy.android.widget.compose.kit.e.l(qVar.then(k0Var));
                    androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6879a;
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar3, false);
                    z4 = z3;
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarL2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function11 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD3, function11);
                    Function2 function12 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function12);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    Function2 function13 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf2, function13);
                    Function1 function14 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function14);
                    Function2 function15 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function15);
                    zI = i0Var2.i(wVar);
                    objU2 = i0Var2.U();
                    if (zI) {
                        objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.draw.n.b(n1.f(k0Var, (Function1) objU2));
                    objU3 = i0Var2.U();
                    i3 = 22;
                    if (objU3 == w0Var2) {
                        objU3 = new d1(i3, function4);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.ui.q qVarB4 = j1.b(qVarB3, (Function1) objU3);
                    z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar3, false);
                    Function1 function16 = function4;
                    int iHashCode4 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarB4);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD4, function11);
                    androidx.compose.runtime.j.r(i0Var2, kVarM4, function12);
                    androidx.activity.a.u(iHashCode4, i0Var2, function13, i0Var2, function14);
                    androidx.compose.runtime.j.r(i0Var2, qVarD4, function15);
                    int i11 = i4 << 3;
                    int i12 = i11 & 896;
                    int i13 = (i4 >> 9) & 896;
                    w0Var3 = w0Var2;
                    f(f0Var, false, wVar, list, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var2, (i4 & 14) | i12 | (i11 & 7168) | (i11 & 57344) | (i11 & 458752) | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), (i5 & 126) | 512 | i13, 66);
                    i0Var2 = i0Var2;
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3660a;
                    cVar7.invoke(wVar3, i0Var2, 54);
                    i0Var2.s(true);
                    if (z4) {
                        i0Var2.j0(-821084452);
                        coil3.compose.o oVar2 = aVar2.f36662c;
                        androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.f7684g;
                        androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(k0Var, oVar2, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "filter_suggestions_blur_overlay");
                        objU4 = i0Var2.U();
                        if (objU4 == w0Var3) {
                            objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                        }
                        androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU4;
                        zI2 = i0Var2.i(jVar) | i0Var2.g(f2Var);
                        objU5 = i0Var2.U();
                        if (zI2) {
                            objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                            i0Var2.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                            i0Var2.t0(objU5);
                        }
                        z5 = false;
                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarJ2, lVar2, null, false, null, null, (Function0) objU5, 28), i0Var2, 0);
                        androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f), aVar2.f36663d, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "blur_shadow"), i0Var2, 0);
                    } else {
                        z5 = false;
                        i0Var2.j0(-833123023);
                    }
                    i0Var2.s(z5);
                    it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
                    h0Var2 = (h0) next;
                    if (h0Var2 != null) {
                        z6 = true;
                    } else {
                        z6 = z5;
                    }
                    if (h0Var2 == null) {
                        z7 = z5;
                    } else {
                        z7 = z5;
                    }
                    int i14 = i5 << 12;
                    d(f0Var, wVar, aVar2, function1, q0Var, t0Var, h0Var2, aVar, z6, z7, i0Var2, (i4 & 126) | 512 | i13 | ((i4 >> 3) & 7168) | (i14 & 57344) | (i14 & 458752) | ((i4 << 12) & 29360128));
                    kotlin.jvm.functions.c cVar10 = cVar6;
                    cVar10.invoke(wVar3, i0Var2, 54);
                    a(f0Var, wVar, fVar, function1, i0Var2, (i11 & 112) | 6 | i12 | ((i5 << 3) & 7168) | (i4 & 57344));
                    i0Var2.s(true);
                    cVar4 = cVar10;
                    cVar3 = cVar7;
                    function3 = function16;
                } else {
                    z8 = true;
                }
                if (dVar != null && dVar.f36698e == z8) {
                    z3 = z8;
                }
                jVar = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
                f2Var = (f2) i0Var2.k(i1.q);
                Boolean boolValueOf2 = Boolean.valueOf(z3);
                zH = i0Var2.h(z3) | i0Var2.i(wVar);
                objU = i0Var2.U();
                if (zH) {
                    w0Var2 = w0Var;
                    if (objU == w0Var2) {
                    }
                    androidx.compose.runtime.j.g(i0Var2, boolValueOf2, (Function2) objU);
                    k0Var = n2.f3607c;
                    androidx.compose.ui.q qVarL3 = in.swiggy.android.widget.compose.kit.e.l(qVar.then(k0Var));
                    androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6879a;
                    z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar4, false);
                    z4 = z3;
                    int iHashCode5 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarL3);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function17 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD5, function17);
                    Function2 function18 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM5, function18);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    Function2 function19 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf3, function19);
                    Function1 function110 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function110);
                    Function2 function111 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD5, function111);
                    zI = i0Var2.i(wVar);
                    objU2 = i0Var2.U();
                    if (zI) {
                        objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                        i0Var2.t0(objU2);
                    } else {
                        objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarB5 = androidx.compose.ui.draw.n.b(n1.f(k0Var, (Function1) objU2));
                    objU3 = i0Var2.U();
                    i3 = 22;
                    if (objU3 == w0Var2) {
                        objU3 = new d1(i3, function4);
                        i0Var2.t0(objU3);
                    }
                    androidx.compose.ui.q qVarB6 = j1.b(qVarB5, (Function1) objU3);
                    z0 z0VarD6 = androidx.compose.foundation.layout.r.d(gVar4, false);
                    Function1 function112 = function4;
                    int iHashCode6 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarB6);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD6, function17);
                    androidx.compose.runtime.j.r(i0Var2, kVarM6, function18);
                    androidx.activity.a.u(iHashCode6, i0Var2, function19, i0Var2, function110);
                    androidx.compose.runtime.j.r(i0Var2, qVarD6, function111);
                    int i15 = i4 << 3;
                    int i16 = i15 & 896;
                    int i17 = (i4 >> 9) & 896;
                    w0Var3 = w0Var2;
                    f(f0Var, false, wVar, list, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var2, (i4 & 14) | i16 | (i15 & 7168) | (i15 & 57344) | (i15 & 458752) | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), (i5 & 126) | 512 | i17, 66);
                    i0Var2 = i0Var2;
                    androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3660a;
                    cVar7.invoke(wVar4, i0Var2, 54);
                    i0Var2.s(true);
                    if (z4) {
                        i0Var2.j0(-821084452);
                        coil3.compose.o oVar3 = aVar2.f36662c;
                        androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.f7684g;
                        androidx.compose.ui.q qVarJ3 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(k0Var, oVar3, null, nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "filter_suggestions_blur_overlay");
                        objU4 = i0Var2.U();
                        if (objU4 == w0Var3) {
                            objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                        }
                        androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objU4;
                        zI2 = i0Var2.i(jVar) | i0Var2.g(f2Var);
                        objU5 = i0Var2.U();
                        if (zI2) {
                            objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                            i0Var2.t0(objU5);
                        } else {
                            objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                            i0Var2.t0(objU5);
                        }
                        z5 = false;
                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarJ3, lVar3, null, false, null, null, (Function0) objU5, 28), i0Var2, 0);
                        androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f), aVar2.f36663d, null, nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "blur_shadow"), i0Var2, 0);
                    } else {
                        z5 = false;
                        i0Var2.j0(-833123023);
                    }
                    i0Var2.s(z5);
                    it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
                    h0Var2 = (h0) next;
                    if (h0Var2 != null) {
                        z6 = true;
                    } else {
                        z6 = z5;
                    }
                    if (h0Var2 == null) {
                        z7 = z5;
                    } else {
                        z7 = z5;
                    }
                    int i18 = i5 << 12;
                    d(f0Var, wVar, aVar2, function1, q0Var, t0Var, h0Var2, aVar, z6, z7, i0Var2, (i4 & 126) | 512 | i17 | ((i4 >> 3) & 7168) | (i18 & 57344) | (i18 & 458752) | ((i4 << 12) & 29360128));
                    kotlin.jvm.functions.c cVar11 = cVar6;
                    cVar11.invoke(wVar4, i0Var2, 54);
                    a(f0Var, wVar, fVar, function1, i0Var2, (i15 & 112) | 6 | i16 | ((i5 << 3) & 7168) | (i4 & 57344));
                    i0Var2.s(true);
                    cVar4 = cVar11;
                    cVar3 = cVar7;
                    function3 = function112;
                } else {
                    w0Var2 = w0Var;
                }
                objU = new SearchResultContentKt$SearchResultContent$2$1(z3, wVar, null);
                i0Var2.t0(objU);
                androidx.compose.runtime.j.g(i0Var2, boolValueOf2, (Function2) objU);
                k0Var = n2.f3607c;
                androidx.compose.ui.q qVarL4 = in.swiggy.android.widget.compose.kit.e.l(qVar.then(k0Var));
                androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6879a;
                z0 z0VarD7 = androidx.compose.foundation.layout.r.d(gVar5, false);
                z4 = z3;
                int iHashCode7 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarL4);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                Function2 function113 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, z0VarD7, function113);
                Function2 function114 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM7, function114);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                Function2 function115 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf4, function115);
                Function1 function116 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function116);
                Function2 function117 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD7, function117);
                zI = i0Var2.i(wVar);
                objU2 = i0Var2.U();
                if (zI) {
                    objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.q qVarB7 = androidx.compose.ui.draw.n.b(n1.f(k0Var, (Function1) objU2));
                objU3 = i0Var2.U();
                i3 = 22;
                if (objU3 == w0Var2) {
                    objU3 = new d1(i3, function4);
                    i0Var2.t0(objU3);
                }
                androidx.compose.ui.q qVarB8 = j1.b(qVarB7, (Function1) objU3);
                z0 z0VarD8 = androidx.compose.foundation.layout.r.d(gVar5, false);
                Function1 function118 = function4;
                int iHashCode8 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var2, qVarB8);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD8, function113);
                androidx.compose.runtime.j.r(i0Var2, kVarM8, function114);
                androidx.activity.a.u(iHashCode8, i0Var2, function115, i0Var2, function116);
                androidx.compose.runtime.j.r(i0Var2, qVarD8, function117);
                int i19 = i4 << 3;
                int i110 = i19 & 896;
                int i111 = (i4 >> 9) & 896;
                w0Var3 = w0Var2;
                f(f0Var, false, wVar, list, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var2, (i4 & 14) | i110 | (i19 & 7168) | (i19 & 57344) | (i19 & 458752) | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), (i5 & 126) | 512 | i111, 66);
                i0Var2 = i0Var2;
                androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3660a;
                cVar7.invoke(wVar5, i0Var2, 54);
                i0Var2.s(true);
                if (z4) {
                    i0Var2.j0(-821084452);
                    coil3.compose.o oVar4 = aVar2.f36662c;
                    androidx.compose.ui.layout.n nVar4 = androidx.compose.ui.layout.o.f7684g;
                    androidx.compose.ui.q qVarJ4 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(k0Var, oVar4, null, nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "filter_suggestions_blur_overlay");
                    objU4 = i0Var2.U();
                    if (objU4 == w0Var3) {
                        objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar4 = (androidx.compose.foundation.interaction.l) objU4;
                    zI2 = i0Var2.i(jVar) | i0Var2.g(f2Var);
                    objU5 = i0Var2.U();
                    if (zI2) {
                        objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                        i0Var2.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                        i0Var2.t0(objU5);
                    }
                    z5 = false;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarJ4, lVar4, null, false, null, null, (Function0) objU5, 28), i0Var2, 0);
                    androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f), aVar2.f36663d, null, nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "blur_shadow"), i0Var2, 0);
                } else {
                    z5 = false;
                    i0Var2.j0(-833123023);
                }
                i0Var2.s(z5);
                it = list.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
                h0Var2 = (h0) next;
                if (h0Var2 != null) {
                    z6 = true;
                } else {
                    z6 = z5;
                }
                if (h0Var2 == null) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                int i112 = i5 << 12;
                d(f0Var, wVar, aVar2, function1, q0Var, t0Var, h0Var2, aVar, z6, z7, i0Var2, (i4 & 126) | 512 | i111 | ((i4 >> 3) & 7168) | (i112 & 57344) | (i112 & 458752) | ((i4 << 12) & 29360128));
                kotlin.jvm.functions.c cVar12 = cVar6;
                cVar12.invoke(wVar5, i0Var2, 54);
                a(f0Var, wVar, fVar, function1, i0Var2, (i19 & 112) | 6 | i110 | ((i5 << 3) & 7168) | (i4 & 57344));
                i0Var2.s(true);
                cVar4 = cVar12;
                cVar3 = cVar7;
                function3 = function118;
            }
            z3 = z2;
            jVar = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
            f2Var = (f2) i0Var2.k(i1.q);
            Boolean boolValueOf3 = Boolean.valueOf(z3);
            zH = i0Var2.h(z3) | i0Var2.i(wVar);
            objU = i0Var2.U();
            if (zH) {
                w0Var2 = w0Var;
                if (objU == w0Var2) {
                }
                androidx.compose.runtime.j.g(i0Var2, boolValueOf3, (Function2) objU);
                k0Var = n2.f3607c;
                androidx.compose.ui.q qVarL5 = in.swiggy.android.widget.compose.kit.e.l(qVar.then(k0Var));
                androidx.compose.ui.g gVar6 = androidx.compose.ui.b.f6879a;
                z0 z0VarD9 = androidx.compose.foundation.layout.r.d(gVar6, false);
                z4 = z3;
                int iHashCode9 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM9 = i0Var2.m();
                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var2, qVarL5);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                Function2 function119 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, z0VarD9, function119);
                Function2 function1110 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM9, function1110);
                Integer numValueOf5 = Integer.valueOf(iHashCode9);
                Function2 function1111 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf5, function1111);
                Function1 function1112 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function1112);
                Function2 function1113 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD9, function1113);
                zI = i0Var2.i(wVar);
                objU2 = i0Var2.U();
                if (zI) {
                    objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                    i0Var2.t0(objU2);
                } else {
                    objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                    i0Var2.t0(objU2);
                }
                androidx.compose.ui.q qVarB9 = androidx.compose.ui.draw.n.b(n1.f(k0Var, (Function1) objU2));
                objU3 = i0Var2.U();
                i3 = 22;
                if (objU3 == w0Var2) {
                    objU3 = new d1(i3, function4);
                    i0Var2.t0(objU3);
                }
                androidx.compose.ui.q qVarB10 = j1.b(qVarB9, (Function1) objU3);
                z0 z0VarD10 = androidx.compose.foundation.layout.r.d(gVar6, false);
                Function1 function1114 = function4;
                int iHashCode10 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM10 = i0Var2.m();
                androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var2, qVarB10);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD10, function119);
                androidx.compose.runtime.j.r(i0Var2, kVarM10, function1110);
                androidx.activity.a.u(iHashCode10, i0Var2, function1111, i0Var2, function1112);
                androidx.compose.runtime.j.r(i0Var2, qVarD10, function1113);
                int i113 = i4 << 3;
                int i114 = i113 & 896;
                int i115 = (i4 >> 9) & 896;
                w0Var3 = w0Var2;
                f(f0Var, false, wVar, list, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var2, (i4 & 14) | i114 | (i113 & 7168) | (i113 & 57344) | (i113 & 458752) | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), (i5 & 126) | 512 | i115, 66);
                i0Var2 = i0Var2;
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3660a;
                cVar7.invoke(wVar6, i0Var2, 54);
                i0Var2.s(true);
                if (z4) {
                    i0Var2.j0(-821084452);
                    coil3.compose.o oVar5 = aVar2.f36662c;
                    androidx.compose.ui.layout.n nVar5 = androidx.compose.ui.layout.o.f7684g;
                    androidx.compose.ui.q qVarJ5 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(k0Var, oVar5, null, nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "filter_suggestions_blur_overlay");
                    objU4 = i0Var2.U();
                    if (objU4 == w0Var3) {
                        objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar5 = (androidx.compose.foundation.interaction.l) objU4;
                    zI2 = i0Var2.i(jVar) | i0Var2.g(f2Var);
                    objU5 = i0Var2.U();
                    if (zI2) {
                        objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                        i0Var2.t0(objU5);
                    } else {
                        objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                        i0Var2.t0(objU5);
                    }
                    z5 = false;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarJ5, lVar5, null, false, null, null, (Function0) objU5, 28), i0Var2, 0);
                    androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f), aVar2.f36663d, null, nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "blur_shadow"), i0Var2, 0);
                } else {
                    z5 = false;
                    i0Var2.j0(-833123023);
                }
                i0Var2.s(z5);
                it = list.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
                h0Var2 = (h0) next;
                if (h0Var2 != null) {
                    z6 = true;
                } else {
                    z6 = z5;
                }
                if (h0Var2 == null) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                int i116 = i5 << 12;
                d(f0Var, wVar, aVar2, function1, q0Var, t0Var, h0Var2, aVar, z6, z7, i0Var2, (i4 & 126) | 512 | i115 | ((i4 >> 3) & 7168) | (i116 & 57344) | (i116 & 458752) | ((i4 << 12) & 29360128));
                kotlin.jvm.functions.c cVar13 = cVar6;
                cVar13.invoke(wVar6, i0Var2, 54);
                a(f0Var, wVar, fVar, function1, i0Var2, (i113 & 112) | 6 | i114 | ((i5 << 3) & 7168) | (i4 & 57344));
                i0Var2.s(true);
                cVar4 = cVar13;
                cVar3 = cVar7;
                function3 = function1114;
            } else {
                w0Var2 = w0Var;
            }
            objU = new SearchResultContentKt$SearchResultContent$2$1(z3, wVar, null);
            i0Var2.t0(objU);
            androidx.compose.runtime.j.g(i0Var2, boolValueOf3, (Function2) objU);
            k0Var = n2.f3607c;
            androidx.compose.ui.q qVarL6 = in.swiggy.android.widget.compose.kit.e.l(qVar.then(k0Var));
            androidx.compose.ui.g gVar7 = androidx.compose.ui.b.f6879a;
            z0 z0VarD11 = androidx.compose.foundation.layout.r.d(gVar7, false);
            z4 = z3;
            int iHashCode11 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM11 = i0Var2.m();
            androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var2, qVarL6);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function1115 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD11, function1115);
            Function2 function1116 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM11, function1116);
            Integer numValueOf6 = Integer.valueOf(iHashCode11);
            Function2 function1117 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf6, function1117);
            Function1 function1118 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1118);
            Function2 function1119 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD11, function1119);
            zI = i0Var2.i(wVar);
            objU2 = i0Var2.U();
            if (zI) {
                objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                i0Var2.t0(objU2);
            } else {
                objU2 = new in.swiggy.android.commonsui.ui.arch.c(wVar, 11);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarB11 = androidx.compose.ui.draw.n.b(n1.f(k0Var, (Function1) objU2));
            objU3 = i0Var2.U();
            i3 = 22;
            if (objU3 == w0Var2) {
                objU3 = new d1(i3, function4);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarB12 = j1.b(qVarB11, (Function1) objU3);
            z0 z0VarD12 = androidx.compose.foundation.layout.r.d(gVar7, false);
            Function1 function11110 = function4;
            int iHashCode12 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM12 = i0Var2.m();
            androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var2, qVarB12);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD12, function1115);
            androidx.compose.runtime.j.r(i0Var2, kVarM12, function1116);
            androidx.activity.a.u(iHashCode12, i0Var2, function1117, i0Var2, function1118);
            androidx.compose.runtime.j.r(i0Var2, qVarD12, function1119);
            int i117 = i4 << 3;
            int i118 = i117 & 896;
            int i119 = (i4 >> 9) & 896;
            w0Var3 = w0Var2;
            f(f0Var, false, wVar, list, aVar, function1, null, z, h0Var, gVar, q0Var, t0Var, aVar2, i0Var2, (i4 & 14) | i118 | (i117 & 7168) | (i117 & 57344) | (i117 & 458752) | (i4 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), (i5 & 126) | 512 | i119, 66);
            i0Var2 = i0Var2;
            androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3660a;
            cVar7.invoke(wVar7, i0Var2, 54);
            i0Var2.s(true);
            if (z4) {
                i0Var2.j0(-821084452);
                coil3.compose.o oVar6 = aVar2.f36662c;
                androidx.compose.ui.layout.n nVar6 = androidx.compose.ui.layout.o.f7684g;
                androidx.compose.ui.q qVarJ6 = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(k0Var, oVar6, null, nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "filter_suggestions_blur_overlay");
                objU4 = i0Var2.U();
                if (objU4 == w0Var3) {
                    objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                }
                androidx.compose.foundation.interaction.l lVar6 = (androidx.compose.foundation.interaction.l) objU4;
                zI2 = i0Var2.i(jVar) | i0Var2.g(f2Var);
                objU5 = i0Var2.U();
                if (zI2) {
                    objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                    i0Var2.t0(objU5);
                } else {
                    objU5 = new in.swiggy.android.commonapp.search.compose.result.r(22, jVar, f2Var);
                    i0Var2.t0(objU5);
                }
                z5 = false;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarJ6, lVar6, null, false, null, null, (Function0) objU5, 28), i0Var2, 0);
                androidx.compose.foundation.layout.r.a(in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.draw.n.c(n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f), aVar2.f36663d, null, nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 52), "blur_shadow"), i0Var2, 0);
            } else {
                z5 = false;
                i0Var2.j0(-833123023);
            }
            i0Var2.s(z5);
            it = list.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l));
            h0Var2 = (h0) next;
            if (h0Var2 != null) {
                z6 = true;
            } else {
                z6 = z5;
            }
            if (h0Var2 == null) {
                z7 = z5;
            } else {
                z7 = z5;
            }
            int i1110 = i5 << 12;
            d(f0Var, wVar, aVar2, function1, q0Var, t0Var, h0Var2, aVar, z6, z7, i0Var2, (i4 & 126) | 512 | i119 | ((i4 >> 3) & 7168) | (i1110 & 57344) | (i1110 & 458752) | ((i4 << 12) & 29360128));
            kotlin.jvm.functions.c cVar14 = cVar6;
            cVar14.invoke(wVar7, i0Var2, 54);
            a(f0Var, wVar, fVar, function1, i0Var2, (i117 & 112) | 6 | i118 | ((i5 << 3) & 7168) | (i4 & 57344));
            i0Var2.s(true);
            cVar4 = cVar14;
            cVar3 = cVar7;
            function3 = function11110;
        } else {
            i0Var2.c0();
            function3 = function2;
            cVar3 = cVar;
            cVar4 = cVar2;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(wVar, list, aVar, function1, aVar2, qVar, z, h0Var, gVar, q0Var, t0Var, fVar, function3, cVar3, cVar4, i2) { // from class: in.swiggy.android.compose.search.screen.s
                public final /* synthetic */ w b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ List f37412c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.factory.a f37413d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f37414e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.search.result.filters.a f37415f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f37416g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f37417h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ h0 f37418i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.search.result.loading.g f37419j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ q0 f37420k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ t0 f37421l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.compose.search.result.overlays.f f37422m;
                public final /* synthetic */ Function1 n;
                public final /* synthetic */ kotlin.jvm.functions.c o;
                public final /* synthetic */ kotlin.jvm.functions.c p;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(262145);
                    v.c(this.f37411a, this.b, this.f37412c, this.f37413d, this.f37414e, this.f37415f, this.f37416g, this.f37417h, this.f37418i, this.f37419j, this.f37420k, this.f37421l, this.f37422m, this.n, this.o, this.p, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void d(in.swiggy.android.compose.search.result.f0 r48, in.swiggy.android.compose.search.screen.w r49, in.swiggy.android.compose.search.result.filters.a r50, kotlin.jvm.functions.Function1 r51, in.swiggy.android.compose.search.result.filters.q0 r52, in.swiggy.android.compose.search.result.filters.t0 r53, in.swiggy.android.widget.compose.kit.h0 r54, in.swiggy.android.widget.compose.factory.a r55, boolean r56, boolean r57, androidx.compose.runtime.m r58, int r59) {
        /*
            Method dump skipped, instruction units count: 1756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.search.screen.v.d(in.swiggy.android.compose.search.result.f0, in.swiggy.android.compose.search.screen.w, in.swiggy.android.compose.search.result.filters.a, kotlin.jvm.functions.Function1, in.swiggy.android.compose.search.result.filters.q0, in.swiggy.android.compose.search.result.filters.t0, in.swiggy.android.widget.compose.kit.h0, in.swiggy.android.widget.compose.factory.a, boolean, boolean, androidx.compose.runtime.m, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x01df  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    public static final void e(final in.swiggy.android.compose.search.result.f0 f0Var, final in.swiggy.android.compose.search.result.filters.i0 i0Var, final w wVar, final in.swiggy.android.compose.search.result.filters.a aVar, final boolean z, final boolean z2, final boolean z3, final Function1 function1, final y2 y2Var, final in.swiggy.android.compose.search.result.f0 f0Var2, final boolean z4, final f fVar, final String str, androidx.compose.ui.q qVar, Pair pair, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        i0 i0Var2;
        androidx.compose.ui.q qVar2;
        final Pair pair2;
        int i8;
        boolean z5;
        boolean z6;
        boolean z7;
        Pair pair3;
        boolean z8;
        i0 i0Var3;
        w0 w0Var;
        int i9;
        final in.swiggy.android.compose.search.result.filters.i0 i0Var4;
        final int i10;
        i0 i0Var5 = (i0) mVar;
        i0Var5.l0(699815522);
        if ((i2 & 6) == 0) {
            i5 = (i0Var5.i(f0Var) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= i0Var5.i(i0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var5.i(wVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= (i2 & 4096) == 0 ? i0Var5.g(aVar) : i0Var5.i(aVar) ? 2048 : 1024;
        }
        if ((196608 & i2) == 0) {
            i5 |= i0Var5.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i5 |= i0Var5.h(z3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i5 |= i0Var5.i(function1) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= i0Var5.g(y2Var) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= i0Var5.i(f0Var2) ? 536870912 : 268435456;
        }
        int i11 = i5;
        int i12 = i3 | (i0Var5.h(z4) ? 4 : 2) | (i0Var5.i(fVar) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i12 |= i0Var5.g(str) ? 256 : 128;
        }
        int i13 = i12;
        int i14 = i4 & 8192;
        if (i14 != 0) {
            i6 = i13 | 3072;
        } else {
            int i15 = i13;
            if ((i3 & 3072) == 0) {
                i15 |= i0Var5.g(qVar) ? 2048 : 1024;
            }
            i6 = i15;
        }
        int i16 = i4 & 16384;
        if (i16 != 0) {
            i7 = i6 | 24576;
        } else {
            i7 = i6 | (i0Var5.g(pair) ? 16384 : 8192);
        }
        if (i0Var5.Z(i11 & 1, ((i11 & 306775187) == 306775186 && (i7 & 9363) == 9362) ? false : true)) {
            androidx.compose.ui.q qVar3 = i14 != 0 ? androidx.compose.ui.n.b : qVar;
            Pair pair4 = i16 != 0 ? null : pair;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(i0Var.f36747i, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(i0Var.f36749k, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            boolean z9 = f0Var.f36595f;
            in.swiggy.android.compose.search.result.b0 b0Var = f0Var.f36592c;
            if (z9) {
                Map map = b0Var.D;
                if (map != null) {
                    i8 = i7;
                    z5 = true;
                    boolean z10 = map.isEmpty() ^ true;
                    z6 = z10 ? z5 : false;
                    if (z6 || b0Var.E) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    boolean z11 = (z3 ? z7 : !((Boolean) wVar.f37444j.b.getValue()).booleanValue() || z7) ? false : z5;
                    if (((in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle.getValue()).f36734j || ((i0Var == f0Var.f36602m && z2) || !z11)) {
                        qVar2 = qVar3;
                        i0Var2 = i0Var5;
                        pair3 = pair4;
                        z8 = false;
                        i0Var2.j0(402592032);
                    } else {
                        i0Var5.j0(434831319);
                        in.swiggy.android.compose.search.result.filters.h0 h0Var = (in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle.getValue();
                        androidx.camera.core.imagecapture.k kVar = i0Var.b;
                        Map map2 = i0Var.f36741c;
                        in.swiggy.android.compose.search.result.filters.c cVar = (in.swiggy.android.compose.search.result.filters.c) y2VarCollectAsStateWithLifecycle2.getValue();
                        boolean zI = i0Var5.i(i0Var);
                        Object objU = i0Var5.U();
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zI || objU == w0Var2) {
                            i0Var3 = i0Var5;
                            w0Var = w0Var2;
                            i9 = 8388608;
                            i0Var4 = i0Var;
                            SearchResultContentKt$SearchResultFacetRow$1$1 searchResultContentKt$SearchResultFacetRow$1$1 = new SearchResultContentKt$SearchResultFacetRow$1$1(1, i0Var4, in.swiggy.android.compose.search.result.filters.i0.class, "onHorizontalScroll", "onHorizontalScroll(Lin/swiggy/android/widget/discovery/facets/compose/kit/DiscoveryFacetsHorizontalScrollState;)V", 0);
                            i0Var3.t0(searchResultContentKt$SearchResultFacetRow$1$1);
                            objU = searchResultContentKt$SearchResultFacetRow$1$1;
                        } else {
                            w0Var = w0Var2;
                            i0Var3 = i0Var5;
                            i9 = 8388608;
                            i0Var4 = i0Var;
                        }
                        kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU;
                        androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar3, str);
                        int i17 = i11 & 29360128;
                        boolean zI2 = (i17 == i9) | i0Var3.i(i0Var4);
                        Object objU2 = i0Var3.U();
                        w0 w0Var3 = w0Var;
                        if (zI2 || objU2 == w0Var3) {
                            z8 = false;
                            final ?? r3 = 0 == true ? 1 : 0;
                            objU2 = new Function1() { // from class: in.swiggy.android.compose.search.screen.n
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i18 = r3;
                                    in.swiggy.android.compose.search.result.filters.i0 i0Var6 = i0Var4;
                                    Function1 function2 = function1;
                                    switch (i18) {
                                        case 0:
                                            in.swiggy.android.compose.search.result.filters.g0 g0Var = (in.swiggy.android.compose.search.result.filters.g0) obj;
                                            g0Var.getClass();
                                            function2.invoke(new in.swiggy.android.compose.search.core.c0(i0Var6, g0Var));
                                            break;
                                        default:
                                            String str2 = (String) obj;
                                            str2.getClass();
                                            function2.invoke(new in.swiggy.android.compose.search.core.d0(i0Var6, str2));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU2);
                        } else {
                            z8 = false;
                        }
                        Function1 function2 = (Function1) objU2;
                        boolean zI3 = (i17 == i9 ? true : z8) | i0Var3.i(i0Var4);
                        Object objU3 = i0Var3.U();
                        if (zI3 != 0 || objU3 == w0Var3) {
                            i10 = 1;
                            objU3 = new Function1() { // from class: in.swiggy.android.compose.search.screen.n
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    int i18 = i10;
                                    in.swiggy.android.compose.search.result.filters.i0 i0Var6 = i0Var4;
                                    Function1 function3 = function1;
                                    switch (i18) {
                                        case 0:
                                            in.swiggy.android.compose.search.result.filters.g0 g0Var = (in.swiggy.android.compose.search.result.filters.g0) obj;
                                            g0Var.getClass();
                                            function3.invoke(new in.swiggy.android.compose.search.core.c0(i0Var6, g0Var));
                                            break;
                                        default:
                                            String str2 = (String) obj;
                                            str2.getClass();
                                            function3.invoke(new in.swiggy.android.compose.search.core.d0(i0Var6, str2));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU3);
                        } else {
                            i10 = 1;
                        }
                        Function1 function3 = (Function1) objU3;
                        Function1 function4 = (Function1) fVar2;
                        ?? r1 = (((((((i0Var3.i(fVar) ? 1 : 0) | ((i11 & 234881024) == 67108864 ? i10 : z8)) == true ? 1 : 0) | ((i8 & 14) == 4 ? i10 : z8)) == true ? 1 : 0) | (i0Var3.i(f0Var2) ? 1 : 0)) == true ? 1 : 0) | (i0Var3.i(i0Var4) ? 1 : 0);
                        Object objU4 = i0Var3.U();
                        if (r1 != 0 || objU4 == w0Var3) {
                            objU4 = new o(y2Var, fVar, z4, f0Var2, i0Var4, 0);
                            i0Var3.t0(objU4);
                        }
                        i0Var2 = i0Var3;
                        qVar2 = qVar3;
                        pair3 = pair4;
                        n0.a(h0Var, function2, function3, function4, (Function0) objU4, aVar, kVar, map2, cVar, false, pair3, qVarJ, i0Var2, (458752 & (i11 << 6)) | 805568512, ((i8 >> 9) & 112) | 6, 0);
                    }
                    i0Var2.s(z8);
                    pair2 = pair3;
                } else {
                    i8 = i7;
                    z5 = true;
                }
                if (z10) {
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (z3) {
                }
                if (((in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle.getValue()).f36734j) {
                    qVar2 = qVar3;
                    i0Var2 = i0Var5;
                    pair3 = pair4;
                    z8 = false;
                    i0Var2.j0(402592032);
                } else {
                    qVar2 = qVar3;
                    i0Var2 = i0Var5;
                    pair3 = pair4;
                    z8 = false;
                    i0Var2.j0(402592032);
                }
                i0Var2.s(z8);
                pair2 = pair3;
            } else {
                i8 = i7;
                z5 = true;
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (z3) {
            }
            if (((in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle.getValue()).f36734j) {
                qVar2 = qVar3;
                i0Var2 = i0Var5;
                pair3 = pair4;
                z8 = false;
                i0Var2.j0(402592032);
            } else {
                qVar2 = qVar3;
                i0Var2 = i0Var5;
                pair3 = pair4;
                z8 = false;
                i0Var2.j0(402592032);
            }
            i0Var2.s(z8);
            pair2 = pair3;
        } else {
            i0Var2 = i0Var5;
            i0Var2.c0();
            qVar2 = qVar;
            pair2 = pair;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            final androidx.compose.ui.q qVar4 = qVar2;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.screen.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    v.e(f0Var, i0Var, wVar, aVar, z, z2, z3, function1, y2Var, f0Var2, z4, fVar, str, qVar4, pair2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:205:0x040a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0412  */
    /* JADX WARN: Code duplicated, block: B:211:0x041d  */
    /* JADX WARN: Code duplicated, block: B:214:0x043c  */
    /* JADX WARN: Code duplicated, block: B:217:0x0443 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x0449  */
    public static final void f(final in.swiggy.android.compose.search.result.f0 f0Var, boolean z, final w wVar, final List list, final in.swiggy.android.widget.compose.factory.a aVar, final Function1 function1, androidx.compose.ui.q qVar, final boolean z2, final h0 h0Var, final in.swiggy.android.compose.search.result.loading.g gVar, final q0 q0Var, final t0 t0Var, final in.swiggy.android.compose.search.result.filters.a aVar2, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        int i5;
        boolean z3;
        int i6;
        i0 i0Var;
        final androidx.compose.ui.q qVar2;
        final boolean z4;
        h1 h1Var;
        Object next;
        boolean z5;
        Object searchResultContentKt$SearchResultViewport$1$1;
        w0 w0Var;
        i0 i0Var2;
        y2 y2Var;
        androidx.compose.foundation.lazy.d0 d0Var;
        Object searchResultContentKt$SearchResultViewport$2$1;
        h0 h0Var2;
        w wVar2;
        t0 t0Var2;
        boolean z6;
        androidx.compose.ui.q qVarA;
        boolean z7;
        Object objU;
        Function1 function2;
        boolean z8;
        boolean z9;
        in.swiggy.android.compose.search.result.f0 f0Var2 = f0Var;
        list.getClass();
        aVar.getClass();
        function1.getClass();
        aVar2.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1574897515);
        if ((i2 & 6) == 0) {
            i5 = (i0Var3.i(f0Var2) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
            z3 = z;
        } else {
            z3 = z;
            if ((i2 & 48) == 0) {
                i5 |= i0Var3.h(z3) ? 32 : 16;
            }
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var3.i(wVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var3.i(list) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= i0Var3.i(aVar) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= i0Var3.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i8 = i5 | 1572864;
        if ((i2 & 12582912) == 0) {
            i8 |= i0Var3.h(z2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i8 |= i0Var3.g(h0Var) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i8 |= (i2 & 1073741824) == 0 ? i0Var3.g(gVar) : i0Var3.i(gVar) ? 536870912 : 268435456;
        }
        int i9 = i8;
        if ((i3 & 6) == 0) {
            i6 = i3 | ((i3 & 8) == 0 ? i0Var3.g(q0Var) : i0Var3.i(q0Var) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= (i3 & 64) == 0 ? i0Var3.g(t0Var) : i0Var3.i(t0Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= (i3 & 512) == 0 ? i0Var3.g(aVar2) : i0Var3.i(aVar2) ? 256 : 128;
        }
        int i10 = i6;
        if (i0Var3.Z(i9 & 1, ((i9 & 306783379) == 306783378 && (i10 & 147) == 146) ? false : true)) {
            boolean z10 = i7 != 0 ? false : z3;
            androidx.compose.foundation.lazy.d0 d0Var2 = wVar.f37436a;
            boolean z11 = wVar.f37438d;
            androidx.compose.runtime.internal.f fVarD = null;
            t0 t0Var3 = z11 ? t0Var : null;
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var3);
            h1 h1VarW2 = androidx.compose.runtime.t.w(f0Var2, i0Var3);
            h1 h1VarW3 = androidx.compose.runtime.t.w(Boolean.valueOf(z11), i0Var3);
            int i11 = i9 >> 9;
            h1 h1VarW4 = androidx.compose.runtime.t.w(list, i0Var3);
            t0 t0Var4 = t0Var3;
            y2 y2Var2 = (y2) i0Var3.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            int i12 = ((Context) i0Var3.k(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics().heightPixels;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    h1Var = h1VarW2;
                    next = null;
                    break;
                } else {
                    next = it.next();
                    h1Var = h1VarW2;
                    if (((h0) next).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                        break;
                    } else {
                        h1VarW2 = h1Var;
                    }
                }
            }
            h0 h0Var3 = (h0) next;
            boolean zBooleanValue = ((Boolean) wVar.f37444j.f37286a.getValue()).booleanValue();
            if (f0Var2 == null) {
                z5 = false;
            } else {
                if (f0Var2.f36595f) {
                    in.swiggy.android.compose.search.result.b0 b0Var = f0Var2.f36592c;
                    if (b0Var.D == null || b0Var.E) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                } else {
                    z9 = false;
                }
                if (z9) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            boolean z12 = z5;
            Object[] objArr = {h0Var, d0Var2, Boolean.valueOf(z11), f0Var2 != null ? Boolean.valueOf(f0Var2.f36595f) : null, y2Var2.getValue()};
            boolean zG = ((i9 & 234881024) == 67108864) | i0Var3.g(y2Var2) | i0Var3.h(z11) | i0Var3.i(f0Var2) | i0Var3.g(h1VarW4) | i0Var3.g(d0Var2) | i0Var3.e(i12) | i0Var3.g(h1VarW);
            Object objU2 = i0Var3.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU2 == w0Var2) {
                w0Var = w0Var2;
                i0Var2 = i0Var3;
                searchResultContentKt$SearchResultViewport$1$1 = new SearchResultContentKt$SearchResultViewport$1$1(h0Var, y2Var2, z11, f0Var2, d0Var2, i12, h1VarW4, h1VarW, null);
                y2Var = y2Var2;
                d0Var = d0Var2;
                f0Var2 = f0Var2;
                i0Var2.t0(searchResultContentKt$SearchResultViewport$1$1);
            } else {
                d0Var = d0Var2;
                w0Var = w0Var2;
                y2Var = y2Var2;
                searchResultContentKt$SearchResultViewport$1$1 = objU2;
                i0Var2 = i0Var3;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) searchResultContentKt$SearchResultViewport$1$1, i0Var2);
            Object[] objArr2 = {d0Var, f0Var2 != null ? f0Var2.f36592c : null, Boolean.valueOf(z11), y2Var.getValue()};
            boolean zI = i0Var2.i(f0Var2) | i0Var2.h(z11) | i0Var2.g(d0Var) | i0Var2.g(h1VarW4) | i0Var2.g(h1VarW) | i0Var2.g(y2Var) | i0Var2.g(r25) | i0Var2.i(wVar);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                searchResultContentKt$SearchResultViewport$2$1 = new SearchResultContentKt$SearchResultViewport$2$1(f0Var2, z11, d0Var, h1VarW4, y2Var, r25, wVar, h1VarW, null);
                h0Var2 = r25;
                wVar2 = wVar;
                i0Var2.t0(searchResultContentKt$SearchResultViewport$2$1);
            } else {
                searchResultContentKt$SearchResultViewport$2$1 = objU3;
                wVar2 = wVar;
                h0Var2 = h0Var3;
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) searchResultContentKt$SearchResultViewport$2$1, i0Var2);
            boolean z13 = z10;
            k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(in.swiggy.android.widget.compose.kit.e.l(k0Var), "search_results_container");
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (t0Var4 == null || f0Var2 == null) {
                t0Var2 = t0Var4;
                z6 = false;
                i0Var2.j0(-1647865891);
                i0Var2.s(false);
                qVarA = nVar;
            } else {
                i0Var2.j0(-1647875236);
                boolean zG2 = i0Var2.g(h1VarW) | i0Var2.i(f0Var2);
                Object objU4 = i0Var2.U();
                if (zG2 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.commonapp.search.compose.result.r(20, f0Var2, h1VarW);
                    i0Var2.t0(objU4);
                }
                Function0 function0 = (Function0) objU4;
                h1 h1Var2 = h1Var;
                boolean zG3 = i0Var2.g(y2Var) | i0Var2.g(h1VarW3) | i0Var2.g(h1Var2) | i0Var2.i(f0Var2);
                Object objU5 = i0Var2.U();
                if (zG3 || objU5 == w0Var) {
                    in.swiggy.android.compose.search.result.f0 f0Var3 = f0Var2;
                    j0 j0Var = new j0(y2Var, f0Var3, h1VarW3, h1Var2, 14);
                    f0Var2 = f0Var3;
                    i0Var2.t0(j0Var);
                    objU5 = j0Var;
                }
                Function0 function3 = (Function0) objU5;
                function0.getClass();
                function3.getClass();
                t0Var2 = t0Var4;
                h1 h1VarW5 = androidx.compose.runtime.t.w(t0Var2, i0Var2);
                h1 h1VarW6 = androidx.compose.runtime.t.w(function0, i0Var2);
                h1 h1VarW7 = androidx.compose.runtime.t.w(function3, i0Var2);
                Boolean boolValueOf = Boolean.valueOf(t0Var2.f36828a);
                boolean zG4 = i0Var2.g(h1VarW5) | i0Var2.g(h1VarW7) | i0Var2.g(h1VarW6);
                Object objU6 = i0Var2.U();
                if (zG4 || objU6 == w0Var) {
                    objU6 = new s0(h1VarW5, h1VarW7, h1VarW6);
                    i0Var2.t0(objU6);
                }
                qVarA = androidx.compose.ui.input.pointer.f0.a(nVar, boolValueOf, (PointerInputEventHandler) objU6);
                z6 = false;
                i0Var2.s(false);
            }
            androidx.compose.ui.q qVarThen = qVarJ.then(qVarA);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z6);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            float f2 = wVar2.f37443i;
            float f3 = ((androidx.compose.ui.unit.g) wVar2.f37445k.getValue()).f8729a;
            boolean z14 = h0Var2 != null && zBooleanValue;
            boolean z15 = h0Var2 != null;
            if ((f0Var2 != null ? f0Var2.f36602m : null) != null) {
                if (q0Var != null) {
                    z8 = true;
                    boolean z16 = q0Var.f36821d;
                    boolean z17 = z16 ? z8 : false;
                    if (t0Var2 == null) {
                        i0Var2.j0(1481056986);
                    } else {
                        i0Var2.j0(1481056987);
                        fVarD = androidx.compose.runtime.internal.g.d(892223900, new in.swiggy.android.compose.search.result.filters.j0(4, wVar2, t0Var2), i0Var2);
                    }
                    i0Var2.s(false);
                    z7 = (i9 & 458752) == 131072;
                    objU = i0Var2.U();
                    if (!z7 || objU == w0Var) {
                        function2 = function1;
                        objU = new in.swiggy.address.formV2.ui.common.d(8, function2);
                        i0Var2.t0(objU);
                    } else {
                        function2 = function1;
                    }
                    i0 i0Var4 = i0Var2;
                    b(f0Var2, z13, list, gVar, z2, f2, wVar2, f3, d0Var, aVar, h0Var2, z14, z15, z12, aVar2, z17, (Function0) objU, function2, k0Var, fVarD, i0Var4, (i9 & 126) | ((i9 >> 3) & 896) | ((i9 >> 18) & 7168) | (i11 & 57344) | ((i9 << 12) & 3670016) | ((i9 << 15) & 1879048192), ((i10 << 9) & 458752) | 805571584 | ((i9 << 9) & 234881024));
                    i0Var = i0Var4;
                    i0Var.s(true);
                    z4 = z13;
                    qVar2 = nVar;
                } else {
                    z8 = true;
                }
                if (z16) {
                }
                if (t0Var2 == null) {
                    i0Var2.j0(1481056986);
                } else {
                    i0Var2.j0(1481056987);
                    fVarD = androidx.compose.runtime.internal.g.d(892223900, new in.swiggy.android.compose.search.result.filters.j0(4, wVar2, t0Var2), i0Var2);
                }
                i0Var2.s(false);
                if ((i9 & 458752) == 131072) {
                }
                objU = i0Var2.U();
                if (z7) {
                    function2 = function1;
                    objU = new in.swiggy.address.formV2.ui.common.d(8, function2);
                    i0Var2.t0(objU);
                } else {
                    function2 = function1;
                    objU = new in.swiggy.address.formV2.ui.common.d(8, function2);
                    i0Var2.t0(objU);
                }
                i0 i0Var5 = i0Var2;
                b(f0Var2, z13, list, gVar, z2, f2, wVar2, f3, d0Var, aVar, h0Var2, z14, z15, z12, aVar2, z17, (Function0) objU, function2, k0Var, fVarD, i0Var5, (i9 & 126) | ((i9 >> 3) & 896) | ((i9 >> 18) & 7168) | (i11 & 57344) | ((i9 << 12) & 3670016) | ((i9 << 15) & 1879048192), ((i10 << 9) & 458752) | 805571584 | ((i9 << 9) & 234881024));
                i0Var = i0Var5;
                i0Var.s(true);
                z4 = z13;
                qVar2 = nVar;
            }
            if (t0Var2 == null) {
                i0Var2.j0(1481056986);
            } else {
                i0Var2.j0(1481056987);
                fVarD = androidx.compose.runtime.internal.g.d(892223900, new in.swiggy.android.compose.search.result.filters.j0(4, wVar2, t0Var2), i0Var2);
            }
            i0Var2.s(false);
            if ((i9 & 458752) == 131072) {
            }
            objU = i0Var2.U();
            if (z7) {
                function2 = function1;
                objU = new in.swiggy.address.formV2.ui.common.d(8, function2);
                i0Var2.t0(objU);
            } else {
                function2 = function1;
                objU = new in.swiggy.address.formV2.ui.common.d(8, function2);
                i0Var2.t0(objU);
            }
            i0 i0Var6 = i0Var2;
            b(f0Var2, z13, list, gVar, z2, f2, wVar2, f3, d0Var, aVar, h0Var2, z14, z15, z12, aVar2, z17, (Function0) objU, function2, k0Var, fVarD, i0Var6, (i9 & 126) | ((i9 >> 3) & 896) | ((i9 >> 18) & 7168) | (i11 & 57344) | ((i9 << 12) & 3670016) | ((i9 << 15) & 1879048192), ((i10 << 9) & 458752) | 805571584 | ((i9 << 9) & 234881024));
            i0Var = i0Var6;
            i0Var.s(true);
            z4 = z13;
            qVar2 = nVar;
        } else {
            i0Var = i0Var3;
            i0Var.c0();
            qVar2 = qVar;
            z4 = z3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.screen.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    v.f(f0Var, z4, wVar, list, aVar, function1, qVar2, z2, h0Var, gVar, q0Var, t0Var, aVar2, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:110:0x0207 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x0209  */
    /* JADX WARN: Code duplicated, block: B:114:0x024b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0261  */
    /* JADX WARN: Code duplicated, block: B:126:0x0282 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0284  */
    /* JADX WARN: Code duplicated, block: B:130:0x029c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x029e  */
    /* JADX WARN: Code duplicated, block: B:134:0x02b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:138:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x0309  */
    /* JADX WARN: Code duplicated, block: B:142:0x0332  */
    /* JADX WARN: Code duplicated, block: B:144:0x0337  */
    /* JADX WARN: Code duplicated, block: B:147:0x0369 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x036b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0378 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x037a  */
    /* JADX WARN: Code duplicated, block: B:154:0x037e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x0384 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0386 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0392  */
    /* JADX WARN: Code duplicated, block: B:70:0x0141  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a7 A[PHI: r31
  0x01a7: PHI (r31v8 boolean) = (r31v1 boolean), (r31v9 boolean) binds: [B:95:0x01a5, B:93:0x019e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9  */
    public static final w g(in.swiggy.android.compose.search.result.f0 f0Var, boolean z, q0 q0Var, d dVar, androidx.compose.runtime.m mVar, int i2) {
        y2 y2VarCollectAsStateWithLifecycle;
        y2 y2VarCollectAsStateWithLifecycle2;
        in.swiggy.android.compose.search.result.filters.h0 h0Var;
        boolean z2;
        boolean zH;
        Object objU;
        boolean z3;
        f fVar;
        boolean zI;
        int i3;
        boolean z4;
        boolean z5;
        boolean zD;
        Object objU2;
        f fVar2;
        w0 w0Var;
        int i4;
        boolean zG;
        Object objU3;
        h1 h1Var;
        boolean zG2;
        Object objU4;
        h1 h1Var2;
        boolean zI2;
        Object objU5;
        boolean zG3;
        Object objU6;
        float f2;
        boolean zG4;
        Object objU7;
        h1 h1Var3;
        boolean zG5;
        Object objU8;
        h1 h1Var4;
        int iS;
        float fS;
        float fS2;
        boolean zG6;
        Object objU9;
        float f3;
        boolean z6;
        in.swiggy.android.compose.search.result.filters.h0 h0Var2;
        y2 y2VarB;
        boolean zG7;
        Object objU10;
        float f4;
        float f5;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar;
        in.swiggy.android.widget.discovery.facets.compose.kit.j jVar;
        in.swiggy.android.compose.search.result.filters.i0 i0Var;
        in.swiggy.android.compose.search.result.filters.i0 i0Var2;
        d dVar2 = dVar;
        in.swiggy.android.compose.search.result.b0 b0Var = f0Var != null ? f0Var.f36592c : null;
        Object[] objArr = {Integer.valueOf(b0Var != null ? System.identityHashCode(b0Var) : 0)};
        androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
        i0 i0Var3 = (i0) mVar;
        boolean zI3 = i0Var3.i(f0Var);
        Object objU11 = i0Var3.U();
        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
        if (zI3 || objU11 == w0Var2) {
            objU11 = new in.swiggy.android.compose.cartcrouton.f(f0Var, 10);
            i0Var3.t0(objU11);
        }
        androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) androidx.compose.runtime.saveable.k.b(objArr, eVar, (Function0) objU11, i0Var3, 0);
        kotlinx.coroutines.flow.e0 e0Var = (f0Var == null || (i0Var2 = f0Var.f36601l) == null) ? null : i0Var2.f36747i;
        if (e0Var == null) {
            i0Var3.j0(1863254437);
            i0Var3.s(false);
            y2VarCollectAsStateWithLifecycle = null;
        } else {
            i0Var3.j0(-1879557668);
            y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            i0Var3.s(false);
        }
        in.swiggy.android.compose.search.result.filters.h0 h0Var3 = y2VarCollectAsStateWithLifecycle != null ? (in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle.getValue() : null;
        kotlinx.coroutines.flow.e0 e0Var2 = (f0Var == null || (i0Var = f0Var.f36602m) == null) ? null : i0Var.f36747i;
        if (e0Var2 == null) {
            i0Var3.j0(1863354629);
            i0Var3.s(false);
            y2VarCollectAsStateWithLifecycle2 = null;
        } else {
            i0Var3.j0(-1879554436);
            y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(e0Var2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            i0Var3.s(false);
        }
        in.swiggy.android.compose.search.result.filters.h0 h0Var4 = y2VarCollectAsStateWithLifecycle2 != null ? (in.swiggy.android.compose.search.result.filters.h0) y2VarCollectAsStateWithLifecycle2.getValue() : null;
        boolean z7 = h0Var3 != null && h0Var3.f36734j;
        boolean z8 = h0Var4 != null && h0Var4.f36734j;
        boolean z9 = ((f0Var != null ? f0Var.f36602m : null) == null || q0Var == null || !q0Var.f36821d) ? false : true;
        int i5 = ((i2 << 3) & 896) | (i2 & 7168);
        d0Var.getClass();
        androidx.compose.foundation.lazy.z zVar = d0Var.f3759e;
        androidx.compose.runtime.z2 z2Var = i1.f8066h;
        androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var3.k(z2Var);
        float fV0 = dVar3.v0(16.0f);
        float fV1 = dVar3.v0(5.0f);
        boolean z10 = dVar2.f37296a;
        boolean z11 = dVar2.b;
        boolean zG8 = i0Var3.g(d0Var) | i0Var3.h(z7);
        int i6 = (i5 & 896) ^ 384;
        if (i6 <= 256 || !i0Var3.h(z)) {
            h0Var = h0Var4;
            if ((i5 & 384) != 256) {
                z2 = false;
            }
            zH = i0Var3.h(z10) | zG8 | z2 | i0Var3.h(z11);
            objU = i0Var3.U();
            if (zH || objU == w0Var2) {
                if (z7 || (zVar.a() == 0 && zVar.b() < fV0)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU = new f(z3);
                i0Var3.t0(objU);
            }
            fVar = (f) objU;
            Object[] objArr2 = {fVar, d0Var, Float.valueOf(fV0), Float.valueOf(fV1)};
            zI = ((i6 <= 256 && i0Var3.h(z)) || (i5 & 384) == 256) | i0Var3.i(fVar) | i0Var3.g(d0Var) | i0Var3.d(fV0) | i0Var3.h(z7);
            i3 = (i5 & 7168) ^ 3072;
            if (i3 > 2048 || !i0Var3.g(dVar2)) {
                z4 = zI;
                if ((i5 & 3072) != 2048) {
                    z5 = false;
                }
                zD = z4 | z5 | i0Var3.d(fV1);
                objU2 = i0Var3.U();
                if (!zD || objU2 == w0Var2) {
                    fVar2 = fVar;
                    w0Var = w0Var2;
                    i4 = Barcode.FORMAT_PDF417;
                    SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1 searchHeaderScrollKt$rememberSearchHeaderScroll$1$1 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1(z, fVar2, d0Var, fV0, z7, dVar2, fV1, null);
                    d0Var = d0Var;
                    dVar2 = dVar2;
                    i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$1$1);
                    objU2 = searchHeaderScrollKt$rememberSearchHeaderScroll$1$1;
                } else {
                    fVar2 = fVar;
                    i4 = Barcode.FORMAT_PDF417;
                    w0Var = w0Var2;
                }
                androidx.compose.runtime.j.j(objArr2, (Function2) objU2, i0Var3);
                zG = i0Var3.g(fVar2);
                objU3 = i0Var3.U();
                if (zG || objU3 == w0Var) {
                    objU3 = androidx.compose.runtime.t.p(Boolean.TRUE);
                    i0Var3.t0(objU3);
                }
                h1Var = (h1) objU3;
                zG2 = i0Var3.g(fVar2);
                objU4 = i0Var3.U();
                if (zG2 || objU4 == w0Var) {
                    Boolean bool = (Boolean) ((w2) fVar2.b).getValue();
                    bool.getClass();
                    objU4 = androidx.compose.runtime.t.p(bool);
                    i0Var3.t0(objU4);
                }
                h1Var2 = (h1) objU4;
                Boolean bool2 = (Boolean) ((w2) fVar2.f37318a).getValue();
                bool2.getClass();
                Boolean bool3 = (Boolean) ((w2) fVar2.b).getValue();
                bool3.getClass();
                zI2 = i0Var3.i(fVar2) | i0Var3.g(h1Var2) | i0Var3.g(h1Var) | ((i3 <= i4 && i0Var3.g(dVar2)) || (i5 & 3072) == i4);
                objU5 = i0Var3.U();
                if (zI2 || objU5 == w0Var) {
                    f fVar3 = fVar2;
                    SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1 searchHeaderScrollKt$rememberSearchHeaderScroll$2$1 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1(fVar3, dVar2, h1Var2, h1Var, null);
                    fVar2 = fVar3;
                    i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$2$1);
                    objU5 = searchHeaderScrollKt$rememberSearchHeaderScroll$2$1;
                }
                androidx.compose.runtime.j.h(fVar2, bool2, bool3, (Function2) objU5, i0Var3);
                zG3 = i0Var3.g(b0Var);
                objU6 = i0Var3.U();
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (zG3 || objU6 == w0Var) {
                    objU6 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    i0Var3.t0(objU6);
                }
                h1 h1Var5 = (h1) objU6;
                zG4 = i0Var3.g(d0Var);
                objU7 = i0Var3.U();
                if (zG4 || objU7 == w0Var) {
                    objU7 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var3.t0(objU7);
                }
                h1Var3 = (h1) objU7;
                zG5 = i0Var3.g(d0Var);
                objU8 = i0Var3.U();
                if (zG5 || objU8 == w0Var) {
                    objU8 = androidx.compose.runtime.t.p(Boolean.TRUE);
                    i0Var3.t0(objU8);
                }
                h1Var4 = (h1) objU8;
                androidx.compose.ui.unit.d dVar4 = (androidx.compose.ui.unit.d) i0Var3.k(z2Var);
                iS = dVar4.S(16.0f);
                fS = dVar4.S(5.0f);
                fS2 = dVar4.S(120.0f);
                Float fValueOf = Float.valueOf(fS);
                Float fValueOf2 = Float.valueOf(fS2);
                zG6 = i0Var3.g(d0Var) | i0Var3.d(fS2) | i0Var3.g(h1Var4) | i0Var3.d(fS) | i0Var3.g(h1Var3) | i0Var3.e(iS);
                objU9 = i0Var3.U();
                if (zG6 || objU9 == w0Var) {
                    objU9 = new SearchResultContentKt$rememberGuidedFilterScroll$1$1(d0Var, fS2, h1Var4, fS, h1Var3, iS, null);
                    i0Var3.t0(objU9);
                }
                androidx.compose.runtime.j.h(d0Var, fValueOf, fValueOf2, (Function2) objU9, i0Var3);
                if (((Boolean) h1Var3.getValue()).booleanValue()) {
                    f3 = 0.9f;
                } else {
                    f3 = 1.0f;
                }
                float f6 = f3;
                z6 = false;
                h0Var2 = h0Var;
                y2VarB = androidx.compose.animation.core.e.b(f6, androidx.compose.animation.core.c.i(200, 0, androidx.compose.animation.core.a0.f2462a, 2), "guided-sticky-scale", null, i0Var3, 3072, 20);
                zG7 = i0Var3.g(h1Var3) | i0Var3.g(h1Var4) | i0Var3.g(y2VarB);
                objU10 = i0Var3.U();
                if (zG7 || objU10 == w0Var) {
                    objU10 = new b(h1Var3, h1Var4, y2VarB);
                    i0Var3.t0(objU10);
                }
                b bVar = (b) objU10;
                if (z8 || z9) {
                    z6 = true;
                }
                if (z7 != 0 || !z6) {
                    if (z7 == 0 || z6) {
                        f4 = 52.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    if (h0Var2 != null && (kVar = h0Var2.f36726a.f70692e) != null && (jVar = kVar.f70685c) != null) {
                        f2 = jVar.f70682a;
                    }
                    return new w(d0Var, fVar2, dVar, z, z7, z8, z9, f2, f5, bVar, h1Var5);
                }
                f4 = 92.0f;
                f5 = f4;
                if (h0Var2 != null) {
                    f2 = jVar.f70682a;
                }
                return new w(d0Var, fVar2, dVar, z, z7, z8, z9, f2, f5, bVar, h1Var5);
            }
            z4 = zI;
            z5 = true;
            zD = z4 | z5 | i0Var3.d(fV1);
            objU2 = i0Var3.U();
            if (zD) {
                fVar2 = fVar;
                w0Var = w0Var2;
                i4 = Barcode.FORMAT_PDF417;
                SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1 searchHeaderScrollKt$rememberSearchHeaderScroll$1$2 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1(z, fVar2, d0Var, fV0, z7, dVar2, fV1, null);
                d0Var = d0Var;
                dVar2 = dVar2;
                i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$1$2);
                objU2 = searchHeaderScrollKt$rememberSearchHeaderScroll$1$2;
            } else {
                fVar2 = fVar;
                w0Var = w0Var2;
                i4 = Barcode.FORMAT_PDF417;
                SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1 searchHeaderScrollKt$rememberSearchHeaderScroll$1$3 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1(z, fVar2, d0Var, fV0, z7, dVar2, fV1, null);
                d0Var = d0Var;
                dVar2 = dVar2;
                i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$1$3);
                objU2 = searchHeaderScrollKt$rememberSearchHeaderScroll$1$3;
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) objU2, i0Var3);
            zG = i0Var3.g(fVar2);
            objU3 = i0Var3.U();
            if (zG) {
                objU3 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var3.t0(objU3);
            } else {
                objU3 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var3.t0(objU3);
            }
            h1Var = (h1) objU3;
            zG2 = i0Var3.g(fVar2);
            objU4 = i0Var3.U();
            if (zG2) {
                Boolean bool4 = (Boolean) ((w2) fVar2.b).getValue();
                bool4.getClass();
                objU4 = androidx.compose.runtime.t.p(bool4);
                i0Var3.t0(objU4);
            } else {
                Boolean bool5 = (Boolean) ((w2) fVar2.b).getValue();
                bool5.getClass();
                objU4 = androidx.compose.runtime.t.p(bool5);
                i0Var3.t0(objU4);
            }
            h1Var2 = (h1) objU4;
            Boolean bool6 = (Boolean) ((w2) fVar2.f37318a).getValue();
            bool6.getClass();
            Boolean bool7 = (Boolean) ((w2) fVar2.b).getValue();
            bool7.getClass();
            zI2 = i0Var3.i(fVar2) | i0Var3.g(h1Var2) | i0Var3.g(h1Var) | ((i3 <= i4 && i0Var3.g(dVar2)) || (i5 & 3072) == i4);
            objU5 = i0Var3.U();
            if (zI2) {
                f fVar4 = fVar2;
                SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1 searchHeaderScrollKt$rememberSearchHeaderScroll$2$2 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1(fVar4, dVar2, h1Var2, h1Var, null);
                fVar2 = fVar4;
                i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$2$2);
                objU5 = searchHeaderScrollKt$rememberSearchHeaderScroll$2$2;
            } else {
                f fVar5 = fVar2;
                SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1 searchHeaderScrollKt$rememberSearchHeaderScroll$2$3 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1(fVar5, dVar2, h1Var2, h1Var, null);
                fVar2 = fVar5;
                i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$2$3);
                objU5 = searchHeaderScrollKt$rememberSearchHeaderScroll$2$3;
            }
            androidx.compose.runtime.j.h(fVar2, bool6, bool7, (Function2) objU5, i0Var3);
            zG3 = i0Var3.g(b0Var);
            objU6 = i0Var3.U();
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (zG3) {
                objU6 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                i0Var3.t0(objU6);
            } else {
                objU6 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                i0Var3.t0(objU6);
            }
            h1 h1Var6 = (h1) objU6;
            zG4 = i0Var3.g(d0Var);
            objU7 = i0Var3.U();
            if (zG4) {
                objU7 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU7);
            } else {
                objU7 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU7);
            }
            h1Var3 = (h1) objU7;
            zG5 = i0Var3.g(d0Var);
            objU8 = i0Var3.U();
            if (zG5) {
                objU8 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var3.t0(objU8);
            } else {
                objU8 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var3.t0(objU8);
            }
            h1Var4 = (h1) objU8;
            androidx.compose.ui.unit.d dVar5 = (androidx.compose.ui.unit.d) i0Var3.k(z2Var);
            iS = dVar5.S(16.0f);
            fS = dVar5.S(5.0f);
            fS2 = dVar5.S(120.0f);
            Float fValueOf3 = Float.valueOf(fS);
            Float fValueOf4 = Float.valueOf(fS2);
            zG6 = i0Var3.g(d0Var) | i0Var3.d(fS2) | i0Var3.g(h1Var4) | i0Var3.d(fS) | i0Var3.g(h1Var3) | i0Var3.e(iS);
            objU9 = i0Var3.U();
            if (zG6) {
                objU9 = new SearchResultContentKt$rememberGuidedFilterScroll$1$1(d0Var, fS2, h1Var4, fS, h1Var3, iS, null);
                i0Var3.t0(objU9);
            } else {
                objU9 = new SearchResultContentKt$rememberGuidedFilterScroll$1$1(d0Var, fS2, h1Var4, fS, h1Var3, iS, null);
                i0Var3.t0(objU9);
            }
            androidx.compose.runtime.j.h(d0Var, fValueOf3, fValueOf4, (Function2) objU9, i0Var3);
            if (((Boolean) h1Var3.getValue()).booleanValue()) {
                f3 = 0.9f;
            } else {
                f3 = 1.0f;
            }
            float f7 = f3;
            z6 = false;
            h0Var2 = h0Var;
            y2VarB = androidx.compose.animation.core.e.b(f7, androidx.compose.animation.core.c.i(200, 0, androidx.compose.animation.core.a0.f2462a, 2), "guided-sticky-scale", null, i0Var3, 3072, 20);
            zG7 = i0Var3.g(h1Var3) | i0Var3.g(h1Var4) | i0Var3.g(y2VarB);
            objU10 = i0Var3.U();
            if (zG7) {
                objU10 = new b(h1Var3, h1Var4, y2VarB);
                i0Var3.t0(objU10);
            } else {
                objU10 = new b(h1Var3, h1Var4, y2VarB);
                i0Var3.t0(objU10);
            }
            b bVar2 = (b) objU10;
            if (z8) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (z7 != 0) {
                if (z7 == 0) {
                }
                f4 = 52.0f;
                f5 = f4;
            } else {
                if (z7 == 0) {
                }
                f4 = 52.0f;
                f5 = f4;
            }
            if (h0Var2 != null) {
                f2 = jVar.f70682a;
            }
            return new w(d0Var, fVar2, dVar, z, z7, z8, z9, f2, f5, bVar2, h1Var6);
        }
        h0Var = h0Var4;
        z2 = true;
        zH = i0Var3.h(z10) | zG8 | z2 | i0Var3.h(z11);
        objU = i0Var3.U();
        if (zH) {
            if (z7) {
                z3 = true;
            } else {
                z3 = true;
            }
            objU = new f(z3);
            i0Var3.t0(objU);
        } else {
            if (z7) {
                z3 = true;
            } else {
                z3 = true;
            }
            objU = new f(z3);
            i0Var3.t0(objU);
        }
        fVar = (f) objU;
        Object[] objArr3 = {fVar, d0Var, Float.valueOf(fV0), Float.valueOf(fV1)};
        zI = ((i6 <= 256 && i0Var3.h(z)) || (i5 & 384) == 256) | i0Var3.i(fVar) | i0Var3.g(d0Var) | i0Var3.d(fV0) | i0Var3.h(z7);
        i3 = (i5 & 7168) ^ 3072;
        if (i3 > 2048) {
            z4 = zI;
            if ((i5 & 3072) != 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z4 = zI;
            if ((i5 & 3072) != 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        zD = z4 | z5 | i0Var3.d(fV1);
        objU2 = i0Var3.U();
        if (zD) {
            fVar2 = fVar;
            w0Var = w0Var2;
            i4 = Barcode.FORMAT_PDF417;
            SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1 searchHeaderScrollKt$rememberSearchHeaderScroll$1$4 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1(z, fVar2, d0Var, fV0, z7, dVar2, fV1, null);
            d0Var = d0Var;
            dVar2 = dVar2;
            i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$1$4);
            objU2 = searchHeaderScrollKt$rememberSearchHeaderScroll$1$4;
        } else {
            fVar2 = fVar;
            w0Var = w0Var2;
            i4 = Barcode.FORMAT_PDF417;
            SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1 searchHeaderScrollKt$rememberSearchHeaderScroll$1$5 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$1$1(z, fVar2, d0Var, fV0, z7, dVar2, fV1, null);
            d0Var = d0Var;
            dVar2 = dVar2;
            i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$1$5);
            objU2 = searchHeaderScrollKt$rememberSearchHeaderScroll$1$5;
        }
        androidx.compose.runtime.j.j(objArr3, (Function2) objU2, i0Var3);
        zG = i0Var3.g(fVar2);
        objU3 = i0Var3.U();
        if (zG) {
            objU3 = androidx.compose.runtime.t.p(Boolean.TRUE);
            i0Var3.t0(objU3);
        } else {
            objU3 = androidx.compose.runtime.t.p(Boolean.TRUE);
            i0Var3.t0(objU3);
        }
        h1Var = (h1) objU3;
        zG2 = i0Var3.g(fVar2);
        objU4 = i0Var3.U();
        if (zG2) {
            Boolean bool8 = (Boolean) ((w2) fVar2.b).getValue();
            bool8.getClass();
            objU4 = androidx.compose.runtime.t.p(bool8);
            i0Var3.t0(objU4);
        } else {
            Boolean bool9 = (Boolean) ((w2) fVar2.b).getValue();
            bool9.getClass();
            objU4 = androidx.compose.runtime.t.p(bool9);
            i0Var3.t0(objU4);
        }
        h1Var2 = (h1) objU4;
        Boolean bool10 = (Boolean) ((w2) fVar2.f37318a).getValue();
        bool10.getClass();
        Boolean bool11 = (Boolean) ((w2) fVar2.b).getValue();
        bool11.getClass();
        zI2 = i0Var3.i(fVar2) | i0Var3.g(h1Var2) | i0Var3.g(h1Var) | ((i3 <= i4 && i0Var3.g(dVar2)) || (i5 & 3072) == i4);
        objU5 = i0Var3.U();
        if (zI2) {
            f fVar6 = fVar2;
            SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1 searchHeaderScrollKt$rememberSearchHeaderScroll$2$4 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1(fVar6, dVar2, h1Var2, h1Var, null);
            fVar2 = fVar6;
            i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$2$4);
            objU5 = searchHeaderScrollKt$rememberSearchHeaderScroll$2$4;
        } else {
            f fVar7 = fVar2;
            SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1 searchHeaderScrollKt$rememberSearchHeaderScroll$2$5 = new SearchHeaderScrollKt$rememberSearchHeaderScroll$2$1(fVar7, dVar2, h1Var2, h1Var, null);
            fVar2 = fVar7;
            i0Var3.t0(searchHeaderScrollKt$rememberSearchHeaderScroll$2$5);
            objU5 = searchHeaderScrollKt$rememberSearchHeaderScroll$2$5;
        }
        androidx.compose.runtime.j.h(fVar2, bool10, bool11, (Function2) objU5, i0Var3);
        zG3 = i0Var3.g(b0Var);
        objU6 = i0Var3.U();
        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (zG3) {
            objU6 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            i0Var3.t0(objU6);
        } else {
            objU6 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            i0Var3.t0(objU6);
        }
        h1 h1Var7 = (h1) objU6;
        zG4 = i0Var3.g(d0Var);
        objU7 = i0Var3.U();
        if (zG4) {
            objU7 = androidx.compose.runtime.t.p(Boolean.FALSE);
            i0Var3.t0(objU7);
        } else {
            objU7 = androidx.compose.runtime.t.p(Boolean.FALSE);
            i0Var3.t0(objU7);
        }
        h1Var3 = (h1) objU7;
        zG5 = i0Var3.g(d0Var);
        objU8 = i0Var3.U();
        if (zG5) {
            objU8 = androidx.compose.runtime.t.p(Boolean.TRUE);
            i0Var3.t0(objU8);
        } else {
            objU8 = androidx.compose.runtime.t.p(Boolean.TRUE);
            i0Var3.t0(objU8);
        }
        h1Var4 = (h1) objU8;
        androidx.compose.ui.unit.d dVar6 = (androidx.compose.ui.unit.d) i0Var3.k(z2Var);
        iS = dVar6.S(16.0f);
        fS = dVar6.S(5.0f);
        fS2 = dVar6.S(120.0f);
        Float fValueOf5 = Float.valueOf(fS);
        Float fValueOf6 = Float.valueOf(fS2);
        zG6 = i0Var3.g(d0Var) | i0Var3.d(fS2) | i0Var3.g(h1Var4) | i0Var3.d(fS) | i0Var3.g(h1Var3) | i0Var3.e(iS);
        objU9 = i0Var3.U();
        if (zG6) {
            objU9 = new SearchResultContentKt$rememberGuidedFilterScroll$1$1(d0Var, fS2, h1Var4, fS, h1Var3, iS, null);
            i0Var3.t0(objU9);
        } else {
            objU9 = new SearchResultContentKt$rememberGuidedFilterScroll$1$1(d0Var, fS2, h1Var4, fS, h1Var3, iS, null);
            i0Var3.t0(objU9);
        }
        androidx.compose.runtime.j.h(d0Var, fValueOf5, fValueOf6, (Function2) objU9, i0Var3);
        if (((Boolean) h1Var3.getValue()).booleanValue()) {
            f3 = 0.9f;
        } else {
            f3 = 1.0f;
        }
        float f8 = f3;
        z6 = false;
        h0Var2 = h0Var;
        y2VarB = androidx.compose.animation.core.e.b(f8, androidx.compose.animation.core.c.i(200, 0, androidx.compose.animation.core.a0.f2462a, 2), "guided-sticky-scale", null, i0Var3, 3072, 20);
        zG7 = i0Var3.g(h1Var3) | i0Var3.g(h1Var4) | i0Var3.g(y2VarB);
        objU10 = i0Var3.U();
        if (zG7) {
            objU10 = new b(h1Var3, h1Var4, y2VarB);
            i0Var3.t0(objU10);
        } else {
            objU10 = new b(h1Var3, h1Var4, y2VarB);
            i0Var3.t0(objU10);
        }
        b bVar3 = (b) objU10;
        if (z8) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (z7 != 0) {
            if (z7 == 0) {
            }
            f4 = 52.0f;
            f5 = f4;
        } else {
            if (z7 == 0) {
            }
            f4 = 52.0f;
            f5 = f4;
        }
        if (h0Var2 != null) {
            f2 = jVar.f70682a;
        }
        return new w(d0Var, fVar2, dVar, z, z7, z8, z9, f2, f5, bVar3, h1Var7);
    }
}
