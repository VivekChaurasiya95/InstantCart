package com.swiggy.android.dw.renderer.compose.view;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.p0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.e4;
import com.swiggy.android.dw.schema.properties.f4;
import com.swiggy.android.dw.schema.properties.g4;
import com.swiggy.android.dw.schema.properties.h4;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.l1;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.o1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f25616a = new z2(new com.swiggy.android.dw.renderer.compose.n(6));
    public static final z2 b = new z2(new com.swiggy.android.dw.renderer.compose.n(7));

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final com.swiggy.android.dw.renderer.compose.h hVar, final androidx.compose.ui.q qVar, final e0 e0Var, final com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.runtime.m mVar, final int i2) {
        e0 e0Var2;
        i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        String str;
        h1 h1Var;
        boolean z;
        Context context;
        h1 h1Var2;
        h1 h1Var3;
        h1 h1Var4;
        e0 e0Var3;
        h1 h1Var5;
        h1 h1Var6;
        List list;
        i0 i0Var2;
        h1 h1Var7;
        g1 g1Var;
        g1 g1Var2;
        h1 h1Var8;
        i0 i0Var3;
        int i3;
        androidx.compose.ui.layout.n nVar;
        ArrayList arrayList;
        List list2;
        HashMap map;
        Collection collectionValues;
        boolean z2;
        float fFloatValue;
        i0 i0Var4;
        i0 i0Var5;
        hVar.getClass();
        qVar.getClass();
        e0Var.getClass();
        i0 i0Var6 = (i0) mVar;
        i0Var6.l0(1414654011);
        int i4 = 2;
        int i5 = i2 | (i0Var6.i(hVar) ? 4 : 2) | (i0Var6.g(qVar) ? 32 : 16) | (i0Var6.i(e0Var) ? 256 : 128) | (i0Var6.i(wVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var6.Z(i5 & 1, (i5 & 1171) != 1170)) {
            k1 k1Var = e0Var.f26015c;
            a4 a4Var = e0Var.f26022j;
            if (k1Var.f26057h) {
                Context context2 = (Context) i0Var6.k(AndroidCompositionLocals_androidKt.b);
                boolean zBooleanValue = ((Boolean) i0Var6.k(f25616a)).booleanValue();
                c cVar = (c) i0Var6.k(b);
                Object objU = i0Var6.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.j.p(0);
                    i0Var6.t0(objU);
                }
                g1 g1Var3 = (g1) objU;
                Object objU2 = i0Var6.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.j.p(0);
                    i0Var6.t0(objU2);
                }
                g1 g1Var4 = (g1) objU2;
                int i6 = i5 & 14;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, e0Var, i0Var6, i5 & 8190);
                Object objU3 = i0Var6.U();
                if (objU3 == w0Var) {
                    objU3 = new p0(i4, g1Var3, g1Var4);
                    i0Var6.t0(objU3);
                }
                androidx.compose.ui.q qVarB2 = j1.b(qVarB, (Function1) objU3);
                Object objU4 = i0Var6.U();
                if (objU4 == w0Var) {
                    objU4 = androidx.compose.runtime.t.p(null);
                    i0Var6.t0(objU4);
                }
                h1 h1Var9 = (h1) objU4;
                Object objU5 = i0Var6.U();
                if (objU5 == w0Var) {
                    objU5 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var6.t0(objU5);
                }
                h1 h1Var10 = (h1) objU5;
                Object objU6 = i0Var6.U();
                if (objU6 == w0Var) {
                    objU6 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var6.t0(objU6);
                }
                h1 h1Var11 = (h1) objU6;
                Object objU7 = i0Var6.U();
                if (objU7 == w0Var) {
                    objU7 = androidx.compose.runtime.t.p(Boolean.TRUE);
                    i0Var6.t0(objU7);
                }
                h1 h1Var12 = (h1) objU7;
                Object objU8 = i0Var6.U();
                if (objU8 == w0Var) {
                    objU8 = androidx.compose.runtime.t.p(kotlin.collections.p0.c());
                    i0Var6.t0(objU8);
                }
                h1 h1Var13 = (h1) objU8;
                Object objU9 = i0Var6.U();
                if (objU9 == w0Var) {
                    objU9 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var6.t0(objU9);
                }
                h1 h1Var14 = (h1) objU9;
                String str2 = e0Var.f26016d;
                boolean zI = i0Var6.i(e0Var) | i0Var6.i(cVar) | i0Var6.i(context2);
                Object objU10 = i0Var6.U();
                if (zI || objU10 == w0Var) {
                    str = str2;
                    h1Var = h1Var9;
                    z = false;
                    objU10 = new LottieView_androidKt$LottieView$3$1(e0Var, cVar, context2, h1Var10, h1Var11, h1Var12, h1Var, h1Var13, h1Var14, null);
                    context = context2;
                    h1Var2 = h1Var10;
                    h1Var3 = h1Var12;
                    h1Var4 = h1Var14;
                    e0Var3 = e0Var;
                    h1Var5 = h1Var13;
                    h1Var6 = h1Var11;
                    i0Var6.t0(objU10);
                } else {
                    h1Var3 = h1Var12;
                    h1Var = h1Var9;
                    h1Var4 = h1Var14;
                    e0Var3 = e0Var;
                    h1Var6 = h1Var11;
                    h1Var2 = h1Var10;
                    h1Var5 = h1Var13;
                    z = false;
                    str = str2;
                    context = context2;
                }
                androidx.compose.runtime.j.g(i0Var6, str, (Function2) objU10);
                List list3 = a4Var != 0 ? a4Var.b : null;
                if (list3 == null) {
                    i0Var6.j0(1740753818);
                    i0Var6.s(z);
                    i0Var2 = i0Var6;
                    list = null;
                } else {
                    i0Var6.j0(1740753819);
                    List<l1> list4 = list3;
                    ArrayList arrayList2 = new ArrayList(b0.q(list4, 10));
                    for (l1 l1Var : list4) {
                        i0 i0Var7 = i0Var6;
                        ArrayList arrayList3 = arrayList2;
                        arrayList3.add(new Pair(l1Var.b, hVar.b(l1Var.f26213c, ((s2) g1Var4).i(), ((s2) g1Var3).i(), i0Var7, (i5 << 9) & 7168)));
                        arrayList2 = arrayList3;
                        i0Var6 = i0Var7;
                    }
                    i0 i0Var8 = i0Var6;
                    i0Var8.s(z);
                    i0Var2 = i0Var8;
                    list = arrayList2;
                }
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                List list5 = list;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) h1Var.getValue();
                boolean zI2 = i0Var2.i(e0Var3) | i0Var2.i(list5);
                Object objU11 = i0Var2.U();
                if (zI2 || objU11 == w0Var) {
                    h1Var7 = h1Var5;
                    i0 i0Var9 = i0Var2;
                    e0 e0Var4 = e0Var3;
                    h1 h1Var15 = h1Var;
                    g1Var = g1Var4;
                    g1Var2 = g1Var3;
                    Object lottieView_androidKt$LottieView$4$1 = new LottieView_androidKt$LottieView$4$1(e0Var4, list5, h1Var15, h1Var4, g1Var, g1Var2, h1Var7, h1Var6, null);
                    e0Var2 = e0Var4;
                    h1Var8 = h1Var15;
                    i0Var9.t0(lottieView_androidKt$LottieView$4$1);
                    objU11 = lottieView_androidKt$LottieView$4$1;
                    i0Var3 = i0Var9;
                } else {
                    i0Var3 = i0Var2;
                    h1Var7 = h1Var5;
                    g1Var = g1Var4;
                    e0Var2 = e0Var3;
                    h1Var8 = h1Var;
                    g1Var2 = g1Var3;
                }
                androidx.compose.runtime.j.i(jVar, list5, (Function2) objU11, i0Var3);
                i4 i4Var = e0Var2.f26019g;
                if (Intrinsics.e(i4Var, g4.INSTANCE)) {
                    i3 = 1;
                } else {
                    i3 = Integer.MAX_VALUE;
                    if (!Intrinsics.e(i4Var, f4.INSTANCE)) {
                        if (i4Var instanceof e4) {
                            i3 = ((e4) i4Var).b;
                        } else if (!Intrinsics.e(i4Var, h4.INSTANCE)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                    }
                }
                boolean zE = Intrinsics.e(i4Var, h4.INSTANCE);
                int i7 = e0Var2.f26017e;
                m2.Companion.getClass();
                androidx.compose.ui.layout.n nVar2 = i7 == 1 ? androidx.compose.ui.layout.o.f7684g : i7 == 2 ? androidx.compose.ui.layout.o.b : androidx.compose.ui.layout.o.f7679a;
                Map map2 = (Map) h1Var7.getValue();
                map2.getClass();
                Object obj = a4Var != 0 ? a4Var.f26131a : null;
                boolean zG = i0Var3.g(obj);
                Object objU12 = i0Var3.U();
                if (zG || objU12 == w0Var) {
                    if (obj != null) {
                        List<o1> list6 = (Iterable) obj;
                        int iA = o0.a(b0.q(list6, 10));
                        if (iA < 16) {
                            iA = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                        for (o1 o1Var : list6) {
                            linkedHashMap.put(o1Var.b, o1Var.f26233c);
                            nVar2 = nVar2;
                        }
                        nVar = nVar2;
                        objU12 = linkedHashMap;
                    } else {
                        nVar = nVar2;
                        objU12 = kotlin.collections.p0.c();
                    }
                    i0Var3.t0(objU12);
                } else {
                    nVar = nVar2;
                }
                Map map3 = (Map) objU12;
                String str3 = com.airbnb.lottie.b0.M;
                String[] strArr = {"**"};
                boolean zI3 = i0Var3.i(map3);
                int i8 = i3;
                Object objU13 = i0Var3.U();
                if (zI3 || objU13 == w0Var) {
                    objU13 = new com.swiggy.android.dw.renderer.compose.view.lottie.d(map3, 0);
                    i0Var3.t0(objU13);
                }
                com.airbnb.lottie.compose.u uVarE = com.airbnb.lottie.compose.b.e(str3, strArr, (Function1) objU13, i0Var3);
                boolean zG2 = i0Var3.g(obj);
                Object objU14 = i0Var3.U();
                Object obj2 = objU14;
                if (zG2 || objU14 == w0Var) {
                    if (a4Var == 0 || (list2 = a4Var.f26131a) == null) {
                        arrayList = EmptyList.f87280a;
                    } else {
                        arrayList = new ArrayList(b0.q(list2, 10));
                        for (Iterator it = r2.iterator(); it.hasNext(); it = it) {
                            o1 o1Var2 = (o1) it.next();
                            arrayList.add(new com.airbnb.lottie.compose.u(com.airbnb.lottie.b0.M, new com.airbnb.lottie.model.e(o1Var2.b), o1Var2.f26233c));
                        }
                    }
                    i0Var3.t0(arrayList);
                    obj2 = arrayList;
                }
                List list7 = (List) obj2;
                boolean zG3 = i0Var3.g(map2);
                Object objU15 = i0Var3.U();
                Object obj3 = objU15;
                if (zG3 || objU15 == w0Var) {
                    ArrayList arrayList4 = new ArrayList(map2.size());
                    for (Iterator it2 = map2.entrySet().iterator(); it2.hasNext(); it2 = it2) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        arrayList4.add(new com.airbnb.lottie.compose.u(com.airbnb.lottie.b0.L, new com.airbnb.lottie.model.e((String) entry.getKey()), (Bitmap) entry.getValue()));
                    }
                    i0Var3.t0(arrayList4);
                    obj3 = arrayList4;
                }
                com.airbnb.lottie.animation.content.c cVar2 = new com.airbnb.lottie.animation.content.c(3);
                ArrayList arrayList5 = cVar2.b;
                cVar2.b(uVarE);
                cVar2.d(list7.toArray(new com.airbnb.lottie.compose.u[0]));
                cVar2.d(((List) obj3).toArray(new com.airbnb.lottie.compose.u[0]));
                com.airbnb.lottie.compose.t tVarC = com.airbnb.lottie.compose.b.c((com.airbnb.lottie.compose.u[]) arrayList5.toArray(new com.airbnb.lottie.compose.u[arrayList5.size()]), i0Var3);
                boolean zG4 = i0Var3.g((com.airbnb.lottie.j) h1Var8.getValue()) | i0Var3.g(context);
                Object objU16 = i0Var3.U();
                if (zG4 || objU16 == w0Var) {
                    in.swiggy.android.dls.utils.a aVar = new in.swiggy.android.dls.utils.a(context);
                    com.airbnb.lottie.j jVar2 = (com.airbnb.lottie.j) h1Var8.getValue();
                    if (jVar2 == null || (map = jVar2.f14294f) == null || (collectionValues = map.values()) == null) {
                        objU16 = kotlin.collections.p0.c();
                    } else {
                        Collection collection = collectionValues;
                        int iA2 = o0.a(b0.q(collection, 10));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
                        Iterator it3 = collection.iterator();
                        while (it3.hasNext()) {
                            String str4 = ((com.airbnb.lottie.model.c) it3.next()).f14344a;
                            linkedHashMap2.put(str4, aVar.a(str4));
                        }
                        objU16 = linkedHashMap2;
                    }
                    i0Var3.t0(objU16);
                }
                Map map4 = (Map) objU16;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarB2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                if (((Boolean) h1Var2.getValue()).booleanValue()) {
                    i0Var3.j0(889958192);
                    in.swiggy.android.nux.loginlimit.h.c(hVar, e0Var2.f26021i, nVar, ((s2) g1Var).i(), ((s2) g1Var2).i(), i0Var3, i6);
                    i0Var3.s(false);
                    i0Var5 = i0Var3;
                } else {
                    g1 g1Var5 = g1Var2;
                    if (((com.airbnb.lottie.j) h1Var8.getValue()) != null) {
                        i0Var3.j0(890386612);
                        if (zBooleanValue) {
                            i0Var3.j0(890429485);
                            i0 i0Var10 = i0Var3;
                            i0 i0Var11 = i0Var10;
                            fFloatValue = ((Number) com.airbnb.lottie.compose.b.a((com.airbnb.lottie.j) h1Var8.getValue(), ((Boolean) h1Var6.getValue()).booleanValue(), false, zE, null, e0Var2.f26020h, i8, i0Var10, 916).getValue()).floatValue();
                            z2 = false;
                            i0Var11.s(false);
                            i0Var4 = i0Var11;
                        } else {
                            i0 i0Var12 = i0Var3;
                            z2 = false;
                            i0Var12.j0(890836515);
                            i0Var12.s(false);
                            fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i0Var4 = i0Var12;
                        }
                        com.airbnb.lottie.j jVar3 = (com.airbnb.lottie.j) h1Var8.getValue();
                        boolean zD = i0Var4.d(fFloatValue);
                        Object objU17 = i0Var4.U();
                        if (zD || objU17 == w0Var) {
                            objU17 = new h(fFloatValue);
                            i0Var4.t0(objU17);
                        }
                        i0 i0Var13 = i0Var4;
                        com.airbnb.lottie.compose.c.c(jVar3, (Function0) objU17, null, false, false, false, false, null, false, tVarC, null, nVar, false, false, map4, null, false, i0Var13, 1073741824, 0, 112124);
                        i0 i0Var14 = i0Var13;
                        i0Var14.s(false);
                        e0Var2 = e0Var;
                        i0Var5 = i0Var14;
                    } else {
                        androidx.compose.ui.layout.n nVar3 = nVar;
                        if (((Boolean) h1Var3.getValue()).booleanValue()) {
                            i0Var3.j0(891218156);
                            e0Var2 = e0Var;
                            com.swiggy.android.dw.renderer.compose.view.lottie.c.a(hVar, e0Var2.f26018f, nVar3, ((s2) g1Var).i(), ((s2) g1Var5).i(), i0Var3, i6);
                        } else {
                            e0Var2 = e0Var;
                            i0Var3.j0(883186893);
                        }
                        i0Var3.s(false);
                        i0Var5 = i0Var3;
                    }
                }
                i0Var5.s(true);
                i0Var = i0Var5;
            } else {
                y1VarW = i0Var6.w();
                if (y1VarW == null) {
                    return;
                }
                final int i9 = 0;
                function2 = new Function2(hVar, qVar, e0Var, wVar, i2, i9) { // from class: com.swiggy.android.dw.renderer.compose.view.g

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f25611a;
                    public final /* synthetic */ com.swiggy.android.dw.renderer.compose.h b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.q f25612c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ e0 f25613d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ com.swiggy.android.dw.schema.model.v2.w f25614e;

                    {
                        this.f25611a = i9;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        switch (this.f25611a) {
                            case 0:
                                ((Integer) obj5).getClass();
                                int iT = androidx.compose.runtime.j.t(1);
                                i.a(this.b, this.f25612c, this.f25613d, this.f25614e, (androidx.compose.runtime.m) obj4, iT);
                                break;
                            default:
                                ((Integer) obj5).getClass();
                                int iT2 = androidx.compose.runtime.j.t(1);
                                i.a(this.b, this.f25612c, this.f25613d, this.f25614e, (androidx.compose.runtime.m) obj4, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        e0Var2 = e0Var;
        i0 i0Var15 = i0Var6;
        i0Var15.c0();
        i0Var = i0Var15;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i10 = 1;
            final e0 e0Var5 = e0Var2;
            function2 = new Function2(hVar, qVar, e0Var5, wVar, i2, i10) { // from class: com.swiggy.android.dw.renderer.compose.view.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f25611a;
                public final /* synthetic */ com.swiggy.android.dw.renderer.compose.h b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f25612c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ e0 f25613d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ com.swiggy.android.dw.schema.model.v2.w f25614e;

                {
                    this.f25611a = i10;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    switch (this.f25611a) {
                        case 0:
                            ((Integer) obj5).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            i.a(this.b, this.f25612c, this.f25613d, this.f25614e, (androidx.compose.runtime.m) obj4, iT);
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            i.a(this.b, this.f25612c, this.f25613d, this.f25614e, (androidx.compose.runtime.m) obj4, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
