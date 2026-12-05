package in.swiggy.android.widget.rig.compose;

import android.os.Build;
import android.view.View;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rig.compose.kit.RigBaseMarkerType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.android.widget.rig.compose.kit.s1;
import in.swiggy.android.widget.rig.compose.kit.t1;
import in.swiggy.android.widget.rig.compose.kit.v1;
import in.swiggy.android.widget.rig.compose.kit.w1;
import in.swiggy.android.widget.rig.compose.kit.z1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i1 {
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    public static final void a(z1 z1Var, Function1 function1, androidx.compose.ui.q qVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        in.swiggy.android.widget.compose.kit.k0 k0Var2 = k0Var;
        Function0 function2 = function0;
        z1Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-478554065);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(z1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(k0Var2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            s1 s1Var = z1Var.f77856d;
            t1 t1Var = z1Var.f77857e;
            s1Var.getClass();
            boolean z3 = s1Var.f77805a;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            if (Build.VERSION.SDK_INT >= 28) {
                if (z3) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
            } else if (z3) {
                i4 = 0;
            } else {
                i4 = 2;
            }
            androidx.compose.ui.q qVarD = androidx.compose.ui.draw.n.d(qVar, i4, fVarB, false, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_shadow_ambient_2), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_shadow_spot_2));
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "info_container"), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, z3 ? 28 : 16, 2);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            int i5 = i3;
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.j(n2.e(qVarD, 1.0f), "rig_layout"), fVarB);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarA, 1.0f, wVar.m1(), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.p.n(androidx.compose.foundation.p.d(qVarF, wVar2.Q1(), androidx.compose.ui.graphics.i0.b), false, 3);
            int i6 = i5 & 14;
            boolean z4 = i6 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z4 || objU == w0Var) {
                objU = new h(z1Var, 16);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarN, false, (Function1) objU);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarB);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            in.swiggy.android.widget.rig.compose.kit.f fVar = t1Var.f77813f;
            if (fVar == null) {
                i0Var.j0(1846112742);
                z = false;
            } else {
                z = false;
                i0Var.j0(1846112743);
                c(0, i0Var, fVar.f77691a, fVar.b == RigBaseMarkerType.HIGHLY_RATED);
            }
            i0Var.s(z);
            boolean z5 = (i5 & 112) == 32;
            Object objU2 = i0Var.U();
            if (z5 || objU2 == w0Var) {
                objU2 = new j(5, function1);
                i0Var.t0(objU2);
            }
            h(t1Var, (Function0) objU2, i0Var, 0);
            String str = z1Var.f77858f;
            if (str == null || !z1Var.f77859g) {
                str = null;
            }
            if (str == null) {
                i0Var.j0(1846534218);
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(1846534219);
                i(str, i0Var, 0);
            }
            i0Var.s(z2);
            int i7 = i5 >> 6;
            int i8 = (i7 & 112) | i6;
            k0Var2 = k0Var;
            function2 = function0;
            b(z1Var, k0Var2, function2, i0Var, (i7 & 896) | i8);
            n1.a(i0Var, n2.g(nVar, 20.0f));
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(z1Var, function1, qVar, k0Var2, function2, i2, 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    public static final void b(z1 z1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        int iIntValue;
        y2 y2Var;
        Object rigToingRendererKt$RigToingDishRail$2$1;
        int i3;
        z1 z1Var2 = z1Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(762243103);
        int i4 = (i2 & 6) == 0 ? (i0Var2.g(z1Var2) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(k0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.i(function0) ? 256 : 128;
        }
        int i5 = i4;
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            ListBuilder listBuilder = z1Var2.f77860h;
            String str = z1Var2.f77855c;
            int size = listBuilder.size();
            Integer num = z1Var2.f77861i;
            if (num == null) {
                iIntValue = 0;
            } else {
                int iIntValue2 = num.intValue();
                if (iIntValue2 < 0 || iIntValue2 >= size) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(iIntValue, 0, i0Var2, 2);
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var2.k(androidx.compose.ui.platform.i1.f8067i);
            boolean zG = i0Var2.g(listBuilder);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj = objU;
            if (zG || objU == w0Var) {
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listBuilder, 10));
                int i6 = 0;
                for (Object obj2 : listBuilder) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    v1 v1Var = (v1) obj2;
                    arrayList.add(new j1(i6, v1Var.b, v1Var.f77827a));
                    i6 = i7;
                }
                i0Var2.t0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            boolean zG2 = i0Var2.g(listBuilder);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var) {
                int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(listBuilder, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (Object obj3 : listBuilder) {
                    linkedHashMap.put(((v1) obj3).f77827a, obj3);
                }
                i0Var2.t0(linkedHashMap);
                objU2 = linkedHashMap;
            }
            Map map = (Map) objU2;
            boolean zG3 = i0Var2.g(str) | i0Var2.g(list);
            Object objU3 = i0Var2.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new a1(list);
                i0Var2.t0(objU3);
            }
            a1 a1Var = (a1) objU3;
            y2 y2Var2 = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            Object[] objArr = {d0VarA, list, a1Var, y2Var2};
            boolean zG4 = i0Var2.g(y2Var2) | i0Var2.g(d0VarA) | i0Var2.i(list) | i0Var2.i(a1Var) | i0Var2.i(map);
            Object objU4 = i0Var2.U();
            if (zG4 || objU4 == w0Var) {
                objU4 = new RigToingRendererKt$RigToingDishRail$1$1(y2Var2, d0VarA, list, a1Var, map, null);
                y2Var = y2Var2;
                i0Var2.t0(objU4);
            } else {
                y2Var = y2Var2;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU4, i0Var2);
            Object[] objArr2 = {d0VarA, Integer.valueOf(size), str, y2Var};
            int i8 = i5 & 14;
            boolean zG5 = i0Var2.g(y2Var) | i0Var2.g(d0VarA) | i0Var2.e(size) | (i8 == 4);
            Object objU5 = i0Var2.U();
            if (zG5 || objU5 == w0Var) {
                i3 = size;
                rigToingRendererKt$RigToingDishRail$2$1 = new RigToingRendererKt$RigToingDishRail$2$1(y2Var, d0VarA, i3, z1Var, null);
                z1Var2 = z1Var;
                i0Var2.t0(rigToingRendererKt$RigToingDishRail$2$1);
            } else {
                z1Var2 = z1Var;
                rigToingRendererKt$RigToingDishRail$2$1 = objU5;
                i3 = size;
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) rigToingRendererKt$RigToingDishRail$2$1, i0Var2);
            c2 c2VarC = androidx.compose.foundation.layout.k.c(11.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, new androidx.appcompat.app.c0(false));
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(androidx.compose.ui.n.b, 1.0f), "rig_horizontal_recycler");
            Unit unit = Unit.f87273a;
            boolean zI = i0Var2.i(jVar);
            Object objU6 = i0Var2.U();
            if (zI || objU6 == w0Var) {
                objU6 = new m(jVar, 3);
                i0Var2.t0(objU6);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarJ, unit, (PointerInputEventHandler) objU6);
            boolean zE = i0Var2.e(i3);
            Object objU7 = i0Var2.U();
            if (zE || objU7 == w0Var) {
                objU7 = new in.swiggy.android.cappingsdk.data.dao.b(i3, 15);
                i0Var2.t0(objU7);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU7);
            boolean z = (i8 == 4) | ((i5 & 896) == 256) | ((i5 & 112) == 32);
            Object objU8 = i0Var2.U();
            if (z || objU8 == w0Var) {
                objU8 = new in.swiggy.android.widget.dish.compose.factory.j(18, z1Var2, function0, k0Var);
                i0Var2.t0(objU8);
            }
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            androidx.compose.foundation.lazy.s.c(qVarB, d0VarA, c2VarC, hVar, null, null, false, null, (Function1) objU8, i0Var3, 24960, 488);
            i0Var = i0Var3;
        } else {
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f1(z1Var2, k0Var, function0, i2, 0);
        }
    }

    public static final void c(int i2, androidx.compose.runtime.m mVar, String str, boolean z) {
        String str2 = str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1943502328);
        int i3 = i2 | (i0Var.g(str2) ? 4 : 2) | (i0Var.h(z) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "marker_details"), 16.0f, 14.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.widget.restaurant.commons.d.star_high_rated : in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp, i0Var, 0);
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 440, 56);
            i0Var = i0Var;
            str2 = str;
            com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, textColor, androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1600944, 0, 8096);
            i0Var.s(true);
            n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slateAlpha05), androidx.compose.ui.graphics.i0.b));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.d0(i2, 7, str2, z);
        }
    }

    public static final void d(t1 t1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(385800004);
        int i3 = (i0Var.g(t1Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.subtitle_text_separator), t1Var.u, t1Var.v, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 4.0f, t1Var.y, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e1(t1Var, i2, 1);
        }
    }

    public static final void e(v1 v1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-843456245);
        int i3 = (i0Var.g(v1Var) ? 4 : 2) | i2 | (i0Var.g(k0Var) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(v1Var.f77828c.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean zG = i0Var.g(v1Var.f77828c);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.compose.kit.y(new h(v1Var, 17), null, null, 14);
                i0Var.t0(objU);
            }
            ((in.swiggy.android.widget.compose.factory.a) function0.invoke()).b((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue()).a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var, (in.swiggy.android.widget.compose.kit.y) objU, i0Var, i3 & 112);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(v1Var, k0Var, function0, i2, 17);
        }
    }

    public static final void f(w1 w1Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-24002116);
        int i3 = (i0Var.g(w1Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.restaurant.commons.d.ic_toing_offer_tag_12, i0Var, 0);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            com.facebook.internal.x.g(w1Var.f77843a, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(w1Var, qVar, i2, 11);
        }
    }

    public static final void g(t1 t1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.w0 w0Var;
        int i4;
        androidx.compose.runtime.w0 w0Var2;
        char c2;
        in.swiggy.android.dls.icon.compose.b bVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1847364836);
        int i5 = i2 | (i0Var.g(t1Var) ? 4 : 2);
        if (i0Var.Z(i5 & 1, (i5 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            t1Var.getClass();
            int i6 = t1Var.y;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 55.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            y0.j(t1Var.t, t1Var.s, androidx.compose.foundation.layout.k.o(nVar2, t1Var.z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, t1Var.A, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), i0Var, 0);
            String str = t1Var.f77814g;
            TextStyleV2 textStyleV2 = t1Var.u;
            TextColor textColor = t1Var.v;
            float f2 = i6;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            int i7 = i5 & 14;
            boolean z = i7 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var3) {
                objU = new d1(t1Var, 0);
                i0Var.t0(objU);
            }
            i3 = 0;
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            String str2 = t1Var.f77815h;
            if (str2 == null) {
                i0Var.j0(-18219206);
                i0Var.s(false);
                i4 = i7;
                w0Var2 = w0Var3;
                nVar = nVar2;
            } else {
                i0Var.j0(-18219205);
                d(t1Var, i0Var, i7);
                TextStyleV2 textStyleV3 = t1Var.u;
                TextColor textColor2 = t1Var.w;
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                nVar = nVar2;
                boolean z2 = i7 == 4;
                Object objU2 = i0Var.U();
                if (z2) {
                    w0Var = w0Var3;
                } else {
                    w0Var = w0Var3;
                    if (objU2 == w0Var) {
                    }
                    i4 = i7;
                    w0Var2 = w0Var;
                    com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.ui.semantics.r.b(qVarO3, false, (Function1) objU2), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
                    i0Var.s(false);
                }
                objU2 = new d1(t1Var, 1);
                i0Var.t0(objU2);
                i4 = i7;
                w0Var2 = w0Var;
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.ui.semantics.r.b(qVarO3, false, (Function1) objU2), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
                i0Var.s(false);
            }
            String str3 = t1Var.f77816i;
            if (str3 == null) {
                i0Var.j0(-17651596);
            } else {
                i0Var.j0(-17651595);
                int i8 = i4;
                d(t1Var, i0Var, i8);
                TextStyleV2 textStyleV4 = t1Var.u;
                TextColor textColor3 = t1Var.v;
                androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean z3 = i8 == 4;
                Object objU3 = i0Var.U();
                if (z3 || objU3 == w0Var2) {
                    c2 = 2;
                    objU3 = new d1(t1Var, 2);
                    i0Var.t0(objU3);
                } else {
                    c2 = 2;
                }
                com.facebook.internal.x.g(str3, textStyleV4, textColor3, androidx.compose.ui.semantics.r.b(qVarO4, false, (Function1) objU3), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
            }
            i0Var.s(false);
            RigBaseSlaIcon rigBaseSlaIcon = t1Var.f77817j;
            if (rigBaseSlaIcon == null) {
                i0Var.j0(-16961350);
            } else {
                i0Var.j0(-16961349);
                int i9 = h1.f77614a[rigBaseSlaIcon.ordinal()];
                if (i9 == 1) {
                    bVar = com.google.android.gms.ads.y.b;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_bolt_16dp);
                        com.google.android.gms.ads.y.b = bVar;
                    }
                } else {
                    if (i9 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    bVar = androidx.camera.core.impl.utils.executor.i.f1566d;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_one_blck_express_16dp);
                        androidx.camera.core.impl.utils.executor.i.f1566d = bVar;
                    }
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 2.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 16.0f), t1Var.x, false, i0Var, 432, 16);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e1(t1Var, i2, i3);
        }
    }

    public static final void h(t1 t1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        Function0 function1;
        Function1 function2;
        String str;
        androidx.compose.runtime.w0 w0Var;
        Function2 function3;
        boolean z;
        float f2;
        androidx.compose.ui.n nVar;
        boolean z2;
        float f3;
        char c2;
        boolean z3;
        androidx.compose.ui.n nVar2;
        androidx.compose.ui.n nVar3;
        String str2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1340708506);
        int i3 = i2 | (i0Var.g(t1Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.n nVar4 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar4, 1.0f), "restaurant_details");
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var2) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = i0Var.i(view) | ((i3 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var2) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(29, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarJ, lVar, null, false, null, null, (Function0) objU2, 28);
            String str3 = t1Var.f77819l;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarI, 16.0f, 16.0f, 16.0f, str3 == null ? 16.0f : 12.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            in.swiggy.android.widget.rig.compose.kit.e eVar = t1Var.f77810c;
            if (eVar == null) {
                i0Var.j0(-1912224260);
                i0Var.s(false);
                str = str3;
                w0Var = w0Var2;
                function2 = function8;
                z = false;
                f2 = 1.0f;
                function1 = function4;
                function3 = function7;
            } else {
                i0Var.j0(-1912224259);
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(19.0f);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar4, 1.0f), 19.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
                i0Var.n0();
                if (i0Var.S) {
                    function1 = function4;
                    i0Var.l(function1);
                } else {
                    function1 = function4;
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
                androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
                function2 = function8;
                str = str3;
                w0Var = w0Var2;
                function3 = function7;
                in.swiggy.android.dls.compose.utils.f.a(eVar.f77680a, eVar.b, iS, -1, n2.g(nVar4, 19.0f), i0Var, 3072);
                i0Var.s(true);
                z = false;
                i0Var.s(false);
                f2 = 1.0f;
            }
            androidx.compose.ui.q qVarE = n2.e(nVar4, f2);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function3, i0Var, function2);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar4, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 55.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function6);
            androidx.activity.a.u(iHashCode4, i0Var, function3, i0Var, function2);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function9);
            if (t1Var.f77811d) {
                i0Var.j0(-1951355978);
                nVar = nVar4;
                z2 = false;
                c2 = '0';
                f3 = 1.0f;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.widget.restaurant.commons.d.dls_ic_ad_24dp_light, i0Var, 0), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 24.0f), 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var = i0Var;
            } else {
                nVar = nVar4;
                z2 = false;
                f3 = 1.0f;
                c2 = '0';
                i0Var.j0(-1962767512);
            }
            i0Var.s(z2);
            String str4 = t1Var.f77809a;
            TextStyleV2 textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.foundation.layout.r1 r1Var = new androidx.compose.foundation.layout.r1(f3, true);
            int i4 = i3 & 14;
            boolean z4 = i4 == 4 ? true : z2;
            Object objU3 = i0Var.U();
            if (z4 || objU3 == w0Var) {
                objU3 = new d1(t1Var, 3);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(r1Var, z2, (Function1) objU3);
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            androidx.compose.ui.n nVar5 = nVar;
            com.facebook.internal.x.g(str4, textStyleV2, textColor, qVarB, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
            i0Var = i0Var2;
            i0Var.s(true);
            if (t1Var.f77812e) {
                i0Var.j0(-1295867997);
                in.swiggy.android.dls.icon.compose.b bVar = androidx.camera.core.impl.utils.p.f1632f;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_front_20dp);
                    androidx.camera.core.impl.utils.p.f1632f = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(androidx.compose.foundation.layout.w.f3660a.a(nVar5, androidx.compose.ui.b.f6883f), 20.0f), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3120, 16);
                z3 = false;
            } else {
                z3 = false;
                i0Var.j0(-1308369460);
            }
            i0Var.s(z3);
            i0Var.s(true);
            g(t1Var, i0Var, i4);
            in.swiggy.android.widget.rig.compose.kit.e eVar2 = t1Var.f77818k;
            if (eVar2 == null) {
                i0Var.j0(-1909726807);
                i0Var.s(z3);
                nVar2 = nVar5;
            } else {
                i0Var.j0(-1909726806);
                nVar2 = nVar5;
                in.swiggy.android.dls.compose.utils.f.a(eVar2.f77680a, eVar2.b, ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(24.0f), -1, n2.g(androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 24.0f), i0Var, 27648);
                z3 = false;
                i0Var.s(false);
            }
            if (str == null) {
                i0Var.j0(-1909205635);
                i0Var.s(z3);
                nVar3 = nVar2;
                str2 = str;
            } else {
                i0Var.j0(-1909205634);
                nVar3 = nVar2;
                String str5 = str;
                com.facebook.internal.x.g(str5, TextStyleV2.BODY3_NEUTRAL_MEDIUM, t1Var.f77820m, androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 3120, 0, 8176);
                i0Var = i0Var;
                str2 = str5;
                z3 = false;
                i0Var.s(false);
            }
            if (str2 == null) {
                i0Var.j0(-1585594639);
                w1 w1Var = t1Var.n;
                if (w1Var == null) {
                    i0Var.j0(-1908793552);
                } else {
                    i0Var.j0(-1908793551);
                    f(w1Var, androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 48);
                }
                i0Var.s(z3);
            } else {
                i0Var.j0(-1922656782);
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(t1Var, function0, i2, 12);
        }
    }

    public static final void i(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-979273571);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "menu_items_title"), 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 8.0f, 2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 432, 0, 8184);
            n1.a(i0Var, n2.s(nVar, 11.0f));
            androidx.compose.ui.q qVarG = n2.g(new androidx.compose.foundation.layout.r1(1.0f, true), 1.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.m1(), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            n1.a(i0Var, androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar2.Q1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new w(str, i2, 2);
        }
    }
}
