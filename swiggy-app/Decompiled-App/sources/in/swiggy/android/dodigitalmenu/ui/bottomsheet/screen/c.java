package in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen;

import androidx.compose.animation.core.d1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.j0;
import androidx.compose.material.t2;
import androidx.compose.material.v3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.j;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.b0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:101:0x0387  */
    /* JADX WARN: Code duplicated, block: B:106:0x03af  */
    /* JADX WARN: Code duplicated, block: B:109:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:114:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:118:0x03fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x0407  */
    /* JADX WARN: Code duplicated, block: B:124:0x0435 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x0437  */
    /* JADX WARN: Code duplicated, block: B:128:0x0455  */
    /* JADX WARN: Code duplicated, block: B:130:0x0461  */
    /* JADX WARN: Code duplicated, block: B:138:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:141:0x0522  */
    /* JADX WARN: Code duplicated, block: B:142:0x0526  */
    /* JADX WARN: Code duplicated, block: B:147:0x0547  */
    /* JADX WARN: Code duplicated, block: B:152:0x0563  */
    /* JADX WARN: Code duplicated, block: B:157:0x057f  */
    /* JADX WARN: Code duplicated, block: B:160:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:161:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:165:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:168:0x060e  */
    /* JADX WARN: Code duplicated, block: B:170:0x063e  */
    /* JADX WARN: Code duplicated, block: B:173:0x064e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0682  */
    /* JADX WARN: Code duplicated, block: B:176:0x0686  */
    /* JADX WARN: Code duplicated, block: B:181:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:184:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:194:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x03da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:? A[LOOP:3: B:107:0x03b3->B:196:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0211  */
    /* JADX WARN: Code duplicated, block: B:70:0x0215  */
    /* JADX WARN: Code duplicated, block: B:75:0x0230  */
    /* JADX WARN: Code duplicated, block: B:78:0x0262  */
    /* JADX WARN: Code duplicated, block: B:79:0x0266  */
    /* JADX WARN: Code duplicated, block: B:84:0x0281  */
    /* JADX WARN: Code duplicated, block: B:87:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:89:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0359  */
    /* JADX WARN: Code duplicated, block: B:93:0x035d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0378  */
    public static final void a(in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar, boolean z, m mVar, int i2) {
        in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar2;
        i0 i0Var;
        w0 w0Var;
        g gVar;
        int iJ;
        w0 w0Var2;
        int iJ2;
        float f2;
        j jVar;
        i0 i0Var2;
        int iJ3;
        n nVar;
        int i3;
        i0 i0Var3;
        int i4;
        i0 i0Var4;
        n nVar2;
        n nVar3;
        i0 i0Var5;
        int iJ4;
        Function0 function0;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        boolean z2;
        long jE;
        i0 i0Var6;
        boolean z3;
        boolean z4;
        Object objU;
        i0 i0Var7;
        boolean z5;
        i0 i0Var8;
        boolean z6;
        boolean z7;
        int iJ5;
        List listW0;
        Iterator it;
        boolean z8;
        boolean zE;
        Object objU2;
        final j jVar2;
        int i5;
        int i6;
        List list;
        h1 h1Var;
        boolean zE2;
        Object objU3;
        i0 i0Var9;
        n nVar4;
        String str = aVar.f46105a;
        String str2 = aVar.f46106c;
        boolean z9 = aVar.f46108e;
        g gVar2 = androidx.compose.ui.b.f6879a;
        i0 i0Var10 = (i0) mVar;
        i0Var10.l0(-311172896);
        int i7 = (i2 & 6) == 0 ? i2 | (i0Var10.g(aVar) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i7 |= i0Var10.h(z) ? 32 : 16;
        }
        if (i0Var10.Z(i7 & 1, (i7 & 19) != 18)) {
            int i8 = aVar.b;
            Object objU4 = i0Var10.U();
            w0 w0Var3 = l.f6605a;
            if (objU4 == w0Var3) {
                ArrayList arrayList = new ArrayList(i8);
                for (int i9 = 0; i9 < i8; i9++) {
                    arrayList.add("");
                }
                objU4 = t.p(arrayList);
                i0Var10.t0(objU4);
            }
            h1 h1Var2 = (h1) objU4;
            Object objU5 = i0Var10.U();
            if (objU5 == w0Var3) {
                objU5 = t.p(Boolean.FALSE);
                i0Var10.t0(objU5);
            }
            h1 h1Var3 = (h1) objU5;
            Object objU6 = i0Var10.U();
            Object obj = objU6;
            if (objU6 == w0Var3) {
                ArrayList arrayList2 = new ArrayList(i8);
                for (int i10 = 0; i10 < i8; i10++) {
                    arrayList2.add(new r());
                }
                i0Var10.t0(arrayList2);
                obj = arrayList2;
            }
            List list2 = (List) obj;
            j jVar3 = (j) i0Var10.k(i1.f8067i);
            f2 f2Var = (f2) i0Var10.k(i1.q);
            String strB0 = CollectionsKt.b0((List) h1Var2.getValue(), "", null, null, null, 62);
            int i11 = i7;
            Unit unit = Unit.f87273a;
            boolean zI = i0Var10.i(list2) | i0Var10.g(f2Var);
            Object objU7 = i0Var10.U();
            if (zI || objU7 == w0Var3) {
                objU7 = new EnterPinScreenKt$EnterPinScreen$1$1(list2, f2Var, null);
                i0Var10.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var10, unit, (Function2) objU7);
            int i12 = i11 & 14;
            boolean zE3 = (i12 == 4) | i0Var10.e(i8) | i0Var10.i(list2);
            Object objU8 = i0Var10.U();
            if (zE3 || objU8 == w0Var3) {
                w0Var = w0Var3;
                objU8 = new EnterPinScreenKt$EnterPinScreen$2$1(aVar, i8, list2, h1Var2, h1Var3, null);
                i0Var10.t0(objU8);
            } else {
                w0Var = w0Var3;
            }
            androidx.compose.runtime.j.g(i0Var10, str2, (Function2) objU8);
            boolean zG = i0Var10.g(strB0);
            Object objU9 = i0Var10.U();
            if (zG || objU9 == w0Var) {
                objU9 = new EnterPinScreenKt$EnterPinScreen$3$1(h1Var3, strB0, null);
                i0Var10.t0(objU9);
            }
            androidx.compose.runtime.j.g(i0Var10, strB0, (Function2) objU9);
            i0Var10.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var10.k(z2Var);
            i0Var10.s(false);
            long jS0 = wVar.S0();
            n nVar5 = n.b;
            h1 h1Var4 = h1Var2;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarI = androidx.compose.foundation.layout.z2.i(p.d(nVar5, jS0, u0Var));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iJ6 = t.j(i0Var10);
            k kVarM = i0Var10.m();
            q qVarD = androidx.compose.ui.j.d(i0Var10, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = f.b;
            i0Var10.n0();
            if (i0Var10.S) {
                i0Var10.l(function1);
            } else {
                i0Var10.w0();
            }
            Function2 function6 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var10, z0VarD, function6);
            Function2 function7 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var10, kVarM, function7);
            Function2 function8 = f.f7800j;
            if (i0Var10.S) {
                gVar = gVar2;
            } else {
                gVar = gVar2;
                if (!Intrinsics.e(i0Var10.U(), Integer.valueOf(iJ6))) {
                }
                Function2 function9 = f.f7794d;
                androidx.compose.runtime.j.r(i0Var10, qVarD, function9);
                q qVarO = androidx.compose.foundation.layout.k.o(n2.g(n2.e(nVar5, 1.0f), 355.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 10.0f, 2);
                i0Var10.j0(468356887);
                w wVar2 = (w) i0Var10.k(z2Var);
                i0Var10.s(false);
                q qVarD2 = p.d(qVarO, wVar2.S0(), u0Var);
                e eVar = androidx.compose.ui.b.f6890m;
                d dVar = androidx.compose.foundation.layout.k.f3587c;
                a0 a0VarA = z.a(dVar, eVar, i0Var10, 0);
                iJ = t.j(i0Var10);
                k kVarM2 = i0Var10.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var10, qVarD2);
                i0Var10.n0();
                w0Var2 = w0Var;
                if (i0Var10.S) {
                    i0Var10.l(function1);
                } else {
                    i0Var10.w0();
                }
                androidx.compose.runtime.j.r(i0Var10, a0VarA, function6);
                androidx.compose.runtime.j.r(i0Var10, kVarM2, function7);
                if (i0Var10.S || !Intrinsics.e(i0Var10.U(), Integer.valueOf(iJ))) {
                    defpackage.w.A(iJ, i0Var10, iJ, function8);
                }
                androidx.compose.runtime.j.r(i0Var10, qVarD3, function9);
                q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 34.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                a0 a0VarA2 = z.a(dVar, eVar, i0Var10, 0);
                iJ2 = t.j(i0Var10);
                k kVarM3 = i0Var10.m();
                q qVarD4 = androidx.compose.ui.j.d(i0Var10, qVarO2);
                i0Var10.n0();
                if (i0Var10.S) {
                    i0Var10.l(function1);
                } else {
                    i0Var10.w0();
                }
                androidx.compose.runtime.j.r(i0Var10, a0VarA2, function6);
                androidx.compose.runtime.j.r(i0Var10, kVarM3, function7);
                if (i0Var10.S || !Intrinsics.e(i0Var10.U(), Integer.valueOf(iJ2))) {
                    defpackage.w.A(iJ2, i0Var10, iJ2, function8);
                }
                androidx.compose.runtime.j.r(i0Var10, qVarD4, function9);
                String str3 = "Get table PIN from " + str;
                TextStyleV2 textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                q qVarE = n2.e(nVar5, 1.0f);
                if (z) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    f2 = 30.0f;
                }
                jVar = jVar3;
                x.g(str3, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 34.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, null, null, i0Var10, 432, 0, 8144);
                n1.a(i0Var10, n2.g(nVar5, 8.0f));
                x.g("Table PIN is present on top of " + str + "'s menu page", TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, null, null, i0Var10, 432, 0, 8152);
                i0Var2 = i0Var10;
                q qVarL = h.l(nVar5, 58.0f, i0Var2, nVar5, 1.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
                iJ3 = t.j(i0Var2);
                k kVarM4 = i0Var2.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarL);
                i0Var2.n0();
                nVar = nVar5;
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function6);
                androidx.compose.runtime.j.r(i0Var2, kVarM4, function7);
                if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ3))) {
                    defpackage.w.A(iJ3, i0Var2, iJ3, function8);
                }
                androidx.compose.runtime.j.r(i0Var2, qVarD5, function9);
                i0Var2.j0(1736537769);
                i3 = 0;
                i0Var3 = i0Var2;
                while (i3 < i8) {
                    String str4 = (String) ((List) h1Var4.getValue()).get(i3);
                    listW0 = CollectionsKt.w0((List) h1Var4.getValue(), i3);
                    if ((listW0 instanceof Collection) || !listW0.isEmpty()) {
                        it = listW0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z8 = ((CharSequence) ((List) h1Var4.getValue()).get(i3)).length() == 0;
                            } else if (((String) it.next()).length() > 0) {
                            }
                        }
                    } else if (((CharSequence) ((List) h1Var4.getValue()).get(i3)).length() == 0) {
                    }
                    r rVar = (r) list2.get(i3);
                    zE = i0Var3.e(i3) | i0Var3.e(i8) | i0Var3.i(list2) | i0Var3.i(jVar);
                    objU2 = i0Var3.U();
                    w0 w0Var4 = w0Var2;
                    if (!zE || objU2 == w0Var4) {
                        jVar2 = jVar;
                        final int i13 = i8;
                        final List list3 = list2;
                        final int i14 = i3;
                        final h1 h1Var5 = h1Var4;
                        objU2 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                String str5 = (String) obj2;
                                str5.getClass();
                                int length = str5.length();
                                int i15 = i14;
                                h1 h1Var6 = h1Var5;
                                if (length == 1 && Character.isDigit(str5.charAt(0))) {
                                    ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var6.getValue());
                                    arrayListG0.set(i15, str5);
                                    h1Var6.setValue(arrayListG0);
                                    if (i15 < i13 - 1) {
                                        r.a((r) list3.get(i15 + 1));
                                    } else {
                                        ((androidx.compose.ui.focus.m) jVar2).c(false);
                                    }
                                } else if (str5.length() == 0) {
                                    ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var6.getValue());
                                    arrayListG1.set(i15, "");
                                    h1Var6.setValue(arrayListG1);
                                }
                                return Unit.f87273a;
                            }
                        };
                        i5 = i14;
                        i6 = i13;
                        list = list3;
                        h1Var = h1Var5;
                        i0Var3.t0(objU2);
                    } else {
                        jVar2 = jVar;
                        i6 = i8;
                        list = list2;
                        i5 = i3;
                        h1Var = h1Var4;
                    }
                    Function1 function10 = (Function1) objU2;
                    zE2 = i0Var3.e(i5) | i0Var3.i(list);
                    objU3 = i0Var3.U();
                    if (zE2 || objU3 == w0Var4) {
                        objU3 = new com.moengage.pushbase.internal.r(i5, list, h1Var);
                        i0Var3.t0(objU3);
                    }
                    h1Var4 = h1Var;
                    i0Var9 = i0Var3;
                    nVar4 = nVar;
                    b(str4, z8, rVar, function10, (Function0) objU3, i0Var9, 0);
                    if (i5 < i6 - 1) {
                        x0.t(i0Var9, -1564998424, nVar4, 32.0f, i0Var9);
                    } else {
                        i0Var9.j0(-1572885816);
                    }
                    i0Var9.s(false);
                    i8 = i6;
                    w0Var2 = w0Var4;
                    nVar = nVar4;
                    list2 = list;
                    i0Var3 = i0Var9;
                    i3 = i5 + 1;
                    jVar = jVar2;
                }
                aVar2 = aVar;
                i4 = i8;
                i0Var4 = i0Var3;
                nVar2 = nVar;
                w0 w0Var5 = w0Var2;
                i0Var4.s(false);
                i0Var4.s(true);
                n1.a(i0Var4, n2.g(nVar2, 28.0f));
                if (str2 == null && ((Boolean) h1Var3.getValue()).booleanValue()) {
                    i0Var4.j0(-531378314);
                    nVar3 = nVar2;
                    x.g(aVar2.f46106c, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_NEGATIVE, n2.w(n2.e(nVar2, 1.0f), null, 3), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var4, 3504, 0, 8144);
                    i0Var5 = i0Var4;
                } else {
                    nVar3 = nVar2;
                    i0 i0Var11 = i0Var4;
                    i0Var11.j0(-539567212);
                    i0Var5 = i0Var11;
                }
                i0Var5.s(false);
                i0Var5.s(true);
                n1.a(i0Var5, new r1(1.0f, true));
                q qVarG = n2.g(n2.e(nVar3, 1.0f), 44.0f);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                iJ4 = t.j(i0Var5);
                k kVarM5 = i0Var5.m();
                q qVarD6 = androidx.compose.ui.j.d(i0Var5, qVarG);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = f.b;
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function0);
                } else {
                    i0Var5.w0();
                }
                function2 = f.f7797g;
                androidx.compose.runtime.j.r(i0Var5, z0VarD2, function2);
                function3 = f.f7796f;
                androidx.compose.runtime.j.r(i0Var5, kVarM5, function3);
                function4 = f.f7800j;
                if (i0Var5.S || !Intrinsics.e(i0Var5.U(), Integer.valueOf(iJ4))) {
                    defpackage.w.A(iJ4, i0Var5, iJ4, function4);
                }
                function5 = f.f7794d;
                androidx.compose.runtime.j.r(i0Var5, qVarD6, function5);
                q qVarG2 = n2.g(n2.e(nVar3, 1.0f), 44.0f);
                if (strB0.length() == i4 || z9) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                c2 c2Var = androidx.compose.material.t.f5979a;
                if (strB0.length() == i4 || z9) {
                    i0Var5.j0(912127167);
                    jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_BACKGROUND_DISABLED, i0Var5);
                    i0Var5.s(false);
                } else {
                    i0Var5.j0(912032555);
                    jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_PRIMARY, i0Var5);
                    i0Var5.s(false);
                }
                i0Var6 = i0Var5;
                j0 j0VarA = androidx.compose.material.t.a(jE, 0L, androidx.compose.ui.text.android.k.e(TextColor.COLOR_BACKGROUND_DISABLED, i0Var5), 0L, i0Var6, 0, 10);
                i0Var6.j0(1043118094);
                d0 d0Var = (d0) i0Var6.k(e0.f44707a);
                i0Var6.s(false);
                d0Var.getClass();
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
                boolean zG2 = i0Var6.g(strB0) | i0Var6.e(i4);
                if (i12 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | zG2;
                objU = i0Var6.U();
                if (z4 || objU == w0Var5) {
                    objU = new com.moengage.pushbase.internal.r(strB0, i4, aVar2, 8);
                    i0Var6.t0(objU);
                }
                androidx.compose.material.l.a((Function0) objU, qVarG2, z2, null, fVarB, j0VarA, null, androidx.compose.runtime.internal.g.d(1183605934, new b(aVar2, strB0, i4, 0), i0Var6), i0Var6, 805306416, 344);
                i0Var7 = i0Var6;
                if (z9) {
                    i0Var7.j0(913018665);
                    q qVarA = androidx.compose.foundation.layout.w.f3660a.a(n2.o(nVar3, 24.0f), androidx.compose.ui.b.f6882e);
                    int i15 = androidx.compose.ui.graphics.a0.f7016l;
                    t2.a(qVarA, androidx.compose.ui.graphics.a0.f7009e, 4.0f, 0L, 0, i0Var7, 432, 24);
                    i0Var8 = i0Var7;
                    z5 = false;
                } else {
                    z5 = false;
                    i0Var7.j0(902617700);
                    i0Var8 = i0Var7;
                }
                i0Var8.s(z5);
                i0Var8.s(true);
                i0Var8.s(true);
                if (z) {
                    z6 = true;
                    z7 = false;
                    i0Var8.j0(-1127778872);
                } else {
                    i0Var8.j0(-1116998095);
                    q qVarO3 = androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                    i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var8, 6);
                    iJ5 = t.j(i0Var8);
                    k kVarM6 = i0Var8.m();
                    q qVarD7 = androidx.compose.ui.j.d(i0Var8, qVarO3);
                    i0Var8.n0();
                    if (i0Var8.S) {
                        i0Var8.l(function0);
                    } else {
                        i0Var8.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var8, i2VarA2, function2);
                    androidx.compose.runtime.j.r(i0Var8, kVarM6, function3);
                    if (i0Var8.S || !Intrinsics.e(i0Var8.U(), Integer.valueOf(iJ5))) {
                        defpackage.w.A(iJ5, i0Var8, iJ5, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var8, qVarD7, function5);
                    z7 = false;
                    com.facebook.appevents.ml.g.a(0, i0Var8, null, aVar2.f46110g);
                    z6 = true;
                    i0Var8.s(true);
                }
                i0Var8.s(z7);
                i0Var8.s(z6);
                i0Var = i0Var8;
            }
            defpackage.w.A(iJ6, i0Var10, iJ6, function8);
            Function2 function11 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var10, qVarD, function11);
            q qVarO4 = androidx.compose.foundation.layout.k.o(n2.g(n2.e(nVar5, 1.0f), 355.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 10.0f, 2);
            i0Var10.j0(468356887);
            w wVar3 = (w) i0Var10.k(z2Var);
            i0Var10.s(false);
            q qVarD8 = p.d(qVarO4, wVar3.S0(), u0Var);
            e eVar2 = androidx.compose.ui.b.f6890m;
            d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA3 = z.a(dVar2, eVar2, i0Var10, 0);
            iJ = t.j(i0Var10);
            k kVarM7 = i0Var10.m();
            q qVarD9 = androidx.compose.ui.j.d(i0Var10, qVarD8);
            i0Var10.n0();
            w0Var2 = w0Var;
            if (i0Var10.S) {
                i0Var10.l(function1);
            } else {
                i0Var10.w0();
            }
            androidx.compose.runtime.j.r(i0Var10, a0VarA3, function6);
            androidx.compose.runtime.j.r(i0Var10, kVarM7, function7);
            if (i0Var10.S) {
                defpackage.w.A(iJ, i0Var10, iJ, function8);
            } else {
                defpackage.w.A(iJ, i0Var10, iJ, function8);
            }
            androidx.compose.runtime.j.r(i0Var10, qVarD9, function11);
            q qVarO5 = androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 34.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA4 = z.a(dVar2, eVar2, i0Var10, 0);
            iJ2 = t.j(i0Var10);
            k kVarM8 = i0Var10.m();
            q qVarD10 = androidx.compose.ui.j.d(i0Var10, qVarO5);
            i0Var10.n0();
            if (i0Var10.S) {
                i0Var10.l(function1);
            } else {
                i0Var10.w0();
            }
            androidx.compose.runtime.j.r(i0Var10, a0VarA4, function6);
            androidx.compose.runtime.j.r(i0Var10, kVarM8, function7);
            if (i0Var10.S) {
                defpackage.w.A(iJ2, i0Var10, iJ2, function8);
            } else {
                defpackage.w.A(iJ2, i0Var10, iJ2, function8);
            }
            androidx.compose.runtime.j.r(i0Var10, qVarD10, function11);
            String str5 = "Get table PIN from " + str;
            TextStyleV2 textStyleV3 = TextStyleV2.HEADER2_NEUTRAL_BOLD;
            TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            q qVarE2 = n2.e(nVar5, 1.0f);
            if (z) {
                f2 = 30.0f;
            } else {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            jVar = jVar3;
            x.g(str5, textStyleV3, textColor2, androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 34.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, null, null, i0Var10, 432, 0, 8144);
            n1.a(i0Var10, n2.g(nVar5, 8.0f));
            x.g("Table PIN is present on top of " + str + "'s menu page", TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, null, null, i0Var10, 432, 0, 8152);
            i0Var2 = i0Var10;
            q qVarL2 = h.l(nVar5, 58.0f, i0Var2, nVar5, 1.0f);
            i2 i2VarA3 = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
            iJ3 = t.j(i0Var2);
            k kVarM9 = i0Var2.m();
            q qVarD11 = androidx.compose.ui.j.d(i0Var2, qVarL2);
            i0Var2.n0();
            nVar = nVar5;
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA3, function6);
            androidx.compose.runtime.j.r(i0Var2, kVarM9, function7);
            if (i0Var2.S) {
                defpackage.w.A(iJ3, i0Var2, iJ3, function8);
            } else {
                defpackage.w.A(iJ3, i0Var2, iJ3, function8);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD11, function11);
            i0Var2.j0(1736537769);
            i3 = 0;
            i0Var3 = i0Var2;
            while (i3 < i8) {
                String str6 = (String) ((List) h1Var4.getValue()).get(i3);
                listW0 = CollectionsKt.w0((List) h1Var4.getValue(), i3);
                if (listW0 instanceof Collection) {
                    it = listW0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            if (((CharSequence) ((List) h1Var4.getValue()).get(i3)).length() == 0) {
                            }
                            r rVar2 = (r) list2.get(i3);
                            zE = i0Var3.e(i3) | i0Var3.e(i8) | i0Var3.i(list2) | i0Var3.i(jVar);
                            objU2 = i0Var3.U();
                            w0 w0Var6 = w0Var2;
                            if (zE) {
                                jVar2 = jVar;
                                final int i16 = i8;
                                final List list4 = list2;
                                final int i17 = i3;
                                final h1 h1Var6 = h1Var4;
                                objU2 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        String str7 = (String) obj2;
                                        str7.getClass();
                                        int length = str7.length();
                                        int i18 = i17;
                                        h1 h1Var7 = h1Var6;
                                        if (length == 1 && Character.isDigit(str7.charAt(0))) {
                                            ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var7.getValue());
                                            arrayListG0.set(i18, str7);
                                            h1Var7.setValue(arrayListG0);
                                            if (i18 < i16 - 1) {
                                                r.a((r) list4.get(i18 + 1));
                                            } else {
                                                ((androidx.compose.ui.focus.m) jVar2).c(false);
                                            }
                                        } else if (str7.length() == 0) {
                                            ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var7.getValue());
                                            arrayListG1.set(i18, "");
                                            h1Var7.setValue(arrayListG1);
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i5 = i17;
                                i6 = i16;
                                list = list4;
                                h1Var = h1Var6;
                                i0Var3.t0(objU2);
                            } else {
                                jVar2 = jVar;
                                final int i18 = i8;
                                final List list5 = list2;
                                final int i19 = i3;
                                final h1 h1Var7 = h1Var4;
                                objU2 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        String str7 = (String) obj2;
                                        str7.getClass();
                                        int length = str7.length();
                                        int i110 = i19;
                                        h1 h1Var8 = h1Var7;
                                        if (length == 1 && Character.isDigit(str7.charAt(0))) {
                                            ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var8.getValue());
                                            arrayListG0.set(i110, str7);
                                            h1Var8.setValue(arrayListG0);
                                            if (i110 < i18 - 1) {
                                                r.a((r) list5.get(i110 + 1));
                                            } else {
                                                ((androidx.compose.ui.focus.m) jVar2).c(false);
                                            }
                                        } else if (str7.length() == 0) {
                                            ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var8.getValue());
                                            arrayListG1.set(i110, "");
                                            h1Var8.setValue(arrayListG1);
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i5 = i19;
                                i6 = i18;
                                list = list5;
                                h1Var = h1Var7;
                                i0Var3.t0(objU2);
                            }
                            Function1 function12 = (Function1) objU2;
                            zE2 = i0Var3.e(i5) | i0Var3.i(list);
                            objU3 = i0Var3.U();
                            if (zE2) {
                                objU3 = new com.moengage.pushbase.internal.r(i5, list, h1Var);
                                i0Var3.t0(objU3);
                            } else {
                                objU3 = new com.moengage.pushbase.internal.r(i5, list, h1Var);
                                i0Var3.t0(objU3);
                            }
                            h1Var4 = h1Var;
                            i0Var9 = i0Var3;
                            nVar4 = nVar;
                            b(str6, z8, rVar2, function12, (Function0) objU3, i0Var9, 0);
                            if (i5 < i6 - 1) {
                                x0.t(i0Var9, -1564998424, nVar4, 32.0f, i0Var9);
                            } else {
                                i0Var9.j0(-1572885816);
                            }
                            i0Var9.s(false);
                            i8 = i6;
                            w0Var2 = w0Var6;
                            nVar = nVar4;
                            list2 = list;
                            i0Var3 = i0Var9;
                            i3 = i5 + 1;
                            jVar = jVar2;
                        } else if (((String) it.next()).length() > 0) {
                        }
                    }
                } else {
                    it = listW0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            if (((CharSequence) ((List) h1Var4.getValue()).get(i3)).length() == 0) {
                            }
                            r rVar3 = (r) list2.get(i3);
                            zE = i0Var3.e(i3) | i0Var3.e(i8) | i0Var3.i(list2) | i0Var3.i(jVar);
                            objU2 = i0Var3.U();
                            w0 w0Var7 = w0Var2;
                            if (zE) {
                                jVar2 = jVar;
                                final int i110 = i8;
                                final List list6 = list2;
                                final int i111 = i3;
                                final h1 h1Var8 = h1Var4;
                                objU2 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        String str7 = (String) obj2;
                                        str7.getClass();
                                        int length = str7.length();
                                        int i112 = i111;
                                        h1 h1Var9 = h1Var8;
                                        if (length == 1 && Character.isDigit(str7.charAt(0))) {
                                            ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var9.getValue());
                                            arrayListG0.set(i112, str7);
                                            h1Var9.setValue(arrayListG0);
                                            if (i112 < i110 - 1) {
                                                r.a((r) list6.get(i112 + 1));
                                            } else {
                                                ((androidx.compose.ui.focus.m) jVar2).c(false);
                                            }
                                        } else if (str7.length() == 0) {
                                            ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var9.getValue());
                                            arrayListG1.set(i112, "");
                                            h1Var9.setValue(arrayListG1);
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i5 = i111;
                                i6 = i110;
                                list = list6;
                                h1Var = h1Var8;
                                i0Var3.t0(objU2);
                            } else {
                                jVar2 = jVar;
                                final int i112 = i8;
                                final List list7 = list2;
                                final int i113 = i3;
                                final h1 h1Var9 = h1Var4;
                                objU2 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        String str7 = (String) obj2;
                                        str7.getClass();
                                        int length = str7.length();
                                        int i114 = i113;
                                        h1 h1Var10 = h1Var9;
                                        if (length == 1 && Character.isDigit(str7.charAt(0))) {
                                            ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var10.getValue());
                                            arrayListG0.set(i114, str7);
                                            h1Var10.setValue(arrayListG0);
                                            if (i114 < i112 - 1) {
                                                r.a((r) list7.get(i114 + 1));
                                            } else {
                                                ((androidx.compose.ui.focus.m) jVar2).c(false);
                                            }
                                        } else if (str7.length() == 0) {
                                            ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var10.getValue());
                                            arrayListG1.set(i114, "");
                                            h1Var10.setValue(arrayListG1);
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i5 = i113;
                                i6 = i112;
                                list = list7;
                                h1Var = h1Var9;
                                i0Var3.t0(objU2);
                            }
                            Function1 function13 = (Function1) objU2;
                            zE2 = i0Var3.e(i5) | i0Var3.i(list);
                            objU3 = i0Var3.U();
                            if (zE2) {
                                objU3 = new com.moengage.pushbase.internal.r(i5, list, h1Var);
                                i0Var3.t0(objU3);
                            } else {
                                objU3 = new com.moengage.pushbase.internal.r(i5, list, h1Var);
                                i0Var3.t0(objU3);
                            }
                            h1Var4 = h1Var;
                            i0Var9 = i0Var3;
                            nVar4 = nVar;
                            b(str6, z8, rVar3, function13, (Function0) objU3, i0Var9, 0);
                            if (i5 < i6 - 1) {
                                x0.t(i0Var9, -1564998424, nVar4, 32.0f, i0Var9);
                            } else {
                                i0Var9.j0(-1572885816);
                            }
                            i0Var9.s(false);
                            i8 = i6;
                            w0Var2 = w0Var7;
                            nVar = nVar4;
                            list2 = list;
                            i0Var3 = i0Var9;
                            i3 = i5 + 1;
                            jVar = jVar2;
                        } else if (((String) it.next()).length() > 0) {
                        }
                    }
                }
                r rVar4 = (r) list2.get(i3);
                zE = i0Var3.e(i3) | i0Var3.e(i8) | i0Var3.i(list2) | i0Var3.i(jVar);
                objU2 = i0Var3.U();
                w0 w0Var8 = w0Var2;
                if (zE) {
                    jVar2 = jVar;
                    final int i114 = i8;
                    final List list8 = list2;
                    final int i115 = i3;
                    final h1 h1Var10 = h1Var4;
                    objU2 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            String str7 = (String) obj2;
                            str7.getClass();
                            int length = str7.length();
                            int i116 = i115;
                            h1 h1Var11 = h1Var10;
                            if (length == 1 && Character.isDigit(str7.charAt(0))) {
                                ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var11.getValue());
                                arrayListG0.set(i116, str7);
                                h1Var11.setValue(arrayListG0);
                                if (i116 < i114 - 1) {
                                    r.a((r) list8.get(i116 + 1));
                                } else {
                                    ((androidx.compose.ui.focus.m) jVar2).c(false);
                                }
                            } else if (str7.length() == 0) {
                                ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var11.getValue());
                                arrayListG1.set(i116, "");
                                h1Var11.setValue(arrayListG1);
                            }
                            return Unit.f87273a;
                        }
                    };
                    i5 = i115;
                    i6 = i114;
                    list = list8;
                    h1Var = h1Var10;
                    i0Var3.t0(objU2);
                } else {
                    jVar2 = jVar;
                    final int i116 = i8;
                    final List list9 = list2;
                    final int i117 = i3;
                    final h1 h1Var11 = h1Var4;
                    objU2 = new Function1() { // from class: in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            String str7 = (String) obj2;
                            str7.getClass();
                            int length = str7.length();
                            int i118 = i117;
                            h1 h1Var12 = h1Var11;
                            if (length == 1 && Character.isDigit(str7.charAt(0))) {
                                ArrayList arrayListG0 = CollectionsKt.G0((List) h1Var12.getValue());
                                arrayListG0.set(i118, str7);
                                h1Var12.setValue(arrayListG0);
                                if (i118 < i116 - 1) {
                                    r.a((r) list9.get(i118 + 1));
                                } else {
                                    ((androidx.compose.ui.focus.m) jVar2).c(false);
                                }
                            } else if (str7.length() == 0) {
                                ArrayList arrayListG1 = CollectionsKt.G0((List) h1Var12.getValue());
                                arrayListG1.set(i118, "");
                                h1Var12.setValue(arrayListG1);
                            }
                            return Unit.f87273a;
                        }
                    };
                    i5 = i117;
                    i6 = i116;
                    list = list9;
                    h1Var = h1Var11;
                    i0Var3.t0(objU2);
                }
                Function1 function14 = (Function1) objU2;
                zE2 = i0Var3.e(i5) | i0Var3.i(list);
                objU3 = i0Var3.U();
                if (zE2) {
                    objU3 = new com.moengage.pushbase.internal.r(i5, list, h1Var);
                    i0Var3.t0(objU3);
                } else {
                    objU3 = new com.moengage.pushbase.internal.r(i5, list, h1Var);
                    i0Var3.t0(objU3);
                }
                h1Var4 = h1Var;
                i0Var9 = i0Var3;
                nVar4 = nVar;
                b(str6, z8, rVar4, function14, (Function0) objU3, i0Var9, 0);
                if (i5 < i6 - 1) {
                    x0.t(i0Var9, -1564998424, nVar4, 32.0f, i0Var9);
                } else {
                    i0Var9.j0(-1572885816);
                }
                i0Var9.s(false);
                i8 = i6;
                w0Var2 = w0Var8;
                nVar = nVar4;
                list2 = list;
                i0Var3 = i0Var9;
                i3 = i5 + 1;
                jVar = jVar2;
            }
            aVar2 = aVar;
            i4 = i8;
            i0Var4 = i0Var3;
            nVar2 = nVar;
            w0 w0Var9 = w0Var2;
            i0Var4.s(false);
            i0Var4.s(true);
            n1.a(i0Var4, n2.g(nVar2, 28.0f));
            if (str2 == null) {
                nVar3 = nVar2;
                i0 i0Var12 = i0Var4;
                i0Var12.j0(-539567212);
                i0Var5 = i0Var12;
            } else {
                nVar3 = nVar2;
                i0 i0Var13 = i0Var4;
                i0Var13.j0(-539567212);
                i0Var5 = i0Var13;
            }
            i0Var5.s(false);
            i0Var5.s(true);
            n1.a(i0Var5, new r1(1.0f, true));
            q qVarG3 = n2.g(n2.e(nVar3, 1.0f), 44.0f);
            z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
            iJ4 = t.j(i0Var5);
            k kVarM10 = i0Var5.m();
            q qVarD12 = androidx.compose.ui.j.d(i0Var5, qVarG3);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            function2 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, z0VarD3, function2);
            function3 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM10, function3);
            function4 = f.f7800j;
            if (i0Var5.S) {
                defpackage.w.A(iJ4, i0Var5, iJ4, function4);
            } else {
                defpackage.w.A(iJ4, i0Var5, iJ4, function4);
            }
            function5 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD12, function5);
            q qVarG4 = n2.g(n2.e(nVar3, 1.0f), 44.0f);
            if (strB0.length() == i4) {
                z2 = false;
            } else {
                z2 = false;
            }
            c2 c2Var2 = androidx.compose.material.t.f5979a;
            if (strB0.length() == i4) {
                i0Var5.j0(912127167);
                jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_BACKGROUND_DISABLED, i0Var5);
                i0Var5.s(false);
            } else {
                i0Var5.j0(912127167);
                jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_BACKGROUND_DISABLED, i0Var5);
                i0Var5.s(false);
            }
            i0Var6 = i0Var5;
            j0 j0VarA2 = androidx.compose.material.t.a(jE, 0L, androidx.compose.ui.text.android.k.e(TextColor.COLOR_BACKGROUND_DISABLED, i0Var5), 0L, i0Var6, 0, 10);
            i0Var6.j0(1043118094);
            d0 d0Var2 = (d0) i0Var6.k(e0.f44707a);
            i0Var6.s(false);
            d0Var2.getClass();
            androidx.compose.foundation.shape.f fVarB2 = androidx.compose.foundation.shape.g.b(16.0f);
            boolean zG3 = i0Var6.g(strB0) | i0Var6.e(i4);
            if (i12 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | zG3;
            objU = i0Var6.U();
            if (z4) {
                objU = new com.moengage.pushbase.internal.r(strB0, i4, aVar2, 8);
                i0Var6.t0(objU);
            } else {
                objU = new com.moengage.pushbase.internal.r(strB0, i4, aVar2, 8);
                i0Var6.t0(objU);
            }
            androidx.compose.material.l.a((Function0) objU, qVarG4, z2, null, fVarB2, j0VarA2, null, androidx.compose.runtime.internal.g.d(1183605934, new b(aVar2, strB0, i4, 0), i0Var6), i0Var6, 805306416, 344);
            i0Var7 = i0Var6;
            if (z9) {
                i0Var7.j0(913018665);
                q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(n2.o(nVar3, 24.0f), androidx.compose.ui.b.f6882e);
                int i118 = androidx.compose.ui.graphics.a0.f7016l;
                t2.a(qVarA2, androidx.compose.ui.graphics.a0.f7009e, 4.0f, 0L, 0, i0Var7, 432, 24);
                i0Var8 = i0Var7;
                z5 = false;
            } else {
                z5 = false;
                i0Var7.j0(902617700);
                i0Var8 = i0Var7;
            }
            i0Var8.s(z5);
            i0Var8.s(true);
            i0Var8.s(true);
            if (z) {
                i0Var8.j0(-1116998095);
                q qVarO6 = androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA4 = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var8, 6);
                iJ5 = t.j(i0Var8);
                k kVarM11 = i0Var8.m();
                q qVarD13 = androidx.compose.ui.j.d(i0Var8, qVarO6);
                i0Var8.n0();
                if (i0Var8.S) {
                    i0Var8.l(function0);
                } else {
                    i0Var8.w0();
                }
                androidx.compose.runtime.j.r(i0Var8, i2VarA4, function2);
                androidx.compose.runtime.j.r(i0Var8, kVarM11, function3);
                if (i0Var8.S) {
                    defpackage.w.A(iJ5, i0Var8, iJ5, function4);
                } else {
                    defpackage.w.A(iJ5, i0Var8, iJ5, function4);
                }
                androidx.compose.runtime.j.r(i0Var8, qVarD13, function5);
                z7 = false;
                com.facebook.appevents.ml.g.a(0, i0Var8, null, aVar2.f46110g);
                z6 = true;
                i0Var8.s(true);
            } else {
                z6 = true;
                z7 = false;
                i0Var8.j0(-1127778872);
            }
            i0Var8.s(z7);
            i0Var8.s(z6);
            i0Var = i0Var8;
        } else {
            aVar2 = aVar;
            i0Var10.c0();
            i0Var = i0Var10;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.a0(i2, z, aVar2, 2);
        }
    }

    public static final void b(String str, boolean z, r rVar, Function1 function1, Function0 function0, m mVar, int i2) {
        long jE;
        str.getClass();
        rVar.getClass();
        function1.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1641494599);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(rVar) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9347) != 9346)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iJ = t.j(i0Var);
            k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            Function2 function4 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Function2 function5 = f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function5);
            }
            Function2 function6 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarP = n2.p(nVar, 40.0f, 40.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ2 = t.j(i0Var);
            k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarP);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                defpackage.w.A(iJ2, i0Var, iJ2, function5);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.foundation.text.h1 h1Var2 = new androidx.compose.foundation.text.h1(0, 8, 6, 115);
            b1 b1Var = new b1(androidx.compose.ui.graphics.a0.f7014j, com.google.android.gms.dynamite.f.o0(16), androidx.compose.ui.text.font.t.f8456j, null, null, 0L, 0L, null, null, 3, 0L, null, null, 0, 16744440);
            q qVarC = androidx.compose.ui.focus.t.c(n2.o(nVar, 40.0f), rVar);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(4, h1Var);
                i0Var.t0(objU2);
            }
            q qVarB = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU2);
            boolean z2 = (i3 & 57344) == 16384;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new b0(function0, 5);
                i0Var.t0(objU3);
            }
            q qVarA = androidx.compose.ui.input.key.d.a(qVarB, (Function1) objU3);
            boolean z3 = (i3 & 7168) == 2048;
            Object objU4 = i0Var.U();
            if (z3 || objU4 == w0Var) {
                objU4 = new d1(26, function1);
                i0Var.t0(objU4);
            }
            androidx.compose.foundation.text.k.b(str, (Function1) objU4, qVarA, false, false, b1Var, h1Var2, null, true, 1, 0, null, null, null, null, androidx.compose.runtime.internal.g.d(-1046308494, new v3(str, 7), i0Var), i0Var, (i3 & 14) | 907542528, 196608, 31896);
            i0Var = i0Var;
            i0Var.s(true);
            q qVarG = n2.g(n2.s(nVar, 24.0f), 1.0f);
            if (str.length() > 0) {
                i0Var.j0(-449991240);
                jE = androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_DISABLED, i0Var);
                i0Var.s(false);
            } else if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-449988744);
                jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_PRIMARY, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(-449986344);
                jE = androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_DISABLED, i0Var);
                i0Var.s(false);
            }
            androidx.compose.material.l.d(qVarG, jE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 6, 12);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(str, z, rVar, function1, function0, i2, 6);
        }
    }
}
