package in.swiggy.android.widget.lottie.compose;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.compose.s;
import com.airbnb.lottie.compose.u;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.d0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.dish.compose.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    public static final void a(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        str.getClass();
        str2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-351830606);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str2) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            z2.a(n2.f3607c, null, false, androidx.compose.runtime.internal.g.d(558424968, new in.swiggy.android.accounts.components.ui.screen.i(10, (Context) i0Var.k(AndroidCompositionLocals_androidKt.b), str, str2), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q(i2, 1, str, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:283:0x0602  */
    public static final void b(String str, String str2, String str3, int i2, boolean z, String str4, y yVar, androidx.compose.ui.q qVar, boolean z2, String str5, Float f2, Map map, Map map2, Float f3, BusinessLine businessLine, androidx.compose.runtime.m mVar, int i3) {
        String str6;
        int i4;
        boolean z3;
        i0 i0Var;
        e eVar;
        y1 y1Var;
        com.airbnb.lottie.compose.l lVar;
        com.airbnb.lottie.compose.f fVar;
        MapBuilder mapBuilderB;
        int i5;
        HashMap map3;
        u uVarE;
        Object lottieDynamicValuesKt$rememberDynamicImageProperties$1$1;
        u uVar;
        com.airbnb.lottie.j jVar;
        Map map4;
        BusinessLine businessLine2;
        u uVar2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        str.getClass();
        str3.getClass();
        str4.getClass();
        yVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1272195249);
        if ((i3 & 6) == 0) {
            str6 = str;
            i4 = i3 | (i0Var2.g(str6) ? 4 : 2);
        } else {
            str6 = str;
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var2.g(str3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var2.e(i2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            z3 = z;
            i4 |= i0Var2.h(z3) ? 16384 : 8192;
        } else {
            z3 = z;
        }
        if ((i3 & 196608) == 0) {
            i4 |= i0Var2.g(str4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= i0Var2.g(yVar) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= i0Var2.g(qVar) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= i0Var2.h(z2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i4 |= i0Var2.g(str5) ? 536870912 : 268435456;
        }
        int i6 = (i0Var2.g(f2) ? 4 : 2) | (i0Var2.i(map) ? 32 : 16) | (i0Var2.i(map2) ? 256 : 128) | (i0Var2.g(f3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.e(businessLine == null ? -1 : businessLine.ordinal()) ? 16384 : 8192);
        if (i0Var2.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (i6 & 9363) == 9362) ? false : true)) {
            Object obj = androidx.compose.runtime.l.f6605a;
            if (z2) {
                i0Var2.j0(-1176664314);
                boolean z8 = ((i4 & 3670016) == 1048576) | ((i4 & 458752) == 131072);
                Object objU = i0Var2.U();
                if (z8 || objU == obj) {
                    objU = new in.swiggy.android.widget.deal.and.offer.compose.i(yVar, str4, 2);
                    i0Var2.t0(objU);
                }
                androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVar, (Function0) objU);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarC);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                if (str5 == null || StringsKt.T(str5)) {
                    z7 = false;
                    i0Var2.j0(62323252);
                } else {
                    i0Var2.j0(-1521938494);
                    a(str5, str3, i0Var2, ((i4 >> 27) & 14) | ((i4 >> 3) & 112));
                    z7 = false;
                }
                i0Var2.s(z7);
                i0Var2.s(true);
                i0Var2.s(z7);
                y1 y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                eVar = new e(str6, str2, str3, i2, z3, str4, yVar, qVar, z2, str5, f2, map, map2, f3, businessLine, i3, 0);
                y1Var = y1VarW;
            } else {
                i0Var2.j0(-1178648717);
                i0Var2.s(false);
                String string = StringsKt.u0(str).toString();
                boolean zG = i0Var2.g(string);
                Object objU2 = i0Var2.U();
                if (zG || objU2 == obj) {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        objU2 = x.x(string, "asset://", false) ? new com.airbnb.lottie.compose.m(StringsKt.X(string, "asset://")) : new com.airbnb.lottie.compose.r(string);
                    } else {
                        objU2 = null;
                    }
                    i0Var2.t0(objU2);
                }
                s sVar = (s) objU2;
                if (sVar == null) {
                    i0Var2.j0(-1176106067);
                    i0Var2.s(false);
                    lVar = null;
                } else {
                    i0Var2.j0(-1176106066);
                    com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(sVar, null, i0Var2, 0, 62);
                    i0Var2.s(false);
                    lVar = lVarG;
                }
                com.airbnb.lottie.j value = lVar != null ? lVar.getValue() : null;
                int i7 = i2 < 0 ? Integer.MAX_VALUE : i2 + 1;
                y2 y2Var = (y2) i0Var2.k(d0.f69864a);
                int i8 = i4 & 458752;
                boolean z9 = i8 == 131072;
                Object objU3 = i0Var2.U();
                if (z9 || objU3 == obj) {
                    objU3 = com.airbnb.lottie.compose.a.c(f2 == null, i0Var2);
                }
                h1 h1Var = (h1) objU3;
                int i9 = i4 >> 3;
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, ((Boolean) y2Var.getValue()).booleanValue() && ((Boolean) h1Var.getValue()).booleanValue() && (f2 == null || f2.floatValue() <= 1.0f), false, z, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i7, i0Var2, 692);
                com.airbnb.lottie.j jVar2 = value;
                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                boolean zG2 = i0Var2.g(jVar2) | i0Var2.g(context);
                Object objU4 = i0Var2.U();
                if (zG2 || objU4 == obj) {
                    Collection collectionValues = (jVar2 == null || (map3 = jVar2.f14294f) == null) ? null : map3.values();
                    if (collectionValues == null) {
                        collectionValues = EmptyList.f87280a;
                    }
                    if (collectionValues.isEmpty()) {
                        fVar = fVarA;
                        mapBuilderB = null;
                    } else {
                        in.swiggy.android.dls.utils.a aVar = new in.swiggy.android.dls.utils.a(context);
                        MapBuilder mapBuilder = new MapBuilder();
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            com.airbnb.lottie.model.c cVar = (com.airbnb.lottie.model.c) it.next();
                            Typeface typefaceCreate = cVar.f14346d;
                            String str7 = cVar.f14345c;
                            Iterator it2 = it;
                            String str8 = cVar.f14344a;
                            if (typefaceCreate == null) {
                                typefaceCreate = aVar.a(str8);
                            }
                            str7.getClass();
                            in.swiggy.android.dls.utils.a aVar2 = aVar;
                            com.airbnb.lottie.compose.f fVar2 = fVarA;
                            boolean zK = StringsKt.K(str7, "Italic", false);
                            boolean zK2 = StringsKt.K(str7, "Bold", false);
                            if (zK && zK2) {
                                i5 = 3;
                            } else if (zK) {
                                i5 = 2;
                            } else {
                                i5 = zK2 ? 1 : 0;
                            }
                            if (typefaceCreate.getStyle() != i5) {
                                typefaceCreate = Typeface.create(typefaceCreate, i5);
                                typefaceCreate.getClass();
                            }
                            String str9 = cVar.b;
                            str9.getClass();
                            mapBuilder.put(str9, typefaceCreate);
                            mapBuilder.put(str8 + "-" + str7, typefaceCreate);
                            it = it2;
                            aVar = aVar2;
                            fVarA = fVar2;
                        }
                        fVar = fVarA;
                        mapBuilderB = mapBuilder.b();
                    }
                    i0Var2.t0(mapBuilderB);
                    objU4 = mapBuilderB;
                } else {
                    fVar = fVarA;
                }
                Map map5 = (Map) objU4;
                int i10 = 65520 & i6;
                map.getClass();
                map2.getClass();
                businessLine.getClass();
                int i11 = i10 >> 3;
                i0Var2.j0(-526205220);
                if (map.isEmpty()) {
                    i0Var2.s(false);
                    uVarE = null;
                } else {
                    i0Var2.g0(1122929834, map);
                    String str10 = b0.M;
                    String[] strArr = {"**"};
                    boolean zI = i0Var2.i(map);
                    Object objU5 = i0Var2.U();
                    if (zI || objU5 == obj) {
                        objU5 = new b(map, 2);
                        i0Var2.t0(objU5);
                    }
                    uVarE = com.airbnb.lottie.compose.b.e(str10, strArr, (Function1) objU5, i0Var2);
                    i0Var2.s(false);
                    i0Var2.s(false);
                }
                int i12 = ((i10 >> 6) & 896) | (i11 & 112);
                Context context2 = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                float fL0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).l0();
                boolean zG3 = i0Var2.g(jVar2) | i0Var2.g(map2);
                Object objU6 = i0Var2.U();
                if (zG3 || objU6 == obj) {
                    objU6 = t.p(p0.c());
                    i0Var2.t0(objU6);
                }
                h1 h1Var2 = (h1) objU6;
                boolean zI2 = ((((i12 & 896) ^ 384) > 256 && i0Var2.e(businessLine.ordinal())) || (i12 & 384) == 256) | i0Var2.i(jVar2) | i0Var2.i(map2) | i0Var2.g(h1Var2) | i0Var2.i(context2) | i0Var2.d(fL0);
                Object objU7 = i0Var2.U();
                if (zI2 || objU7 == obj) {
                    uVar = uVarE;
                    i0Var = i0Var2;
                    lottieDynamicValuesKt$rememberDynamicImageProperties$1$1 = new LottieDynamicValuesKt$rememberDynamicImageProperties$1$1(jVar2, map2, context2, businessLine, fL0, h1Var2, null);
                    h1Var2 = h1Var2;
                    jVar = jVar2;
                    map4 = map2;
                    businessLine2 = businessLine;
                    i0Var.t0(lottieDynamicValuesKt$rememberDynamicImageProperties$1$1);
                } else {
                    map4 = map2;
                    i0Var = i0Var2;
                    lottieDynamicValuesKt$rememberDynamicImageProperties$1$1 = objU7;
                    uVar = uVarE;
                    jVar = jVar2;
                    businessLine2 = businessLine;
                }
                androidx.compose.runtime.j.h(jVar, map4, businessLine2, (Function2) lottieDynamicValuesKt$rememberDynamicImageProperties$1$1, i0Var);
                boolean zG4 = i0Var.g((Map) h1Var2.getValue()) | i0Var.g(jVar);
                Object objU8 = i0Var.U();
                if (zG4 || objU8 == obj) {
                    if (jVar == null || ((Map) h1Var2.getValue()).isEmpty()) {
                        objU8 = EmptyList.f87280a;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        i.c(jVar, linkedHashMap, jVar.f14298j, EmptyList.f87280a, 0);
                        Map map6 = (Map) h1Var2.getValue();
                        ArrayList arrayList = new ArrayList();
                        Iterator it3 = map6.entrySet().iterator();
                        while (it3.hasNext()) {
                            Map.Entry entry = (Map.Entry) it3.next();
                            String str11 = (String) entry.getKey();
                            Bitmap bitmap = (Bitmap) entry.getValue();
                            Iterable iterable = (Set) linkedHashMap.get(str11);
                            if (iterable == null) {
                                iterable = EmptySet.f87282a;
                            }
                            Iterable iterable2 = iterable;
                            LinkedHashMap linkedHashMap2 = linkedHashMap;
                            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(iterable2, 10));
                            Iterator it4 = iterable2.iterator();
                            while (it4.hasNext()) {
                                List list = (List) it4.next();
                                Bitmap bitmap2 = b0.L;
                                String[] strArr2 = (String[]) list.toArray(new String[0]);
                                arrayList2.add(new u(bitmap2, new com.airbnb.lottie.model.e((String[]) Arrays.copyOf(strArr2, strArr2.length)), bitmap));
                                it4 = it4;
                                it3 = it3;
                            }
                            f0.u(arrayList2, arrayList);
                            linkedHashMap = linkedHashMap2;
                        }
                        objU8 = arrayList;
                    }
                    i0Var.t0(objU8);
                }
                List list2 = (List) objU8;
                boolean zG5 = i0Var.g(uVar) | i0Var.g(list2) | ((((i6 & 7168) ^ 3072) > 2048 && i0Var.g(f3)) || (i6 & 3072) == 2048) | i0Var.g(jVar);
                Object objU9 = i0Var.U();
                if (zG5 || objU9 == obj) {
                    ListBuilder listBuilderB = z.b();
                    if (uVar != null) {
                        listBuilderB.add(uVar);
                    }
                    listBuilderB.addAll(list2);
                    if (jVar != null) {
                        if (f3 != null) {
                            float fB = jVar.b() / 1000.0f;
                            if (fB <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                uVar2 = null;
                            } else {
                                uVar2 = new u(b0.C, new com.airbnb.lottie.model.e("Progress"), Float.valueOf(kotlin.ranges.r.c(kotlin.ranges.r.c(f3.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * fB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fB)));
                            }
                        } else {
                            uVar2 = null;
                        }
                        if (uVar2 != null) {
                            listBuilderB.add(uVar2);
                        }
                    }
                    ListBuilder listBuilderA = z.a(listBuilderB);
                    if (listBuilderA.isEmpty()) {
                        listBuilderA = null;
                    }
                    objU9 = listBuilderA != null ? new com.airbnb.lottie.compose.t(listBuilderA) : null;
                    i0Var.t0(objU9);
                }
                com.airbnb.lottie.compose.t tVar = (com.airbnb.lottie.compose.t) objU9;
                androidx.compose.ui.q qVarH = androidx.compose.ui.n.b;
                if (f2 != null) {
                    i0Var.j0(1486117477);
                    float fC = kotlin.ranges.r.c(f2.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    boolean zG6 = i0Var.g(h1Var);
                    Object objU10 = i0Var.U();
                    if (zG6 || objU10 == obj) {
                        z4 = true;
                        objU10 = new b(h1Var, 1);
                        i0Var.t0(objU10);
                    } else {
                        z4 = true;
                    }
                    qVarH = androidx.compose.ui.layout.i0.h(qVarH, 0L, fC, (Function1) objU10, 4);
                    i0Var.s(false);
                } else {
                    z4 = true;
                    i0Var.j0(1486122327);
                    i0Var.s(false);
                }
                androidx.compose.ui.q qVarThen = qVar.then(qVarH);
                boolean z10 = ((i4 & 3670016) == 1048576 ? z4 : false) | (i8 == 131072 ? z4 : false);
                Object objU11 = i0Var.U();
                if (z10 || objU11 == obj) {
                    objU11 = new in.swiggy.android.widget.deal.and.offer.compose.i(yVar, str4, 3);
                    i0Var.t0(objU11);
                }
                androidx.compose.ui.q qVarC2 = in.swiggy.android.widget.compose.kit.e.c(qVarThen, (Function0) objU11);
                z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC2);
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
                if (jVar != null || str2 == null || StringsKt.T(str2)) {
                    z5 = false;
                    i0Var.j0(2056739065);
                } else {
                    i0Var.j0(2060764446);
                    a(str2, str3, i0Var, i9 & 126);
                    z5 = false;
                }
                i0Var.s(z5);
                if (jVar != null) {
                    i0Var.j0(2060973448);
                    k0 k0Var = n2.f3607c;
                    com.airbnb.lottie.compose.f fVar3 = fVar;
                    boolean zG7 = i0Var.g(fVar3);
                    Object objU12 = i0Var.U();
                    if (zG7 || objU12 == obj) {
                        objU12 = new j(fVar3, 2);
                        i0Var.t0(objU12);
                    }
                    i0 i0Var3 = i0Var;
                    com.airbnb.lottie.compose.c.c(jVar, (Function0) objU12, k0Var, false, false, false, false, null, false, tVar, null, o.f7679a, false, false, map5, null, false, i0Var3, 1073742208, 48, 112120);
                    i0Var = i0Var3;
                    i0Var.s(false);
                    z6 = true;
                } else {
                    if (lVar != null) {
                        z6 = true;
                        if (lVar.d()) {
                            i0Var.j0(-349147827);
                        }
                        i0Var.s(z5);
                    } else {
                        z6 = true;
                    }
                    i0Var.j0(2056739065);
                    i0Var.s(z5);
                }
                i0Var.s(z6);
            }
            y1Var.f6839d = eVar;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            eVar = new e(str, str2, str3, i2, z, str4, yVar, qVar, z2, str5, f2, map, map2, f3, businessLine, i3, 1);
            y1Var = y1VarW2;
            y1Var.f6839d = eVar;
        }
    }

    public static final String c(long j2) {
        if (j2 < 0) {
            j2 = 0;
        }
        return StringsKt.W(2, String.valueOf(j2));
    }
}
