package in.swiggy.android.widget.grid.dish.first.compose;

import android.graphics.Color;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstBadgeSlotPosition;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstValueOfferGradientDirection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p {
    /* JADX WARN: Code duplicated, block: B:239:0x0690  */
    /* JADX WARN: Code duplicated, block: B:242:0x0694  */
    /* JADX WARN: Code duplicated, block: B:245:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:246:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:249:0x071e  */
    /* JADX WARN: Code duplicated, block: B:250:0x0729  */
    /* JADX WARN: Code duplicated, block: B:257:0x0743  */
    /* JADX WARN: Code duplicated, block: B:259:0x074f  */
    public static final void a(final in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar, final in.swiggy.android.widget.grid.dish.first.compose.kit.m0 m0Var, in.swiggy.android.dls.imageloading.a aVar2, androidx.compose.ui.q qVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, Function0 function4, Function0 function5, Function1 function6, List list, boolean z, String str, String str2, Integer num, in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar, Function0 function7, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        in.swiggy.android.dls.imageloading.a aVar3;
        int i5;
        Function0 function8;
        int i6;
        boolean z2;
        int i7;
        int i8;
        String str3;
        int i9;
        int i10;
        int i11;
        int i12;
        final androidx.compose.ui.q qVar2;
        final List list2;
        final String str4;
        final Integer num2;
        final in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar2;
        final Function0 function9;
        final boolean z3;
        final String str5;
        final in.swiggy.android.dls.imageloading.a aVar4;
        final Function0 function10;
        final Function1 function11;
        final Function0 function12;
        Function0 function13;
        y2 y2VarCollectAsStateWithLifecycle;
        boolean zBooleanValue;
        Function0 function14;
        androidx.compose.ui.n nVar;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar3;
        EmptyList emptyList;
        boolean z4;
        boolean z5;
        String str6;
        String str7;
        boolean z6;
        aVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1562309152);
        int i13 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.g(m0Var) ? 32 : 16);
        int i14 = i4 & 4;
        if (i14 != 0) {
            i5 = i13 | 384;
            aVar3 = aVar2;
        } else {
            aVar3 = aVar2;
            i5 = i13 | (i0Var.g(aVar3) ? 256 : 128);
        }
        int i15 = i5 | 3072 | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function2) ? 1048576 : 524288) | (i0Var.i(function3) ? 8388608 : 4194304);
        int i16 = i4 & 256;
        if (i16 != 0) {
            i6 = i15 | 100663296;
            function8 = function4;
        } else {
            function8 = function4;
            i6 = i15 | (i0Var.i(function8) ? 67108864 : 33554432);
        }
        int i17 = i6;
        int i18 = i4 & 131072;
        if (i18 != 0) {
            i7 = 14352822;
            z2 = z;
        } else {
            z2 = z;
            i7 = 1769910 | (i0Var.h(z2) ? 8388608 : 4194304);
        }
        int i19 = i4 & 262144;
        if (i19 != 0) {
            i8 = i7 | 100663296;
        } else {
            i8 = i7 | (i0Var.g(str) ? 67108864 : 33554432);
        }
        int i20 = i4 & 524288;
        if (i20 != 0) {
            i9 = i8 | 805306368;
            str3 = str2;
        } else {
            str3 = str2;
            i9 = i8 | (i0Var.g(str3) ? 536870912 : 268435456);
        }
        int i21 = i4 & 1048576;
        if (i21 != 0) {
            i10 = i3 | 6;
        } else {
            i10 = i3 | (i0Var.g(num) ? 4 : 2);
        }
        int i22 = i4 & 2097152;
        if (i22 != 0) {
            i11 = i10 | 48;
        } else {
            i11 = i10 | ((i3 & 64) == 0 ? i0Var.g(dVar) : i0Var.i(dVar) ? 32 : 16);
        }
        int i23 = i11;
        if ((i4 & 4194304) != 0) {
            i12 = i23 | 384;
        } else {
            i12 = i23 | (i0Var.g(null) ? 256 : 128);
        }
        int i24 = i12 | 27648;
        if (i0Var.Z(i17 & 1, ((i17 & 38347923) == 38347922 && (i9 & 306774163) == 306774162 && (i24 & 9363) == 9362) ? false : true)) {
            if (i14 != 0) {
                aVar3 = null;
            }
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (i16 != 0) {
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.dish.compose.kit.q(11);
                    i0Var.t0(objU);
                }
                function13 = (Function0) objU;
            } else {
                function13 = function8;
            }
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.dish.compose.kit.q(12);
                i0Var.t0(objU2);
            }
            Function0 function15 = (Function0) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(27);
                i0Var.t0(objU3);
            }
            Function1 function16 = (Function1) objU3;
            EmptyList emptyList2 = EmptyList.f87280a;
            boolean z7 = i18 != 0 ? false : z2;
            String str8 = i19 != 0 ? null : str;
            String str9 = i20 != 0 ? null : str3;
            Integer num3 = i21 != 0 ? null : num;
            in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar4 = i22 != 0 ? null : dVar;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.feature.featureFlags.v2.constants.d(1);
                i0Var.t0(objU4);
            }
            Function0 function17 = (Function0) objU4;
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(2);
            if (str8 != null && StringsKt.T(str8)) {
            }
            kotlinx.coroutines.flow.p0 p0Var = m0Var != null ? m0Var.f72222e : null;
            if (p0Var == null) {
                i0Var.j0(-1806474076);
                i0Var.s(false);
                y2VarCollectAsStateWithLifecycle = null;
            } else {
                i0Var.j0(-1859388675);
                y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                i0Var.s(false);
            }
            if (y2VarCollectAsStateWithLifecycle != null) {
                zBooleanValue = ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue();
            } else {
                zBooleanValue = m0Var != null ? m0Var.f72221d : false;
            }
            in.swiggy.android.widget.compose.kit.e.g((m0Var == null || zBooleanValue) ? false : true, function16, i0Var, 48);
            String str10 = aVar.f72106a;
            String str11 = aVar.f72107c;
            if (StringsKt.T(str11)) {
                str11 = null;
            }
            ArrayList arrayListS = CollectionsKt.S(kotlin.collections.a0.j(str10, str11));
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListS.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                Object next = it2.next();
                if (!StringsKt.T((String) next)) {
                    arrayList.add(next);
                }
                it = it2;
            }
            String strB0 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar2, "grid_dish_first_item_value_offer"), 1.0f);
            boolean zG = i0Var.g(strB0);
            Object objU5 = i0Var.U();
            if (zG || objU5 == w0Var) {
                objU5 = new in.swiggy.android.header_widget.c(strB0, 14);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.semantics.r.b(qVarE, false, (Function1) objU5), function0);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar5 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar5, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function18 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function18);
            } else {
                i0Var.w0();
            }
            Function2 function19 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function19);
            Function2 function20 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function20);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function21 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function21);
            Function1 function22 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function22);
            Function2 function23 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function23);
            String str12 = str8;
            in.swiggy.android.dls.imageloading.a aVar5 = aVar3;
            f(aVar.f72110f, aVar5, aVar.z, aVar.H, function1, str12, i0Var, ((i17 >> 3) & 57456) | ((i9 >> 9) & 458752));
            List list3 = m0Var != null ? m0Var.f72223f : null;
            if (list3 == null) {
                list3 = EmptyList.f87280a;
            }
            int i25 = i17 & 14;
            j(aVar, list3, null, null, null, null, null, null, z7, num3, i0Var, i25, ((i9 >> 21) & 14) | ((i24 << 3) & 112));
            androidx.compose.ui.q qVarI = n2.i(aVar.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = new androidx.compose.foundation.e0(7, function17);
                i0Var.t0(objU6);
            }
            androidx.compose.ui.q qVarF = androidx.compose.ui.layout.f0.f(qVarI, (kotlin.jvm.functions.c) objU6);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarF);
            i0Var.n0();
            if (i0Var.S) {
                function14 = function18;
                i0Var.l(function14);
            } else {
                function14 = function18;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function19);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function20);
            androidx.activity.a.u(iHashCode2, i0Var, function21, i0Var, function22);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function23);
            i0Var.j0(2055816297);
            i0Var.s(false);
            boolean z8 = z7;
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar5, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            Integer num4 = num3;
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function14);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function19);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function20);
            androidx.activity.a.u(iHashCode3, i0Var, function21, i0Var, function22);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function23);
            n1.a(i0Var, n2.g(nVar2, 2.0f));
            com.facebook.internal.x.g(aVar.f72106a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            in.swiggy.android.discovery.viewmodels.l.a(GridDishFirstBadgeSlotPosition.BELOW_DISH_TITLE, aVar.H, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 390, 0);
            Map map = aVar.H;
            GridDishFirstBadgeSlotPosition gridDishFirstBadgeSlotPosition = GridDishFirstBadgeSlotPosition.ABOVE_DESCRIPTION;
            if (map.containsKey(gridDishFirstBadgeSlotPosition)) {
                i0Var.j0(-1458709822);
                nVar = nVar2;
                in.swiggy.android.discovery.viewmodels.l.a(gridDishFirstBadgeSlotPosition, aVar.H, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 390, 0);
                i0Var.s(false);
                emptyList = emptyList2;
                dVar3 = dVar4;
            } else {
                nVar = nVar2;
                dVar3 = dVar4;
                if (dVar3 != null) {
                    com.swiggy.assure.v1.x0.D(i0Var, -1458403883, nVar, 2.0f, i0Var);
                    k.a.b(dVar3, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, 56 | ((i24 >> 3) & 14), 0);
                    i0Var.s(false);
                    emptyList = emptyList2;
                } else if (emptyList2.isEmpty()) {
                    emptyList = emptyList2;
                    i0Var.j0(-1457713265);
                    String str13 = (str9 == null || StringsKt.T(str9)) ? null : str9;
                    if (str13 == null) {
                        i0Var.j0(-1457713266);
                    } else {
                        com.swiggy.assure.v1.x0.D(i0Var, -1457713265, nVar, 2.0f, i0Var);
                        TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        TextColor textColor = TextColor.COLOR_HIGHLIGHT;
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        Object objU7 = i0Var.U();
                        if (objU7 == w0Var) {
                            objU7 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(24);
                            i0Var.t0(objU7);
                        }
                        com.facebook.internal.x.g(str13, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU7), 1, null, 2, false, null, false, null, null, null, i0Var, 806904240, 0, 7584);
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                } else {
                    com.swiggy.assure.v1.x0.D(i0Var, -1458116110, nVar, 2.0f, i0Var);
                    emptyList = emptyList2;
                    g(emptyList, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, 54);
                    i0Var.s(false);
                }
            }
            i0Var.s(true);
            i0Var.s(true);
            androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 8.0f - fN0, i0Var, nVar, 1.0f);
            EmptyList emptyList3 = emptyList;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6889l, i0Var, 48);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function14);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function19);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function20);
            androidx.activity.a.u(iHashCode4, i0Var, function21, i0Var, function22);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function23);
            String str14 = aVar.f72107c;
            String str15 = aVar.f72108d;
            if (m0Var != null) {
                z4 = true;
                boolean z9 = m0Var.f72221d;
                r1 r1Var = new r1(1.0f, z4);
                if (str15 != null || StringsKt.T(str15)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                h(str14, str15, z9, androidx.compose.foundation.layout.k.o(r1Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z5 ? 8.0f : 4.0f, 7), i0Var, 0);
                androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar5, androidx.compose.ui.b.n, i0Var, 48);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function14);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA3, function19);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function20);
                androidx.activity.a.u(iHashCode5, i0Var, function21, i0Var, function22);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function23);
                int i26 = i17 >> 15;
                Function0 function24 = function13;
                b(aVar, function2, function3, function24, i0Var, (i26 & 7168) | i25 | (i26 & 112) | (i26 & 896));
                i0Var.j0(1179511730);
                i0Var.s(false);
                i0Var.s(true);
                i0Var.s(true);
                if (m0Var == null) {
                    i0Var.j0(332250835);
                    i0Var.s(false);
                    str6 = null;
                } else {
                    i0Var.j0(332250836);
                    str6 = null;
                    c(m0Var, null, i0Var, 0);
                    i0Var.s(false);
                }
                str7 = aVar.q;
                if (str7 != null && !StringsKt.T(str7)) {
                    str6 = str7;
                }
                if (str6 == null) {
                    i0Var.j0(332348454);
                    z6 = false;
                } else {
                    z6 = false;
                    i0Var.j0(332348455);
                    k(str6, aVar.r, i0Var, 0);
                }
                i0Var.s(z6);
                i0Var.s(true);
                num2 = num4;
                function12 = function24;
                dVar2 = dVar3;
                qVar2 = nVar;
                function9 = function17;
                list2 = emptyList3;
                function10 = function15;
                str5 = str9;
                aVar4 = aVar5;
                str4 = str12;
                function11 = function16;
                z3 = z8;
            } else {
                z4 = true;
            }
            r1 r1Var2 = new r1(1.0f, z4);
            if (str15 != null) {
                z5 = true;
            } else {
                z5 = true;
            }
            h(str14, str15, z9, androidx.compose.foundation.layout.k.o(r1Var2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z5 ? 8.0f : 4.0f, 7), i0Var, 0);
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar5, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode6 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function14);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA4, function19);
            androidx.compose.runtime.j.r(i0Var, kVarM6, function20);
            androidx.activity.a.u(iHashCode6, i0Var, function21, i0Var, function22);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function23);
            int i27 = i17 >> 15;
            Function0 function25 = function13;
            b(aVar, function2, function3, function25, i0Var, (i27 & 7168) | i25 | (i27 & 112) | (i27 & 896));
            i0Var.j0(1179511730);
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
            if (m0Var == null) {
                i0Var.j0(332250835);
                i0Var.s(false);
                str6 = null;
            } else {
                i0Var.j0(332250836);
                str6 = null;
                c(m0Var, null, i0Var, 0);
                i0Var.s(false);
            }
            str7 = aVar.q;
            if (str7 != null) {
                str6 = str7;
            }
            if (str6 == null) {
                i0Var.j0(332348454);
                z6 = false;
            } else {
                z6 = false;
                i0Var.j0(332348455);
                k(str6, aVar.r, i0Var, 0);
            }
            i0Var.s(z6);
            i0Var.s(true);
            num2 = num4;
            function12 = function25;
            dVar2 = dVar3;
            qVar2 = nVar;
            function9 = function17;
            list2 = emptyList3;
            function10 = function15;
            str5 = str9;
            aVar4 = aVar5;
            str4 = str12;
            function11 = function16;
            z3 = z8;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            list2 = list;
            str4 = str;
            num2 = num;
            dVar2 = dVar;
            function9 = function7;
            z3 = z2;
            str5 = str3;
            aVar4 = aVar3;
            function10 = function5;
            function11 = function6;
            function12 = function8;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(m0Var, aVar4, qVar2, function0, function1, function2, function3, function12, function10, function11, list2, z3, str4, str5, num2, dVar2, function9, i2, i3, i4) { // from class: in.swiggy.android.widget.grid.dish.first.compose.k
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.m0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.dls.imageloading.a f72094c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f72095d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f72096e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f72097f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f72098g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f72099h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f72100i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function0 f72101j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function1 f72102k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ List f72103l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ boolean f72104m;
                public final /* synthetic */ String n;
                public final /* synthetic */ String o;
                public final /* synthetic */ Integer p;
                public final /* synthetic */ in.swiggy.dls.componentkit.menuitem.dishtagitem.d q;
                public final /* synthetic */ Function0 r;
                public final /* synthetic */ int s;
                public final /* synthetic */ int t;

                {
                    this.s = i3;
                    this.t = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    int iT2 = androidx.compose.runtime.j.t(this.s);
                    p.a(this.f72093a, this.b, this.f72094c, this.f72095d, this.f72096e, this.f72097f, this.f72098g, this.f72099h, this.f72100i, this.f72101j, this.f72102k, this.f72103l, this.f72104m, this.n, this.o, this.p, this.q, this.r, (androidx.compose.runtime.m) obj, iT, iT2, this.t);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar, Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function3;
        Function0 function4;
        y1 y1VarW;
        h hVar;
        Function0 function5;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(331645888);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function3 = function0;
            i3 |= i0Var.i(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        if ((i2 & 384) == 0) {
            function4 = function1;
            i3 |= i0Var.i(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z = aVar.z;
            boolean z2 = aVar.G;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            Object objValueOf = null;
            if (z) {
                i0Var.j0(1638073396);
                ItemButtonSize itemButtonSize = ItemButtonSize.SMALL;
                String str = aVar.C;
                if (str != null && !StringsKt.T(str)) {
                    objValueOf = str;
                }
                if (objValueOf == null) {
                    i0Var.j0(884130610);
                    objValueOf = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.add_button_unavailable);
                    i0Var.s(false);
                } else {
                    i0Var.j0(884128006);
                    i0Var.s(false);
                }
                in.swiggy.android.dls.compose.addbutton.p.d(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 1, nVar), itemButtonSize, objValueOf, i0Var, 54, 248);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    hVar = new h(aVar, function3, function4, function2, i2, 4);
                }
            } else {
                i0Var.j0(1607200930);
                i0Var.s(false);
                if (aVar.A) {
                    y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(aVar.D, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                    androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 84.0f), 40.0f);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6886i, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function6 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function6);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    int iIntValue = ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue();
                    if (function2 == null) {
                        i0Var.j0(-1521212902);
                        Object objU = i0Var.U();
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            objU = new in.swiggy.android.widget.dish.compose.kit.q(10);
                            i0Var.t0(objU);
                        }
                        i0Var.s(false);
                        function5 = (Function0) objU;
                    } else {
                        i0Var.j0(-49071849);
                        i0Var.s(false);
                        function5 = function2;
                    }
                    in.swiggy.android.dls.addbutton.u uVar = in.swiggy.android.dls.addbutton.u.f43985c;
                    int i5 = in.swiggy.dls.componentkit.l.dls_ck_add_item_description;
                    String str2 = aVar.f72106a;
                    String str3 = aVar.q;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(i5, new Object[]{str2, str3}, i0Var);
                    String str4 = aVar.B;
                    Integer numValueOf = z2 ? Integer.valueOf(in.swiggy.android.dls.i.ic_chevron_right_14x12) : null;
                    if (z2) {
                        i0Var.j0(-1520545875);
                        int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(4.0f);
                        i0Var.s(false);
                        objValueOf = Integer.valueOf(iS);
                    } else {
                        i0Var.j0(-1520462888);
                        i0Var.s(false);
                    }
                    in.swiggy.android.dish.dishviewmodels.s.c(iIntValue, function0, function1, function5, nVar, uVar, null, null, null, null, str4, numValueOf, objValueOf, strZ, i0Var, (i4 & 112) | 24576 | (i4 & 896), 960);
                    i0Var.s(true);
                } else {
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        hVar = new h(aVar, function0, function1, function2, i2, 5);
                    }
                }
            }
            y1VarW.f6839d = hVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            hVar = new h(aVar, function0, function1, function2, i2, 3);
            y1VarW.f6839d = hVar;
        }
    }

    public static final void c(in.swiggy.android.widget.grid.dish.first.compose.kit.m0 m0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        m0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1074640564);
        int i3 = i2 | (i0Var.g(m0Var) ? 4 : 2) | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarA = androidx.compose.foundation.shape.g.a(50);
            boolean z = m0Var.f72225h;
            boolean z2 = m0Var.f72221d;
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, z ? in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color_blck : in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color);
            long jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, z ? in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color_blck : in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color);
            TextColor textColor = z ? TextColor.COLOR_SECONDARY_ONE_BLCK : TextColor.COLOR_PRIMARY;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), fVarA), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jN), new androidx.compose.ui.graphics.a0(jN2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), 4.0f, 5.0f, 4.0f, 4.0f);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = n.b;
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            d(z2, androidx.compose.ui.text.android.k.e(textColor, i0Var), i0Var, 0);
            TextColor textColor2 = textColor;
            qVar2 = nVar;
            com.facebook.internal.x.g(m0Var.f72219a, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor2, null, 1, null, 1, false, null, false, null, null, null, i0Var, 806903856, 0, 7592);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVar2, androidx.compose.foundation.shape.g.a(50));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA, wVar.K(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            com.facebook.internal.x.g(z2 ? m0Var.f72220c : m0Var.b, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor2, null, 0, null, 0, false, null, false, null, null, null, i0Var, 805306416, 0, 7672);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(m0Var, qVar2, i2, 27);
        }
    }

    public static final void d(final boolean z, final long j2, androidx.compose.runtime.m mVar, final int i2) {
        long j3;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1280848904);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2) | (i0Var.f(j2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(-1280149948);
                n1.a(i0Var, n2.s(nVar, 2.0f));
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(z, i2, i4, j2) { // from class: in.swiggy.android.widget.grid.dish.first.compose.m

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f72303a;
                    public final /* synthetic */ boolean b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ long f72304c;

                    {
                        this.f72303a = i4;
                        this.f72304c = j2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.f72303a;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                p.d(this.b, this.f72304c, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                p.d(this.b, this.f72304c, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                j3 = j2;
                i0Var.j0(-1316923574);
                i0Var.s(false);
                androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 12.0f), 14.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_lock_primary, i0Var, 0), null, androidx.compose.foundation.layout.k.o(n2.g(n2.s(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6883f), 11.0f), 14.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j3, 5), i0Var, 56, 56);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        j3 = j2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            final long j4 = j3;
            function2 = new Function2(z, i2, i5, j4) { // from class: in.swiggy.android.widget.grid.dish.first.compose.m

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72303a;
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f72304c;

                {
                    this.f72303a = i5;
                    this.f72304c = j4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f72303a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            p.d(this.b, this.f72304c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            p.d(this.b, this.f72304c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void e(GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(962818154);
        int i4 = (i0Var.e(gridDishFirstDietaryType.ordinal()) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            int i5 = o.f72310a[gridDishFirstDietaryType.ordinal()];
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (i5 == 1) {
                i3 = in.swiggy.android.dls.i.dls_ic_veg_16dp;
            } else if (i5 == 2) {
                i3 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
            } else {
                if (i5 != 3) {
                    if (i5 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    y1 y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new c(gridDishFirstDietaryType, nVar, i2, 2);
                        return;
                    }
                    return;
                }
                i3 = in.swiggy.android.dls.i.dls_ic_egg_16dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new c(gridDishFirstDietaryType, qVar, i2, 3);
        }
    }

    public static final void f(String str, in.swiggy.android.dls.imageloading.a aVar, boolean z, Map map, Function0 function0, String str2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        Map map2;
        String str3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1883392859);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var.g(aVar) : i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i3 |= i0Var.h(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i2 & 3072) == 0) {
            map2 = map;
            i3 |= i0Var.i(map2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            map2 = map;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            str3 = str2;
            i3 |= i0Var.g(str3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            str3 = str2;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, androidx.compose.foundation.layout.c.a(1.0f, n2.e(androidx.compose.ui.n.b, 1.0f), false), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            z2.a(in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.d(qVarI, wVar.Q1(), androidx.compose.ui.graphics.i0.b), function0), null, false, androidx.compose.runtime.internal.g.d(-2130908145, new in.swiggy.android.widget.dish.compose.c(z2, str, aVar, str3, map2), i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.k(str, aVar, z, map, function0, str2, i2, 6);
        }
    }

    public static final void g(List list, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1881023917);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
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
            i0Var.j0(667583005);
            Iterator it = CollectionsKt.w0(list, 2).iterator();
            if (it.hasNext()) {
                it.next().getClass();
                defpackage.e.c();
                return;
            } else {
                i0Var.s(false);
                i0Var.s(true);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(list, qVar, i2, 22);
        }
    }

    public static final void h(String str, String str2, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        int i3;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(1504673535);
        int i4 = i2 | (i0Var3.g(str) ? 4 : 2) | (i0Var3.g(str2) ? 32 : 16) | (i0Var3.h(z) ? 256 : 128) | (i0Var3.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var3.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            String str3 = null;
            if (str2 != null && !StringsKt.T(str2)) {
                str3 = str2;
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            androidx.compose.ui.text.style.k kVar = androidx.compose.ui.text.style.k.f8661d;
            if (str3 == null) {
                i0Var3.j0(-600479330);
                i0Var3.s(false);
                i3 = i4;
                w0Var = w0Var2;
                i0Var2 = i0Var3;
                nVar = nVar2;
            } else {
                i0Var3.j0(-600479329);
                String str4 = str3;
                TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                Object objU = i0Var3.U();
                if (objU == w0Var2) {
                    objU = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(25);
                    i0Var3.t0(objU);
                }
                i3 = i4;
                nVar = nVar2;
                w0Var = w0Var2;
                com.facebook.internal.x.g(str4, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU), 1, null, 1, false, null, false, null, null, kVar, i0Var3, 1597872, 384, 4000);
                i0Var2 = i0Var3;
                i0Var2.s(false);
            }
            TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor2 = z ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            if (!z) {
                kVar = androidx.compose.ui.text.style.k.b;
            }
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(26);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            com.facebook.internal.x.g(str, textStyleV3, textColor2, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU2), 1, null, 1, false, null, false, null, null, kVar, i0Var4, (i3 & 14) | 1597488, 0, 4000);
            i0Var = i0Var4;
            i0Var.s(true);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(str, str2, z, qVar, i2, 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0076 A[SYNTHETIC] */
    public static final void i(String str, String str2, List list, GridDishFirstValueOfferGradientDirection gridDishFirstValueOfferGradientDirection, TextColor textColor, TextColor textColor2, TextColor textColor3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        ArrayList arrayList;
        Iterator it;
        int size;
        ArrayList arrayList2;
        Object failure;
        androidx.compose.ui.graphics.a0 a0Var;
        Object obj;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-736736350);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(list) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            long jE = androidx.compose.ui.text.android.k.e(TextColor.RATING_MEDIUM, i0Var);
            boolean zG = i0Var.g(list);
            Object objU = i0Var.U();
            if (zG) {
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    kotlin.k kVar = Result.b;
                    failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str3)));
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    a0Var = (androidx.compose.ui.graphics.a0) failure;
                    if (a0Var != null) {
                        arrayList.add(a0Var);
                    }
                }
                size = arrayList.size();
                arrayList2 = arrayList;
                if (size < 2) {
                    arrayList2 = null;
                }
                i0Var.t0(arrayList2);
                obj = arrayList2;
            } else {
                obj = objU;
                if (objU == androidx.compose.runtime.l.f6605a) {
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        String str4 = (String) it.next();
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str4)));
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        a0Var = (androidx.compose.ui.graphics.a0) failure;
                        if (a0Var != null) {
                            arrayList.add(a0Var);
                        }
                    }
                    size = arrayList.size();
                    arrayList2 = arrayList;
                    if (size < 2) {
                        arrayList2 = null;
                    }
                    i0Var.t0(arrayList2);
                    obj = arrayList2;
                }
            }
            List listJ = (List) obj;
            if (listJ == null) {
                listJ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.19f, jE, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jE, 14)));
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(n2.g(nVar, 16.0f), androidx.compose.foundation.shape.g.b(6.0f)), com.moengage.pushbase.a.z(listJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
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
            n1.a(i0Var, n2.s(nVar, 4.0f));
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar, 9.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jE, 5), i0Var, 440, 56);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            TextStyleV2 textStyleV4 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            TextColor textColor4 = TextColor.RATING_MEDIUM;
            com.facebook.internal.x.g(str, textStyleV4, textColor4, null, 1, null, 1, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597872, 0, 8104);
            String str5 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            if (str5 == null) {
                i0Var.j0(1932589176);
                i0Var.s(false);
            } else {
                com.swiggy.assure.v1.x0.t(i0Var, 1932589177, nVar, 2.0f, i0Var);
                com.facebook.internal.x.g(str5, textStyleV4, textColor4, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 2.0f, i0Var, false);
            }
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(str, str2, list, gridDishFirstValueOfferGradientDirection, textColor, textColor2, textColor3, textStyleV2, textStyleV3, qVar2, i2);
        }
    }

    public static final void j(in.swiggy.android.widget.grid.dish.first.compose.kit.a aVar, List list, GridDishFirstValueOfferGradientDirection gridDishFirstValueOfferGradientDirection, TextColor textColor, TextColor textColor2, TextColor textColor3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, boolean z, Integer num, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        int i5;
        androidx.compose.runtime.i0 i0Var;
        GridDishFirstValueOfferGradientDirection gridDishFirstValueOfferGradientDirection2;
        TextColor textColor4;
        TextColor textColor5;
        TextColor textColor6;
        TextStyleV2 textStyleV4;
        TextStyleV2 textStyleV5;
        Function2 function2;
        float f2;
        androidx.compose.ui.g gVar;
        boolean z2;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-749954487);
        if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var2.g(aVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.i(list) ? 32 : 16;
        }
        int i6 = i4 | 920350080;
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var2.h(z) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(num) ? 32 : 16;
        }
        if (i0Var2.Z(i6 & 1, ((306783379 & i6) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            GridDishFirstValueOfferGradientDirection gridDishFirstValueOfferGradientDirection3 = GridDishFirstValueOfferGradientDirection.TOP_TO_BOTTOM;
            TextColor textColor7 = TextColor.RATING_MEDIUM;
            TextStyleV2 textStyleV6 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 22.0f);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
            GridDishFirstValueOfferGradientDirection gridDishFirstValueOfferGradientDirection4 = gridDishFirstValueOfferGradientDirection3;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarE);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(fVar2, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
            boolean z3 = false;
            e(aVar.f72109e, null, i0Var2, 0);
            if (num != null || z) {
                com.swiggy.assure.v1.x0.t(i0Var2, -867661852, nVar, 4.0f, i0Var2);
                i0Var2.j0(-867486547);
                z3 = false;
                function2 = function4;
                f2 = 1.0f;
                gVar = gVar2;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num != null ? num.intValue() : in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller, i0Var2, 0), null, n2.g(nVar, 16.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var = i0Var2;
                i0Var.s(false);
                i0Var.s(false);
            } else {
                i0Var2.j0(-889351033);
                i0Var2.s(false);
                i0Var = i0Var2;
                function2 = function4;
                gVar = gVar2;
                f2 = 1.0f;
            }
            i0Var.s(true);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(new r1(f2, true), 4.0f, 8.0f, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z3);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function2);
            androidx.activity.a.u(iHashCode4, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            in.swiggy.android.discovery.viewmodels.l.a(GridDishFirstBadgeSlotPosition.ABOVE_TITLE, aVar.H, null, i0Var, 6, 4);
            i0Var.s(true);
            String str = aVar.f72111g;
            String str2 = (str == null || StringsKt.T(str)) ? null : str;
            if (str2 == null) {
                i0Var.j0(1703921470);
                i0Var.s(false);
                z2 = true;
            } else {
                i0Var.j0(1703921471);
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO3);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM5, function2);
                androidx.activity.a.u(iHashCode5, i0Var, function5, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
                androidx.compose.runtime.i0 i0Var3 = i0Var;
                i(str2, aVar.f72112h, list, gridDishFirstValueOfferGradientDirection4, textColor7, textColor7, textColor7, textStyleV6, textStyleV6, null, i0Var3, (i6 << 3) & 2147483520);
                gridDishFirstValueOfferGradientDirection4 = gridDishFirstValueOfferGradientDirection4;
                i0Var = i0Var3;
                z2 = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z2);
            i0Var.s(z2);
            gridDishFirstValueOfferGradientDirection2 = gridDishFirstValueOfferGradientDirection4;
            textColor4 = textColor7;
            textColor5 = textColor4;
            textColor6 = textColor5;
            textStyleV4 = textStyleV6;
            textStyleV5 = textStyleV4;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            gridDishFirstValueOfferGradientDirection2 = gridDishFirstValueOfferGradientDirection;
            textColor4 = textColor;
            textColor5 = textColor2;
            textColor6 = textColor3;
            textStyleV4 = textStyleV2;
            textStyleV5 = textStyleV3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.grid.f(aVar, list, gridDishFirstValueOfferGradientDirection2, textColor4, textColor5, textColor6, textStyleV4, textStyleV5, z, num, i2, i3);
        }
    }

    public static final void k(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(390271241);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(com.swiggy.gandalf.widgets.v2.h.l(nVar, 8.0f, i0Var, nVar, 1.0f), 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.K(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 6.0f, i0Var, nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            com.facebook.internal.x.g(str, textStyleV2, textColor, new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597872, 0, 8096);
            String str3 = null;
            if (str2 != null && !StringsKt.T(str2)) {
                str3 = str2;
            }
            if (str3 == null) {
                i0Var.j0(-2130831170);
                i0Var.s(false);
            } else {
                com.swiggy.assure.v1.x0.t(i0Var, -2130831169, nVar, 10.0f, i0Var);
                com.facebook.internal.x.g(str3, textStyleV2, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.ui.tooling.a(i2, 5, str, str2);
        }
    }
}
