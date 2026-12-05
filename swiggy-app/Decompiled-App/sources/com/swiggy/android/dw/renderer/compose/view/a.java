package com.swiggy.android.dw.renderer.compose.view;

import android.content.Context;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.e0;
import androidx.compose.ui.text.s0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.a2;
import com.swiggy.android.dw.schema.properties.b7;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.f6;
import com.swiggy.android.dw.schema.properties.f7;
import com.swiggy.android.dw.schema.properties.i6;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j2;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.l5;
import com.swiggy.android.dw.schema.properties.l6;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.o5;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.r6;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.v4;
import com.swiggy.android.dw.schema.properties.v6;
import com.swiggy.android.dw.schema.properties.w1;
import com.swiggy.android.dw.schema.properties.w6;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.x7;
import com.swiggy.android.dw.schema.properties.y6;
import com.swiggy.android.dw.schema.properties.z1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.encoding.Base64$PaddingOption;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f25601a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(2), false, -832174767);
    public static final androidx.compose.runtime.internal.f b = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(3), false, 930011348);

    public static final void a(a1 a1Var, com.swiggy.android.dw.renderer.compose.h hVar, b1 b1Var, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        List list;
        int i3;
        int i4;
        long jF0;
        androidx.compose.ui.text.style.k kVar2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1125005959);
        int i5 = i2 | (i0Var2.i(a1Var) ? 4 : 2) | (i0Var2.i(hVar) ? 32 : 16) | (i0Var2.g(b1Var) ? 256 : 128) | (i0Var2.g(kVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i5 & 1, (74899 & i5) != 74898)) {
            c6 c6Var = a1Var.f25993d;
            Integer num = a1Var.f25996g;
            String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
            if (strM == null) {
                strM = "";
            }
            List<i6> list2 = a1Var.o;
            list2.getClass();
            for (i6 i6Var : list2) {
                boolean z = i6Var.f26186c;
                String str = i6Var.f26185a;
                if (!z) {
                    String strD = defpackage.w.D("<", str, ">");
                    strM = kotlin.text.x.t(strM, strD, defpackage.w.m(strD, " ", defpackage.w.D("</", str, ">")), false);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                i6 i6Var2 = (i6) it.next();
                int i6 = i5;
                String strD2 = defpackage.w.D("<", i6Var2.f26185a, ">");
                Iterator it2 = it;
                int iR = StringsKt.R(strM, strD2, 0, false, 6);
                if (iR != -1) {
                    int length = strD2.length() + iR;
                    String strT = kotlin.text.x.t(strD2, "<", "</", false);
                    int iR2 = StringsKt.R(strM, strT, 0, false, 6);
                    int length2 = strT.length() + iR2;
                    strM = StringsKt.Y(StringsKt.Y(strM, iR, length).toString(), iR2 - strD2.length(), length2 - strD2.length()).toString();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        com.swiggy.android.dw.renderer.compose.utils.b bVar = (com.swiggy.android.dw.renderer.compose.utils.b) it3.next();
                        Iterator it4 = it3;
                        int i7 = bVar.f25552a;
                        if (i7 >= iR) {
                            if (iR > i7 || i7 >= length2) {
                                bVar.f25552a = i7 - (strT.length() + strD2.length());
                            } else {
                                bVar.f25552a = i7 - strD2.length();
                            }
                        }
                        int i8 = bVar.b;
                        if (i8 > iR) {
                            if (iR > i8 || i8 >= length2) {
                                bVar.b = i8 - (strT.length() + strD2.length());
                            } else {
                                bVar.b = i8 - strD2.length();
                            }
                        }
                        it3 = it4;
                    }
                    arrayList.add(new com.swiggy.android.dw.renderer.compose.utils.b(iR, (length2 - strD2.length()) - strT.length(), i6Var2.b));
                }
                i5 = i6;
                it = it2;
            }
            int i9 = i5;
            strM.getClass();
            if (a1Var.f26002m) {
                strM = strM.toUpperCase(Locale.ROOT);
                strM.getClass();
            }
            z2 z2Var = i1.f8066h;
            float fS0 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).s0();
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(z2Var);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((com.swiggy.android.dw.renderer.compose.utils.b) obj).f25553c instanceof w1) {
                    arrayList2.add(obj);
                }
            }
            List<com.swiggy.android.dw.renderer.compose.utils.b> listS0 = CollectionsKt.s0(new m(), arrayList2);
            ArrayList<com.swiggy.android.dw.renderer.compose.utils.b> arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((com.swiggy.android.dw.renderer.compose.utils.b) obj2).f25553c instanceof z1) {
                    arrayList3.add(obj2);
                }
            }
            i0Var2.j0(1201059118);
            ArrayList<Triple> arrayList4 = new ArrayList(b0.q(arrayList3, 10));
            for (com.swiggy.android.dw.renderer.compose.utils.b bVar2 : arrayList3) {
                a2 a2Var = bVar2.f25553c;
                a2Var.getClass();
                l6 l6Var = ((z1) a2Var).b;
                i0Var2.j0(-2038656559);
                com.swiggy.android.dw.renderer.compose.theme.typography.a aVar = (com.swiggy.android.dw.renderer.compose.theme.typography.a) ((Map) i0Var2.k(com.swiggy.android.dw.renderer.compose.theme.typography.b.f25531c)).get(l6Var.b);
                i0Var2.s(false);
                arrayList4.add(new Triple(bVar2, l6Var, h(in.swiggy.android.orderdetails.utils.b.m0(l6Var.b, i0Var2), aVar)));
            }
            i0Var2.s(false);
            androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
            if (listS0.isEmpty()) {
                dVar2.c(strM);
                list = listS0;
            } else {
                int i10 = 0;
                int i11 = 0;
                for (com.swiggy.android.dw.renderer.compose.utils.b bVar3 : listS0) {
                    int i12 = i11 + 1;
                    List list3 = listS0;
                    int i13 = bVar3.f25552a;
                    if (i13 > i10) {
                        dVar2.c(strM.substring(i10, i13));
                    }
                    d1.a(dVar2, "img_" + i11, "�");
                    i10 = bVar3.b;
                    i11 = i12;
                    listS0 = list3;
                }
                list = listS0;
                if (i10 < strM.length()) {
                    dVar2.c(strM.substring(i10));
                }
            }
            for (Triple triple : arrayList4) {
                com.swiggy.android.dw.renderer.compose.utils.b bVar4 = (com.swiggy.android.dw.renderer.compose.utils.b) triple.f87271a;
                l6 l6Var2 = (l6) triple.b;
                b1 b1Var2 = (b1) triple.f87272c;
                ArrayList arrayList5 = new ArrayList();
                if (l6Var2.f26218d) {
                    arrayList5.add(androidx.compose.ui.text.style.k.f8660c);
                }
                if (l6Var2.f26217c) {
                    arrayList5.add(androidx.compose.ui.text.style.k.f8661d);
                }
                s0 s0Var = b1Var2.f8379a;
                androidx.compose.ui.text.font.i iVar = s0Var.f8637f;
                long j2 = s0Var.b;
                androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
                long j3 = j2 & 1095216660480L;
                if (j3 == 0) {
                    jF0 = j2;
                } else {
                    com.google.android.gms.dynamite.f.M(j2);
                    jF0 = com.google.android.gms.dynamite.f.F0(j3, androidx.compose.ui.unit.o.c(j2) / fS0);
                }
                androidx.compose.ui.text.font.t tVar = s0Var.f8634c;
                long jB = s0Var.f8639h;
                if (androidx.compose.ui.unit.o.d(jB)) {
                    com.google.android.gms.dynamite.f.M(jB);
                    jB = com.google.android.gms.internal.ads.a.b(fS0, jB, jB & 1095216660480L);
                }
                long j4 = jB;
                long jB2 = in.swiggy.android.notificationkit.processors.b.B(l6Var2.f26216a);
                if (arrayList5.isEmpty()) {
                    kVar2 = null;
                } else {
                    Iterator it5 = arrayList5.iterator();
                    if (!it5.hasNext()) {
                        kotlinx.io.a.y("Empty collection can't be reduced.");
                        return;
                    }
                    Object next = it5.next();
                    while (it5.hasNext()) {
                        next = new androidx.compose.ui.text.style.k(((androidx.compose.ui.text.style.k) next).f8662a | ((androidx.compose.ui.text.style.k) it5.next()).f8662a);
                    }
                    kVar2 = (androidx.compose.ui.text.style.k) next;
                }
                s0 s0Var2 = new s0(jB2, jF0, tVar, null, null, iVar, null, j4, null, null, null, 0L, kVar2, null, 61272);
                int i14 = bVar4.f25552a;
                int i15 = bVar4.b;
                int length3 = dVar2.f8393a.length();
                if (i15 > length3) {
                    i15 = length3;
                }
                dVar2.a(s0Var2, i14, i15);
                num = num;
            }
            Integer num2 = num;
            androidx.compose.ui.text.h hVarJ = dVar2.j();
            MapBuilder mapBuilder = new MapBuilder();
            Iterator it6 = list.iterator();
            int i16 = 0;
            while (it6.hasNext()) {
                int i17 = i16 + 1;
                a2 a2Var2 = ((com.swiggy.android.dw.renderer.compose.utils.b) it6.next()).f25553c;
                a2Var2.getClass();
                j2 j2Var = ((w1) a2Var2).b;
                float f2 = j2Var.b;
                long jP = dVar.p(f2);
                String strI = androidx.camera.camera2.internal.l.i(i16, "img_");
                int i18 = j2Var.f26194c;
                r6.Companion.getClass();
                if (i18 == 1) {
                    i3 = 5;
                } else {
                    if (i18 == 3) {
                        i4 = 6;
                    } else {
                        i3 = 7;
                    }
                    androidx.compose.ui.unit.d dVar3 = dVar;
                    mapBuilder.put(strI, new androidx.compose.foundation.text.b1(new e0(i4, jP, jP), new androidx.compose.runtime.internal.f(new l(dVar3, hVar, j2Var, f2, 0), true, 89361096)));
                    dVar = dVar3;
                    i16 = i17;
                    hVarJ = hVarJ;
                }
                i4 = i3;
                androidx.compose.ui.unit.d dVar4 = dVar;
                mapBuilder.put(strI, new androidx.compose.foundation.text.b1(new e0(i4, jP, jP), new androidx.compose.runtime.internal.f(new l(dVar4, hVar, j2Var, f2, 0), true, 89361096)));
                dVar = dVar4;
                i16 = i17;
                hVarJ = hVarJ;
            }
            androidx.compose.ui.text.h hVar2 = hVarJ;
            MapBuilder mapBuilderB = mapBuilder.b();
            long jB3 = in.swiggy.android.notificationkit.processors.b.B(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.p(a1Var.f25994e));
            int iIntValue = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
            Integer num3 = a1Var.f25997h;
            i0Var = i0Var2;
            androidx.compose.material3.l.b(hVar2, qVar, jB3, 0L, 0L, kVar, 0L, a1Var.f26001l ? 2 : 1, false, iIntValue, kotlin.ranges.r.d(num3 != null ? num3.intValue() : 1, 1, num2 != null ? num2.intValue() : Integer.MAX_VALUE), mapBuilderB, null, g(b1Var, i0Var2), i0Var, ((i9 >> 12) & 112) | ((i9 << 18) & 1879048192));
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(a1Var, hVar, b1Var, kVar, qVar, i2, 0);
        }
    }

    public static final void b(com.swiggy.android.dw.schema.model.v2.r rVar, com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        String strB;
        in.swiggy.android.nux.fragments.b bVar;
        androidx.compose.ui.layout.n nVar;
        rVar.getClass();
        k1 k1Var = rVar.f26093c;
        qVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1303389790);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.i(rVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(wVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var2.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
            if (k1Var.f26057h) {
                i0Var2.j0(-1513832626);
                Object objU = i0Var2.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.t.p(0);
                    i0Var2.t0(objU);
                }
                h1 h1Var = (h1) objU;
                Object objU2 = i0Var2.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.t.p(0);
                    i0Var2.t0(objU2);
                }
                h1 h1Var2 = (h1) objU2;
                int i4 = (i3 >> 3) & 112;
                int i5 = i3 << 6;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, rVar, i0Var2, (i5 & 7168) | i4 | (i5 & 896));
                Object objU3 = i0Var2.U();
                if (objU3 == w0Var) {
                    objU3 = new e(h1Var, h1Var2, 0);
                    i0Var2.t0(objU3);
                }
                androidx.compose.ui.q qVarB2 = j1.b(qVarB, (Function1) objU3);
                x2 x2Var = rVar.f26094d;
                if (x2Var == null) {
                    i0Var2.j0(-1513451017);
                    i0Var2.s(false);
                    i0Var = i0Var2;
                    strB = null;
                } else {
                    i0Var2.j0(-1513451016);
                    i0Var = i0Var2;
                    strB = hVar.b(x2Var, ((Number) h1Var2.getValue()).intValue(), ((Number) h1Var.getValue()).intValue(), i0Var, 0);
                    i0Var.s(false);
                }
                s4 s4Var = rVar.f26096f;
                if (s4Var == null) {
                    i0Var.j0(-1513319050);
                    i0Var.s(false);
                    bVar = null;
                } else {
                    i0Var.j0(-1513319049);
                    in.swiggy.android.nux.fragments.b bVarC = hVar.c(s4Var, ((Number) h1Var2.getValue()).intValue(), ((Number) h1Var.getValue()).intValue(), i0Var);
                    i0Var.s(false);
                    bVar = bVarC;
                }
                int i6 = rVar.f26095e;
                m2.Companion.getClass();
                if (i6 == 1) {
                    nVar = androidx.compose.ui.layout.o.f7684g;
                } else {
                    nVar = i6 == 2 ? androidx.compose.ui.layout.o.b : androidx.compose.ui.layout.o.f7679a;
                }
                if (strB == null || StringsKt.T(strB)) {
                    i0Var.j0(-1513118789);
                    androidx.compose.foundation.layout.r.a(qVarB2, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1513060168);
                    in.swiggy.android.widget.dynamic.widget.compose.c cVar = hVar.f25505c;
                    com.swiggy.android.dw.schema.properties.c cVar2 = k1Var.q;
                    i0 i0Var3 = i0Var;
                    com.swiggy.android.dw.renderer.compose.utils.res.d.a(cVar, strB, cVar2 != null ? cVar2.f26139a : null, qVarB2, nVar, bVar, in.swiggy.android.widget.rxcards.viewmodels.rdg.h.o(rVar.f26097g), false, i0Var3, 0, 128);
                    i0Var = i0Var3;
                    i0Var.s(false);
                }
            } else {
                i0Var = i0Var2;
                i0Var.j0(-1515071324);
            }
            i0Var.s(false);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(rVar, wVar, qVar, i2, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    public static final void c(h0 h0Var, com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        long jB;
        String str;
        h0Var.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1026968994);
        int i3 = i2 | (i0Var.i(h0Var) ? 4 : 2) | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
            boolean zG = i0Var.g(h0Var);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                h0 h0VarD = h0Var.d();
                k1 k1Var = h0VarD.f26037c;
                c8 c8Var = k1Var.f26052c;
                x7 x7Var = c8Var instanceof x7 ? (x7) c8Var : null;
                c8 c8Var2 = k1Var.f26053d;
                x7 x7Var2 = c8Var2 instanceof x7 ? (x7) c8Var2 : null;
                if (h0VarD.f26040f != 2 || x7Var == null) {
                    objU = h0VarD;
                } else {
                    float f2 = x7Var.b;
                    if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || x7Var2 == null) {
                        objU = h0VarD;
                    } else {
                        float f3 = x7Var2.b;
                        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            objU = h0.c(h0VarD, null, k1.b(k1Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new x7(f2 - 1.6f), new x7(f3 - 1.6f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, k1Var.f26059j.a(new e5(0.8f, 0.8f, 0.8f, 0.8f)), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 2096627), null, null, 0, 29);
                        } else {
                            objU = h0VarD;
                        }
                    }
                }
                i0Var.t0(objU);
            }
            h0 h0Var2 = (h0) objU;
            androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, h0Var2, i0Var, ((i3 << 6) & 7168) | ((i3 >> 3) & 112));
            if (h0Var2.f26040f == 2) {
                jB = in.swiggy.android.notificationkit.processors.b.B(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR);
            } else {
                String str2 = h0Var2.f26038d;
                if (str2 == null) {
                    str2 = "#000000";
                }
                jB = in.swiggy.android.notificationkit.processors.b.B(str2);
            }
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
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
            androidx.compose.ui.graphics.painter.c cVarB = org.jetbrains.compose.resources.g.b((org.jetbrains.compose.resources.d) com.swiggy.android.dw.renderer_compose_beta.generated.resources.a.f25841a.getF87262a(), i0Var);
            com.swiggy.android.dw.schema.properties.c cVar = h0Var2.f26037c.q;
            if (cVar == null || (str = cVar.f26139a) == null) {
                str = "Rating Star";
            }
            androidx.compose.material3.f.a(cVarB, str, androidx.compose.foundation.layout.w.f3660a.b(androidx.compose.ui.n.b), jB, i0Var, 8);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 9, qVar, h0Var, wVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x029b  */
    /* JADX WARN: Code duplicated, block: B:88:0x022d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(com.swiggy.android.dw.schema.model.v2.w0 w0Var, com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        int i3;
        int i4;
        Object objA;
        in.swiggy.android.nux.fragments.b bVar;
        int i5 = 0;
        w0Var.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(525825799);
        int i6 = i2 | (i0Var.i(w0Var) ? 4 : 2) | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
            Object obj = w0Var.f26122d;
            k1 k1Var = w0Var.f26121c;
            Object objU = i0Var.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (objU == obj2) {
                objU = androidx.compose.runtime.t.p(0);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == obj2) {
                objU2 = androidx.compose.runtime.t.p(0);
                i0Var.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            if (k1Var.f26057h) {
                i0Var.j0(1131026490);
                int i7 = (i6 >> 3) & 112;
                int i8 = i6 << 6;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, w0Var, i0Var, i7 | (i8 & 896) | (i8 & 7168));
                Object objU3 = i0Var.U();
                if (objU3 == obj2) {
                    objU3 = new e(h1Var, h1Var2, 1);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.q qVarB2 = j1.b(qVarB, (Function1) objU3);
                if (obj == null) {
                    i0Var.j0(1131265810);
                    androidx.compose.foundation.layout.r.a(qVarB2, i0Var, 0);
                    i0Var.s(false);
                    z = false;
                } else {
                    i0Var.j0(1131333824);
                    boolean zG = i0Var.g(obj);
                    Object objU4 = i0Var.U();
                    if (zG || objU4 == obj2) {
                        if (obj instanceof l5) {
                            objA = ((l5) obj).b;
                        } else {
                            if (obj instanceof r5) {
                                in.swiggy.android.widget.dynamic.widget.compose.factory.h hVar2 = hVar.f25504a;
                                r5 r5Var = (r5) obj;
                                String str = r5Var.b;
                                Map map = r5Var.f26248c;
                                in.swiggy.android.widget.dynamic.widget.compose.factory.i iVar = hVar2.f71219a;
                                str.getClass();
                                objA = iVar.b.a(str, null, null, map);
                            } else {
                                if (!(obj instanceof o5)) {
                                    androidx.work.impl.model.p.j();
                                    return;
                                }
                                kotlin.io.encoding.a aVar = kotlin.io.encoding.b.f87396f;
                                byte[] bArrO = kotlin.text.x.o(((o5) obj).b);
                                int length = bArrO.length;
                                aVar.getClass();
                                Base64$PaddingOption base64$PaddingOption = aVar.f87400d;
                                int length2 = bArrO.length;
                                kotlin.collections.c cVar = kotlin.collections.f.Companion;
                                cVar.getClass();
                                kotlin.collections.c.a(0, length, length2);
                                int iA = aVar.a(length);
                                byte[] bArr = new byte[iA];
                                int length3 = bArrO.length;
                                cVar.getClass();
                                kotlin.collections.c.a(0, length, length3);
                                int iA2 = aVar.a(length);
                                if (iA < 0) {
                                    kotlinx.io.a.i(androidx.camera.camera2.internal.l.i(iA, "destination offset: 0, destination size: "));
                                    return;
                                }
                                if (iA2 < 0 || iA2 > iA) {
                                    kotlinx.io.a.i(defpackage.w.g(iA, iA2, "The destination array does not have enough capacity, destination offset: 0, destination size: ", ", capacity needed: "));
                                    return;
                                }
                                byte[] bArr2 = aVar.f87398a ? kotlin.io.encoding.c.f87403c : kotlin.io.encoding.c.f87402a;
                                int i9 = aVar.b ? aVar.f87401e : Integer.MAX_VALUE;
                                int i10 = 0;
                                int i11 = 0;
                                while (true) {
                                    i3 = i5;
                                    i4 = i10 + 2;
                                    if (i4 >= length) {
                                        break;
                                    }
                                    int iMin = Math.min((length - i10) / 3, i9);
                                    byte[] bArr3 = bArr2;
                                    int i12 = i3;
                                    while (i12 < iMin) {
                                        int i13 = i12;
                                        int i14 = bArrO[i10] & 255;
                                        int i15 = i10 + 2;
                                        int i16 = bArrO[i10 + 1] & 255;
                                        i10 += 3;
                                        int i17 = (i14 << 16) | (i16 << 8) | (bArrO[i15] & 255);
                                        bArr[i11] = bArr3[i17 >>> 18];
                                        bArr[i11 + 1] = bArr3[(i17 >>> 12) & 63];
                                        int i18 = i11 + 3;
                                        bArr[i11 + 2] = bArr3[(i17 >>> 6) & 63];
                                        i11 += 4;
                                        bArr[i18] = bArr3[i17 & 63];
                                        i12 = i13 + 1;
                                    }
                                    if (iMin == i9 && i10 != length) {
                                        int i19 = i11 + 1;
                                        byte[] bArr4 = kotlin.io.encoding.b.f87397g;
                                        bArr[i11] = bArr4[i3];
                                        i11 += 2;
                                        bArr[i19] = bArr4[1];
                                    }
                                    i5 = i3;
                                    bArr2 = bArr3;
                                }
                                byte[] bArr5 = bArr2;
                                int i20 = length - i10;
                                if (i20 != 1) {
                                    if (i20 == 2) {
                                        int i21 = ((bArrO[i10 + 1] & 255) << 2) | ((bArrO[i10] & 255) << 10);
                                        bArr[i11] = bArr5[i21 >>> 12];
                                        int i22 = i11 + 2;
                                        bArr[i11 + 1] = bArr5[(i21 >>> 6) & 63];
                                        int i23 = i11 + 3;
                                        bArr[i22] = bArr5[i21 & 63];
                                        if (base64$PaddingOption == Base64$PaddingOption.PRESENT || base64$PaddingOption == Base64$PaddingOption.PRESENT_OPTIONAL) {
                                            bArr[i23] = 61;
                                        }
                                    }
                                    if (i10 == length) {
                                        defpackage.e.f("Check failed.");
                                        return;
                                    }
                                    objU4 = "data:image/svg+xml;base64,".concat(new String(bArr, Charsets.f87536e));
                                } else {
                                    i4 = i10 + 1;
                                    int i24 = (bArrO[i10] & 255) << 4;
                                    bArr[i11] = bArr5[i24 >>> 6];
                                    int i25 = i11 + 2;
                                    bArr[i11 + 1] = bArr5[i24 & 63];
                                    if (base64$PaddingOption == Base64$PaddingOption.PRESENT || base64$PaddingOption == Base64$PaddingOption.PRESENT_OPTIONAL) {
                                        bArr[i25] = 61;
                                        bArr[i11 + 3] = 61;
                                    }
                                }
                                i10 = i4;
                                if (i10 == length) {
                                    defpackage.e.f("Check failed.");
                                    return;
                                }
                                objU4 = "data:image/svg+xml;base64,".concat(new String(bArr, Charsets.f87536e));
                            }
                            i0Var.t0(objU4);
                        }
                        i3 = 0;
                        objU4 = objA;
                        i0Var.t0(objU4);
                    } else {
                        i3 = 0;
                        qVarB2 = qVarB2;
                    }
                    String str2 = (String) objU4;
                    s4 s4Var = w0Var.f26123e;
                    if (s4Var == null) {
                        i0Var.j0(1131483677);
                        i0Var.s(i3);
                        bVar = null;
                    } else {
                        i0Var.j0(1131483678);
                        in.swiggy.android.nux.fragments.b bVarC = hVar.c(s4Var, ((Number) h1Var.getValue()).intValue(), ((Number) h1Var2.getValue()).intValue(), i0Var);
                        i0Var.s(i3);
                        bVar = bVarC;
                    }
                    in.swiggy.android.widget.dynamic.widget.compose.c cVar2 = hVar.f25505c;
                    com.swiggy.android.dw.schema.properties.c cVar3 = k1Var.q;
                    com.swiggy.android.dw.renderer.compose.utils.res.d.a(cVar2, str2, cVar3 != null ? cVar3.f26139a : null, qVarB2, androidx.compose.ui.layout.o.b, bVar, in.swiggy.android.widget.rxcards.viewmodels.rdg.h.o(w0Var.f26124f), true, i0Var, 12607488, 0);
                    z = false;
                    i0Var.s(false);
                }
            } else {
                i0Var.j0(1129749755);
                z = false;
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 11, qVar, w0Var, wVar);
        }
    }

    public static final void e(a1 a1Var, com.swiggy.android.dw.schema.model.v2.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.text.style.k kVar;
        Map map;
        androidx.compose.ui.q qVarG;
        a1Var.getClass();
        k1 k1Var = a1Var.f25992c;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-383768946);
        int i3 = i2 | (i0Var.i(a1Var) ? 4 : 2) | (i0Var.i(wVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Typography typography = a1Var.n;
            boolean z = a1Var.f26000k;
            if (k1Var.f26057h) {
                i0Var.j0(342559317);
                com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) i0Var.k(com.swiggy.android.dw.renderer.compose.c.f25494a);
                int i4 = (i3 >> 3) & 112;
                int i5 = i3 << 6;
                androidx.compose.ui.q qVarB = com.swiggy.android.dw.renderer.compose.behaviour.b.b(hVar, qVar, a1Var, i0Var, (i5 & 7168) | i4 | (i5 & 896));
                int i6 = com.swiggy.android.dw.renderer.compose.utils.a.f25551a;
                f6 f6Var = (f6) a1Var.p.get(new v4(0));
                if (f6Var != null && (qVarG = n1.g(qVarB, f6Var.f26162a, f6Var.b)) != null) {
                    qVarB = qVarG;
                }
                androidx.compose.ui.g gVarO = in.swiggy.android.menupage.fragment.g.o(a1Var.f25998i);
                boolean z2 = a1Var.f25999j;
                if (z2 && z) {
                    kVar = new androidx.compose.ui.text.style.k(3);
                } else if (z2) {
                    kVar = androidx.compose.ui.text.style.k.f8661d;
                } else {
                    kVar = z ? androidx.compose.ui.text.style.k.f8660c : null;
                }
                androidx.compose.ui.text.style.k kVar2 = kVar;
                List list = k1Var.r;
                com.swiggy.android.dw.schema.properties.e0.Companion.getClass();
                if (list.contains(new com.swiggy.android.dw.schema.properties.e0(1002))) {
                    i0Var.j0(343700210);
                    map = (Map) i0Var.k(com.swiggy.android.dw.renderer.compose.theme.typography.b.f25531c);
                    i0Var.s(false);
                } else {
                    i0Var.j0(343772316);
                    map = (Map) i0Var.k(com.swiggy.android.dw.renderer.compose.theme.typography.b.f25532d);
                    i0Var.s(false);
                }
                com.swiggy.android.dw.renderer.compose.theme.typography.a aVar = (com.swiggy.android.dw.renderer.compose.theme.typography.a) map.get(typography);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                b1 b1VarM0 = in.swiggy.android.orderdetails.utils.b.m0(typography, i0Var);
                ref$ObjectRef.f87429a = b1VarM0;
                float f2 = a1Var.f25995f;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    ref$ObjectRef.f87429a = b1.b(b1VarM0, 0L, com.google.android.gms.dynamite.f.F0(4294967296L, f2), null, null, 0L, 0, 0L, null, null, 16777213);
                }
                ref$ObjectRef.f87429a = h((b1) ref$ObjectRef.f87429a, aVar);
                z2 z2Var = i1.f8066h;
                androidx.compose.runtime.j.a(z2Var.a(new androidx.compose.ui.unit.e(((androidx.compose.ui.unit.d) i0Var.k(z2Var)).l0(), 1.0f)), androidx.compose.runtime.internal.g.d(-570325677, new j(qVarB, a1Var, ref$ObjectRef, gVarO, aVar, hVar, kVar2, 0), i0Var), i0Var, 56);
            } else {
                i0Var.j0(339395860);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(i2, 12, qVar, a1Var, wVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:180:0x039e  */
    public static final void f(final com.swiggy.android.dw.renderer.compose.h hVar, final g1 g1Var, final o oVar, final int i2, final int i3, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i4) {
        int i5;
        g1 g1Var2;
        i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        String str;
        boolean z;
        float fD;
        Float fValueOf;
        Float fValueOf2;
        String strS;
        boolean z2;
        String str2;
        int i6;
        kotlin.coroutines.d dVar;
        Object videoView_androidKt$VideoPlayer$6$1;
        String str3;
        d dVar2;
        kotlin.coroutines.d dVar3;
        int i7;
        final o oVar2 = oVar;
        hVar.getClass();
        g1Var.getClass();
        oVar2.getClass();
        qVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1902310410);
        if ((i4 & 6) == 0) {
            i5 = (i0Var2.i(hVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var2.i(g1Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var2.g(oVar2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var2.e(i2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= i0Var2.e(i3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= i0Var2.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i8 = i5;
        if (i0Var2.Z(i8 & 1, (74899 & i8) != 74898)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU);
            }
            d0 d0Var = (d0) objU;
            d dVar4 = (d) i0Var2.k(n.f25642a);
            j7 j7Var = g1Var.f26027d;
            y6 y6Var = g1Var.f26030g;
            if (j7Var == null) {
                i0Var2.j0(364442343);
                i0Var2.s(false);
                str2 = null;
            } else {
                i0Var2.j0(364442344);
                i0Var2.j0(2089968029);
                if (j7Var instanceof f7) {
                    i0Var2.j0(-1585412928);
                    i0Var2.s(false);
                    strS = ((f7) j7Var).b;
                    z2 = false;
                } else {
                    if (!(j7Var instanceof i7)) {
                        throw defpackage.w.y(-1585413916, i0Var2, false);
                    }
                    i0Var2.j0(-1903097270);
                    i7 i7Var = (i7) j7Var;
                    boolean z3 = i7Var.f26189e;
                    String str4 = i7Var.b;
                    str = "";
                    if (StringsKt.T(str4)) {
                        z2 = false;
                        i0Var2.s(false);
                        i0Var2.s(false);
                    } else {
                        Float f2 = i7Var.f26187c;
                        if (f2 == null) {
                            i0Var2.j0(-1902972124);
                            i0Var2.s(false);
                            z3 = z3;
                            fValueOf = null;
                        } else {
                            i0Var2.j0(-1902972123);
                            float fFloatValue = f2.floatValue();
                            if (z3) {
                                i0Var2.j0(-991972367);
                                fD = com.swiggy.android.dw.renderer.compose.h.d(fFloatValue, i0Var2);
                                z = false;
                                i0Var2.s(false);
                            } else {
                                z = false;
                                i0Var2.j0(-991971925);
                                i0Var2.s(false);
                                fD = fFloatValue;
                            }
                            i0Var2.s(z);
                            fValueOf = Float.valueOf(fD);
                        }
                        int iFloatValue = fValueOf != null ? (int) fValueOf.floatValue() : i2;
                        Float f3 = i7Var.f26188d;
                        if (f3 == null) {
                            i0Var2.j0(-1902804476);
                            i0Var2.s(false);
                            fValueOf2 = null;
                        } else {
                            i0Var2.j0(-1902804475);
                            float fFloatValue2 = f3.floatValue();
                            if (z3) {
                                i0Var2.j0(1939639306);
                                fFloatValue2 = com.swiggy.android.dw.renderer.compose.h.d(fFloatValue2, i0Var2);
                            } else {
                                i0Var2.j0(1939639748);
                            }
                            i0Var2.s(false);
                            i0Var2.s(false);
                            fValueOf2 = Float.valueOf(fFloatValue2);
                        }
                        int iFloatValue2 = fValueOf2 != null ? (int) fValueOf2.floatValue() : i3;
                        in.swiggy.android.widget.dynamic.widget.compose.factory.a aVar = hVar.f25507e;
                        strS = aVar != null ? in.swiggy.android.commons.utils.imageutil.g.s(str4, aVar.f71181a, iFloatValue2, iFloatValue, false, null, false, 96) : "";
                        z2 = false;
                        i0Var2.s(false);
                    }
                    i0Var2.s(z2);
                    str2 = str;
                }
                i0Var2.s(z2);
                str = strS;
                i0Var2.s(z2);
                str2 = str;
            }
            boolean zG = i0Var2.g(context) | i0Var2.g(dVar4);
            Object objU2 = i0Var2.U();
            Object obj = objU2;
            if (zG || objU2 == w0Var) {
                dVar4.getClass();
                context.getClass();
                com.google.android.exoplayer2.e0 e0VarA = new com.google.android.exoplayer2.q(context).a();
                if (y6Var instanceof w6) {
                    i6 = 2;
                } else {
                    if (!(y6Var instanceof v6) && !(y6Var instanceof x6)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i6 = 0;
                }
                e0VarA.f0(i6);
                e0VarA.v(true);
                e0VarA.T(g1Var.f26035l ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
                i0Var2.t0(e0VarA);
                obj = e0VarA;
            }
            com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) obj;
            if (rVar == null) {
                i0Var2.j0(365063305);
                ((w2) oVar2.f25649h).setValue(Boolean.FALSE);
                androidx.compose.foundation.layout.r.a(qVar, i0Var2, (i8 >> 15) & 14);
                i0Var2.s(false);
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i9 = 0;
                function2 = new Function2() { // from class: com.swiggy.android.dw.renderer.compose.view.z
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i9) {
                            case 0:
                                ((Integer) obj3).intValue();
                                a.f(hVar, g1Var, oVar2, i2, i3, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i4 | 1));
                                break;
                            default:
                                ((Integer) obj3).intValue();
                                a.f(hVar, g1Var, oVar2, i2, i3, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i4 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                g1Var2 = g1Var;
                i0Var2.j0(362882796);
                i0Var2.s(false);
                boolean zI = i0Var2.i(rVar) | i0Var2.i(g1Var2);
                Object objU3 = i0Var2.U();
                if (zI || objU3 == w0Var) {
                    objU3 = new VideoView_androidKt$VideoPlayer$2$1(rVar, g1Var2, null);
                    i0Var2.t0(objU3);
                }
                androidx.compose.runtime.j.g(i0Var2, y6Var, (Function2) objU3);
                Boolean bool = (Boolean) ((w2) oVar2.f25643a).getValue();
                bool.booleanValue();
                int i10 = i8 & 896;
                boolean zI2 = i0Var2.i(rVar) | (i10 == 256);
                Object objU4 = i0Var2.U();
                if (zI2 || objU4 == w0Var) {
                    objU4 = new VideoView_androidKt$VideoPlayer$3$1(rVar, oVar2, null);
                    i0Var2.t0(objU4);
                }
                androidx.compose.runtime.j.g(i0Var2, bool, (Function2) objU4);
                Float fValueOf3 = Float.valueOf(oVar2.f25650i.i());
                boolean zI3 = i0Var2.i(rVar) | (i10 == 256);
                Object objU5 = i0Var2.U();
                if (zI3 || objU5 == w0Var) {
                    objU5 = new VideoView_androidKt$VideoPlayer$4$1(rVar, oVar2, null);
                    i0Var2.t0(objU5);
                }
                androidx.compose.runtime.j.g(i0Var2, fValueOf3, (Function2) objU5);
                Long lValueOf = Long.valueOf(oVar2.f25644c.i());
                boolean zI4 = i0Var2.i(rVar) | (i10 == 256);
                Object objU6 = i0Var2.U();
                if (zI4 || objU6 == w0Var) {
                    dVar = null;
                    objU6 = new VideoView_androidKt$VideoPlayer$5$1(rVar, oVar2, null);
                    i0Var2.t0(objU6);
                } else {
                    dVar = null;
                }
                androidx.compose.runtime.j.g(i0Var2, lValueOf, (Function2) objU6);
                boolean zG2 = i0Var2.g(str2) | i0Var2.i(dVar4) | i0Var2.i(rVar) | (i10 == 256);
                Object objU7 = i0Var2.U();
                if (zG2 || objU7 == w0Var) {
                    kotlin.coroutines.d dVar5 = dVar;
                    str3 = str2;
                    dVar2 = dVar4;
                    dVar3 = dVar5;
                    videoView_androidKt$VideoPlayer$6$1 = new VideoView_androidKt$VideoPlayer$6$1(str3, dVar2, rVar, oVar2, null);
                    oVar2 = oVar2;
                    i0Var2.t0(videoView_androidKt$VideoPlayer$6$1);
                } else {
                    videoView_androidKt$VideoPlayer$6$1 = objU7;
                    dVar2 = dVar4;
                    dVar3 = dVar;
                    str3 = str2;
                }
                androidx.compose.runtime.j.i(str3, dVar2, (Function2) videoView_androidKt$VideoPlayer$6$1, i0Var2);
                boolean zI5 = i0Var2.i(rVar) | (i10 == 256);
                Object objU8 = i0Var2.U();
                if (zI5 || objU8 == w0Var) {
                    objU8 = new VideoView_androidKt$VideoPlayer$7$1(rVar, oVar2, dVar3);
                    i0Var2.t0(objU8);
                }
                androidx.compose.runtime.j.g(i0Var2, rVar, (Function2) objU8);
                boolean zI6 = i0Var2.i(rVar) | (i10 == 256) | i0Var2.i(d0Var) | i0Var2.i(g1Var2);
                Object objU9 = i0Var2.U();
                if (zI6 || objU9 == w0Var) {
                    androidx.compose.animation.core.a aVar2 = new androidx.compose.animation.core.a(rVar, oVar2, d0Var, g1Var2, 4);
                    i0Var2.t0(aVar2);
                    objU9 = aVar2;
                }
                androidx.compose.runtime.j.e(rVar, (Function1) objU9, i0Var2);
                int i11 = g1Var2.f26031h;
                b7.Companion.getClass();
                if (i11 == 1) {
                    i7 = 0;
                } else if (i11 == 2) {
                    i7 = 4;
                } else if (i11 == 3) {
                    i7 = 3;
                } else {
                    i7 = 0;
                }
                boolean zI7 = i0Var2.i(rVar) | i0Var2.e(i7);
                Object objU10 = i0Var2.U();
                if (zI7 || objU10 == w0Var) {
                    objU10 = new androidx.compose.foundation.lazy.b0(rVar, i7, 3);
                    i0Var2.t0(objU10);
                }
                i0 i0Var3 = i0Var2;
                androidx.compose.ui.viewinterop.g.a((Function1) objU10, qVar, null, i0Var3, (i8 >> 12) & 112, 4);
                i0Var = i0Var3;
            }
            y1VarW.f6839d = function2;
        }
        g1Var2 = g1Var;
        i0 i0Var4 = i0Var2;
        i0Var4.c0();
        i0Var = i0Var4;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i12 = 1;
            final g1 g1Var3 = g1Var2;
            function2 = new Function2() { // from class: com.swiggy.android.dw.renderer.compose.view.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    switch (i12) {
                        case 0:
                            ((Integer) obj3).intValue();
                            a.f(hVar, g1Var3, oVar, i2, i3, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i4 | 1));
                            break;
                        default:
                            ((Integer) obj3).intValue();
                            a.f(hVar, g1Var3, oVar, i2, i3, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i4 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final b1 g(b1 b1Var, androidx.compose.runtime.m mVar) {
        long jB;
        b1Var.getClass();
        s0 s0Var = b1Var.f8379a;
        c0 c0Var = b1Var.b;
        if ((s0Var.b & 1095216660480L) == 0) {
            i0 i0Var = (i0) mVar;
            i0Var.j0(-915144909);
            i0Var.s(false);
            jB = s0Var.b;
        } else {
            i0 i0Var2 = (i0) mVar;
            i0Var2.j0(-915206382);
            long j2 = s0Var.b;
            float fS0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).s0();
            com.google.android.gms.dynamite.f.M(j2);
            jB = com.google.android.gms.internal.ads.a.b(fS0, j2, j2 & 1095216660480L);
            i0Var2.s(false);
        }
        long j3 = s0Var.f8639h;
        long jB2 = s0Var.f8639h;
        if (androidx.compose.ui.unit.o.d(j3)) {
            i0 i0Var3 = (i0) mVar;
            i0Var3.j0(-915074291);
            float fS1 = ((androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h)).s0();
            com.google.android.gms.dynamite.f.M(jB2);
            jB2 = com.google.android.gms.internal.ads.a.b(fS1, jB2, jB2 & 1095216660480L);
            i0Var3.s(false);
        } else {
            i0 i0Var4 = (i0) mVar;
            i0Var4.j0(-915007858);
            i0Var4.s(false);
        }
        long j4 = c0Var.f8385c;
        long jB3 = c0Var.f8385c;
        if ((j4 & 1095216660480L) == 0) {
            i0 i0Var5 = (i0) mVar;
            i0Var5.j0(-914868079);
            i0Var5.s(false);
        } else {
            i0 i0Var6 = (i0) mVar;
            i0Var6.j0(-914931536);
            float fS2 = ((androidx.compose.ui.unit.d) i0Var6.k(i1.f8066h)).s0();
            com.google.android.gms.dynamite.f.M(jB3);
            jB3 = com.google.android.gms.internal.ads.a.b(fS2, jB3, 1095216660480L & jB3);
            i0Var6.s(false);
        }
        return b1.b(b1Var, 0L, jB, null, null, jB2, 0, jB3, null, new androidx.compose.ui.text.style.i(androidx.compose.ui.text.style.f.f8652d, 0, 0), 15597437);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    public static final b1 h(b1 b1Var, com.swiggy.android.dw.renderer.compose.theme.typography.a aVar) {
        long j2;
        long jF0;
        if (aVar == null) {
            return b1Var;
        }
        float f2 = aVar.f25528f;
        float f3 = (aVar.f25526d - aVar.b) + aVar.f25527e;
        float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            jF0 = b1Var.f8379a.f8639h;
        } else {
            s0 s0Var = b1Var.f8379a;
            if (androidx.compose.ui.unit.o.d(s0Var.f8639h)) {
                long j3 = s0Var.b;
                long j4 = s0Var.b;
                if (androidx.compose.ui.unit.o.d(j3) && androidx.compose.ui.unit.o.c(j4) != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fC = androidx.compose.ui.unit.o.c(s0Var.f8639h) / androidx.compose.ui.unit.o.c(j4);
                } else if (!androidx.compose.ui.unit.o.d(s0Var.f8639h)) {
                    j2 = s0Var.f8639h;
                    if ((j2 & 1095216660480L) != 0) {
                        fC = androidx.compose.ui.unit.o.c(j2);
                    }
                }
            } else if (!androidx.compose.ui.unit.o.d(s0Var.f8639h)) {
                j2 = s0Var.f8639h;
                if ((j2 & 1095216660480L) != 0) {
                    fC = androidx.compose.ui.unit.o.c(j2);
                }
            }
            jF0 = com.google.android.gms.dynamite.f.F0(8589934592L, fC + f2);
        }
        long jF1 = b1Var.f8379a.b;
        if ((jF1 & 1095216660480L) != 0) {
            jF1 = com.google.android.gms.dynamite.f.F0(4294967296L, androidx.compose.ui.unit.o.c(jF1) + aVar.f25529g);
        }
        long jF2 = b1Var.b.f8385c;
        if ((1095216660480L & jF2) != 0) {
            jF2 = com.google.android.gms.dynamite.f.F0(4294967296L, androidx.compose.ui.unit.o.c(jF2) + f3);
        }
        return b1.b(b1Var, 0L, jF1, null, null, jF0, 0, jF2, null, null, 16646013);
    }
}
