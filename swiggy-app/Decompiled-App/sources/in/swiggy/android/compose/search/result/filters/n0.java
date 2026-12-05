package in.swiggy.android.compose.search.result.filters;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.b3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final h0 h0Var, final Function1 function1, final Function1 function2, final Function1 function3, final Function0 function0, final a aVar, final androidx.camera.core.imagecapture.k kVar, final Map map, final c cVar, boolean z, Pair pair, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        a aVar2;
        final boolean z2;
        final Pair pair2;
        final androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var;
        y2 y2VarCollectAsStateWithLifecycle;
        int i8;
        int i9;
        h0Var.getClass();
        in.swiggy.android.widget.discovery.facets.compose.kit.l lVar = h0Var.f36726a;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function0.getClass();
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1222175288);
        if ((i2 & 6) == 0) {
            i5 = (i0Var2.i(h0Var) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var2.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var2.i(function3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= i0Var2.i(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= (262144 & i2) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i5 |= i0Var2.i(kVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= i0Var2.i(map) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= i0Var2.i(cVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= i0Var2.h(false) ? 536870912 : 268435456;
        }
        int i10 = i4 & 1024;
        if (i10 != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (i0Var2.h(z) ? 4 : 2);
        } else {
            i6 = i3;
        }
        int i11 = i4 & Barcode.FORMAT_PDF417;
        if (i11 != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= i0Var2.g(pair) ? 32 : 16;
        }
        int i12 = i6;
        int i13 = i4 & 4096;
        if (i13 != 0) {
            i7 = i12 | 384;
        } else {
            int i14 = i12;
            if ((i3 & 384) == 0) {
                i14 |= i0Var2.g(qVar) ? 256 : 128;
            }
            i7 = i14;
        }
        if (i0Var2.Z(i5 & 1, ((i5 & 306783379) == 306783378 && (i7 & 147) == 146) ? false : true)) {
            boolean z3 = i10 != 0 ? true : z;
            Pair pair3 = i11 != 0 ? null : pair;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVar3 = i13 != 0 ? nVar : qVar;
            final h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var2);
            Object objW = androidx.compose.runtime.t.w(function2, i0Var2);
            final h1 h1VarW2 = androidx.compose.runtime.t.w(function0, i0Var2);
            kotlinx.coroutines.flow.e0 e0Var = cVar != null ? cVar.r : null;
            if (e0Var == null) {
                i0Var2.j0(-1385228836);
                i0Var2.s(false);
                i8 = 0;
                y2VarCollectAsStateWithLifecycle = null;
            } else {
                i0Var2.j0(-1984347451);
                y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                i8 = 0;
                i0Var2.s(false);
            }
            d dVar = y2VarCollectAsStateWithLifecycle != null ? (d) y2VarCollectAsStateWithLifecycle.getValue() : null;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, i8);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar3);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            androidx.compose.ui.q qVar4 = qVar3;
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.widget.discovery.facets.compose.kit.k kVar2 = lVar.f70692e;
            if (kVar2 == null || !kVar2.b.isEmpty()) {
                kVar2 = null;
            }
            if (kVar2 == null) {
                i0Var2.j0(-978490502);
            } else {
                i0Var2.j0(-978490501);
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                Float f2 = kVar2.f70689g;
                float fFloatValue = f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                in.swiggy.android.widget.discovery.facets.compose.kit.j jVar = kVar2.f70685c;
                n1.a(i0Var2, n2.g(qVarE, fFloatValue + jVar.f70682a + jVar.f70683c));
            }
            i0Var2.s(false);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "facets_bar");
            String str = h0Var.f36732h;
            boolean zG = i0Var2.g(h1VarW2) | i0Var2.i(h0Var) | i0Var2.g(h1VarW);
            Object objU = i0Var2.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = new androidx.compose.foundation.j(26, h1VarW2, h0Var, h1VarW);
                i0Var2.t0(objU);
            }
            Function2 function5 = (Function2) objU;
            boolean zG2 = i0Var2.g(h1VarW2) | i0Var2.g(h1VarW);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == obj) {
                objU2 = new androidx.compose.foundation.contextmenu.i(14, h1VarW2, h1VarW);
                i0Var2.t0(objU2);
            }
            kotlin.jvm.functions.c cVar2 = (kotlin.jvm.functions.c) objU2;
            boolean z4 = (i5 & 7168) == 2048;
            Object objU3 = i0Var2.U();
            if (z4 || objU3 == obj) {
                objU3 = new b3(2, function3);
                i0Var2.t0(objU3);
            }
            Function2 function6 = (Function2) objU3;
            boolean zG3 = i0Var2.g(h1VarW2) | i0Var2.g(objW);
            Object objU4 = i0Var2.U();
            if (zG3 || objU4 == obj) {
                i9 = 0;
                objU4 = new j0(i9, h1VarW2, objW);
                i0Var2.t0(objU4);
            } else {
                i9 = 0;
            }
            boolean z5 = i9;
            int i15 = i5;
            final d dVar2 = dVar;
            kotlin.jvm.functions.f fVar = new kotlin.jvm.functions.f() { // from class: in.swiggy.android.compose.search.result.filters.k0
                /* JADX WARN: Code duplicated, block: B:115:0x02f4  */
                @Override // kotlin.jvm.functions.f
                public final Object z(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                    int i16;
                    c cVar3;
                    d dVar3;
                    in.swiggy.android.widget.discovery.facets.compose.kit.j jVar2;
                    in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                    androidx.compose.ui.q qVar5 = (androidx.compose.ui.q) obj3;
                    androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) obj4;
                    Function2 function7 = (Function2) obj5;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    bVar.getClass();
                    qVar5.getClass();
                    d0Var.getClass();
                    function7.getClass();
                    if ((iIntValue & 6) == 0) {
                        i16 = (((androidx.compose.runtime.i0) mVar2).g(bVar) ? 4 : 2) | iIntValue;
                    } else {
                        i16 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i16 |= ((androidx.compose.runtime.i0) mVar2).g(qVar5) ? 32 : 16;
                    }
                    if ((iIntValue & 384) == 0) {
                        i16 |= ((androidx.compose.runtime.i0) mVar2).g(d0Var) ? 256 : 128;
                    }
                    if ((iIntValue & 3072) == 0) {
                        i16 |= ((androidx.compose.runtime.i0) mVar2).i(function7) ? Barcode.FORMAT_PDF417 : 1024;
                    }
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var3.Z(i16 & 1, (i16 & 9363) != 9362)) {
                        String str2 = bVar.f70641a;
                        u uVar = (u) map.get(str2);
                        Function0 function8 = function0;
                        a aVar3 = aVar;
                        h0 h0Var2 = h0Var;
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (uVar != null) {
                            i0Var3.j0(-1106594462);
                            h1 h1Var = h1VarW2;
                            boolean zG4 = i0Var3.g(h1Var);
                            h1 h1Var2 = h1VarW;
                            int i17 = i16 & 14;
                            boolean zG5 = zG4 | i0Var3.g(h1Var2) | (i17 == 4);
                            Object objU5 = i0Var3.U();
                            if (zG5 || objU5 == w0Var) {
                                objU5 = new androidx.compose.foundation.j(27, h1Var, h1Var2, bVar);
                                i0Var3.t0(objU5);
                            }
                            Function2 function9 = (Function2) objU5;
                            int i18 = i16;
                            n nVar2 = aVar3.b;
                            boolean zE = Intrinsics.e(h0Var2.f36733i, str2);
                            boolean zI = i0Var3.i(uVar) | i0Var3.g(h1Var);
                            Object objU6 = i0Var3.U();
                            if (zI || objU6 == w0Var) {
                                objU6 = new in.swiggy.android.commonapp.search.compose.result.r(17, uVar, h1Var);
                                i0Var3.t0(objU6);
                            }
                            Function0 function10 = (Function0) objU6;
                            boolean zG6 = i0Var3.g(h1Var) | i0Var3.i(uVar) | i0Var3.g(h1Var2) | (i17 == 4);
                            Object objU7 = i0Var3.U();
                            if (zG6 || objU7 == w0Var) {
                                objU7 = new x(h1Var, uVar, h1Var2, bVar);
                                i0Var3.t0(objU7);
                            }
                            z.b(uVar, function8, function9, nVar2, zE, function10, (Function1) objU7, qVar5, i0Var3, 4096 | ((i18 << 18) & 29360128));
                            i0Var3.s(false);
                        } else {
                            int i19 = i16;
                            if (bVar.f70649j != DiscoveryFacetChipType.More) {
                                i0Var3.j0(-451252967);
                                function7.invoke(i0Var3, Integer.valueOf((i19 >> 9) & 14));
                                i0Var3.s(false);
                            } else {
                                androidx.camera.core.imagecapture.k kVar3 = kVar;
                                if (!Intrinsics.e(kVar3 != null ? "more_filter" : null, str2) || (cVar3 = cVar) == null || (dVar3 = dVar2) == null) {
                                    i0Var3.j0(-451252967);
                                    function7.invoke(i0Var3, Integer.valueOf((i19 >> 9) & 14));
                                    i0Var3.s(false);
                                } else {
                                    i0Var3.j0(-1105263663);
                                    String str3 = (String) kVar3.f1365c;
                                    String str4 = dVar3.b;
                                    boolean z6 = dVar3.f36695a;
                                    boolean zI2 = i0Var3.i(cVar3);
                                    Object objU8 = i0Var3.U();
                                    if (zI2 || objU8 == w0Var) {
                                        objU8 = new SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$4$1(1, cVar3, c.class, "onTextChanged", "onTextChanged(Ljava/lang/String;)V", 0);
                                        i0Var3.t0(objU8);
                                    }
                                    kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU8;
                                    boolean zI3 = i0Var3.i(cVar3);
                                    Object objU9 = i0Var3.U();
                                    if (zI3 || objU9 == w0Var) {
                                        objU9 = new SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$5$1(0, cVar3, c.class, "onExpand", "onExpand()V", 0);
                                        i0Var3.t0(objU9);
                                    }
                                    kotlin.reflect.f fVar3 = (kotlin.reflect.f) objU9;
                                    boolean zI4 = i0Var3.i(cVar3);
                                    Object objU10 = i0Var3.U();
                                    if (zI4 || objU10 == w0Var) {
                                        objU10 = new SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$6$1(0, cVar3, c.class, "onExpanded", "onExpanded()V", 0);
                                        i0Var3.t0(objU10);
                                    }
                                    kotlin.reflect.f fVar4 = (kotlin.reflect.f) objU10;
                                    boolean zI5 = i0Var3.i(cVar3);
                                    Object objU11 = i0Var3.U();
                                    if (zI5 || objU11 == w0Var) {
                                        objU11 = new SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$7$1(0, cVar3, c.class, "onCollapse", "onCollapse()V", 0);
                                        i0Var3.t0(objU11);
                                    }
                                    kotlin.reflect.f fVar5 = (kotlin.reflect.f) objU11;
                                    boolean zI6 = i0Var3.i(cVar3);
                                    Object objU12 = i0Var3.U();
                                    if (zI6 || objU12 == w0Var) {
                                        objU12 = new SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$8$1(0, cVar3, c.class, "reset", "reset()V", 0);
                                        i0Var3.t0(objU12);
                                    }
                                    kotlin.reflect.f fVar6 = (kotlin.reflect.f) objU12;
                                    boolean zI7 = i0Var3.i(cVar3);
                                    Object objU13 = i0Var3.U();
                                    if (zI7 || objU13 == w0Var) {
                                        objU13 = new SearchResultFiltersUiKt$SearchResultFiltersUi$1$7$9$1(0, cVar3, c.class, "onConvertedToInline", "onConvertedToInline()V", 0);
                                        i0Var3.t0(objU13);
                                    }
                                    kotlin.reflect.f fVar7 = (kotlin.reflect.f) objU13;
                                    b bVar2 = dVar3.f36699f;
                                    coil3.compose.o oVar = aVar3.f36664e;
                                    boolean z7 = bVar.f70651l;
                                    if (!z7) {
                                        oVar = null;
                                    }
                                    androidx.compose.ui.graphics.a0 a0Var = aVar3.f36665f;
                                    if (!z7) {
                                        a0Var = null;
                                    }
                                    in.swiggy.android.widget.discovery.facets.compose.kit.k kVar4 = h0Var2.f36726a.f70692e;
                                    float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    float f4 = (kVar4 == null || kVar4.f70685c == null) ? 0.0f : 16.0f;
                                    if (kVar4 != null && (jVar2 = kVar4.f70685c) != null) {
                                        f3 = jVar2.b;
                                    }
                                    m.a(bVar, str3, str4, z6, (Function1) fVar2, (Function0) fVar3, (Function0) fVar4, (Function0) fVar5, (Function0) fVar6, (Function0) fVar7, function8, d0Var, f4, f3, qVar5, bVar2, oVar, a0Var, i0Var3, i19 & 14, ((i19 >> 3) & 112) | ((i19 << 9) & 57344) | 2097152);
                                    i0Var3.s(false);
                                }
                            }
                        }
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            };
            aVar2 = aVar;
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(2100086665, fVar, i0Var2);
            int i16 = i15 >> 9;
            in.swiggy.android.widget.discovery.facets.compose.q.e(lVar, function5, cVar2, function6, qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, (Function2) objU4, fVarD, true, str, function0, null, pair3, i0Var2, (3670016 & i16) | 905969664, (i16 & 112) | ((i7 << 6) & 7168), 4128);
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            if (!z3 || cVar == null || dVar2 == null || !(dVar2.f36697d || dVar2.f36698e)) {
                i0Var3.j0(-980710256);
            } else {
                i0Var3.j0(-973392582);
                List list = dVar2.f36696c;
                boolean z6 = dVar2.f36698e;
                coil3.compose.o oVar = aVar2.f36661a;
                boolean zI = i0Var3.i(cVar);
                Object objU5 = i0Var3.U();
                if (zI || objU5 == obj) {
                    Object searchResultFiltersUiKt$SearchResultFiltersUi$1$8$1 = new SearchResultFiltersUiKt$SearchResultFiltersUi$1$8$1(1, cVar, c.class, "onSuggestionSelected", "onSuggestionSelected(Lin/swiggy/android/compose/search/result/filters/SearchFilterSuggestion;)V", 0);
                    i0Var3.t0(searchResultFiltersUiKt$SearchResultFiltersUi$1$8$1);
                    objU5 = searchResultFiltersUiKt$SearchResultFiltersUi$1$8$1;
                }
                z.a(list, z6, false, oVar, (Function1) ((kotlin.reflect.f) objU5), function0, null, i0Var3, ((i15 >> 21) & 896) | 4096 | (458752 & (i15 << 3)));
            }
            i0Var3.s(z5);
            i0Var3.s(true);
            pair2 = pair3;
            z2 = z3;
            qVar2 = qVar4;
            i0Var = i0Var3;
        } else {
            aVar2 = aVar;
            i0Var2.c0();
            z2 = z;
            pair2 = pair;
            qVar2 = qVar;
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final a aVar3 = aVar2;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.search.result.filters.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    n0.a(h0Var, function1, function2, function3, function0, aVar3, kVar, map, cVar, z2, pair2, qVar2, (androidx.compose.runtime.m) obj2, iT, iT2, i4);
                    return Unit.f87273a;
                }
            };
        }
    }
}
