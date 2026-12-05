package in.swiggy.address.formV2.ui;

import android.view.View;
import androidx.compose.animation.o1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.j2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.s0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class w {
    /* JADX WARN: Code duplicated, block: B:117:0x0386  */
    /* JADX WARN: Code duplicated, block: B:118:0x0388  */
    /* JADX WARN: Code duplicated, block: B:122:0x0391  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:130:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:133:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:134:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:138:0x03db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r22v12, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    public static final void a(in.swiggy.address.formV2.statemanagers.a aVar, in.swiggy.address.formV2.statemanagers.i iVar, in.swiggy.address.formV2.statemanagers.f fVar, in.swiggy.address.formV2.statemanagers.p pVar, in.swiggy.address.formV2.statemanagers.c cVar, in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar, in.swiggy.address.formV2.statemanagers.k kVar, in.swiggy.address.formV2.actionHandler.b bVar, kotlinx.coroutines.flow.g0 g0Var, PoiLabellingXpVariant poiLabellingXpVariant, androidx.compose.runtime.m mVar, int i2) {
        ?? r4;
        g0 g0Var2;
        long jR0;
        Object obj;
        androidx.compose.ui.e eVar;
        Object addressFormScreenContentKt$AddressFormScreenContent$2$1$1;
        w0 w0Var;
        int i3;
        boolean z;
        l lVar;
        g0 g0Var3;
        int i4;
        w0 w0Var2;
        int i5;
        in.swiggy.address.formV2.actionHandler.b bVar2;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.n nVar2;
        w0 w0Var3;
        androidx.compose.ui.n nVar3;
        View view;
        ?? r13;
        boolean z2;
        ?? r5;
        w0 w0Var4;
        androidx.compose.ui.n nVar4;
        l lVar2;
        List list;
        i0 i0Var;
        boolean z3;
        boolean z4;
        i0 i0Var2;
        Object obj2;
        Object addressFormScreenContentKt$AddressFormScreenContent$2$2$1$1;
        boolean z5;
        Object obj3;
        boolean z6;
        Object obj4;
        boolean z7;
        Object obj5;
        aVar.getClass();
        kVar.getClass();
        bVar.getClass();
        g0Var.getClass();
        poiLabellingXpVariant.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-924928455);
        int i6 = i2 | (i0Var3.g(aVar) ? 4 : 2) | (i0Var3.g(iVar) ? 32 : 16) | (i0Var3.g(fVar) ? 256 : 128) | (i0Var3.g(pVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.g(cVar) ? 16384 : 8192) | (i0Var3.g(dVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var3.g(kVar) ? 1048576 : 524288) | (i0Var3.g(bVar) ? 8388608 : 4194304) | (i0Var3.i(g0Var) ? 67108864 : 33554432) | (i0Var3.e(poiLabellingXpVariant.ordinal()) ? 536870912 : 268435456);
        if (i0Var3.Z(i6 & 1, (i6 & 306783379) != 306783378)) {
            l2 l2VarF = f2.f(i0Var3);
            Object objU = i0Var3.U();
            w0 w0Var5 = androidx.compose.runtime.l.f6605a;
            Object obj6 = objU;
            if (objU == w0Var5) {
                l lVar3 = new l();
                i0Var3.t0(lVar3);
                obj6 = lVar3;
            }
            l lVar4 = (l) obj6;
            h1 h1VarN = in.swiggy.android.nux.loginlimit.h.N(i0Var3);
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var3.k(i1.f8067i);
            View view2 = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean z8 = (i6 & 1879048192) == 536870912;
            Object objU2 = i0Var3.U();
            View view3 = view2;
            if (z8 || objU2 == w0Var5) {
                int i7 = v.f28321a[poiLabellingXpVariant.ordinal()];
                if (i7 == 1) {
                    g0Var2 = new g0(kotlin.collections.a0.j(SlotType.RECEIVER_DETAILS, SlotType.LOCATION_DETAILS, SlotType.BUILDING_PHOTO, SlotType.DELIVERY_INSTRUCTIONS), false);
                } else if (i7 == 2) {
                    g0Var2 = new g0(kotlin.collections.a0.j(SlotType.LOCATION_DETAILS, SlotType.PHOTOS_AND_INSTRUCTIONS, SlotType.RECEIVER_DETAILS), true);
                } else {
                    if (i7 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    g0Var2 = new g0(kotlin.collections.a0.j(SlotType.LOCATION_DETAILS, SlotType.RECEIVER_DETAILS, SlotType.PHOTOS_AND_INSTRUCTIONS), true);
                }
                objU2 = g0Var2;
                i0Var3.t0(objU2);
            }
            g0 g0Var4 = (g0) objU2;
            if (in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var3.k(in.swiggy.android.composer.common.s.f37745a))) {
                i0Var3.j0(1967654039);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                jR0 = wVar.K1();
                i0Var3.s(false);
            } else {
                i0Var3.j0(1967709715);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                jR0 = wVar2.r0();
                i0Var3.s(false);
            }
            long j2 = jR0;
            Boolean bool = (Boolean) h1VarN.getValue();
            bool.getClass();
            boolean zG = i0Var3.g(h1VarN) | i0Var3.i(jVar);
            Object objU3 = i0Var3.U();
            Object obj7 = objU3;
            if (zG || objU3 == w0Var5) {
                AddressFormScreenContentKt$AddressFormScreenContent$1$1 addressFormScreenContentKt$AddressFormScreenContent$1$1 = new AddressFormScreenContentKt$AddressFormScreenContent$1$1(jVar, h1VarN, null);
                i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$1$1);
                obj7 = addressFormScreenContentKt$AddressFormScreenContent$1$1;
            }
            androidx.compose.runtime.j.g(i0Var3, bool, (Function2) obj7);
            j.a(lVar4, l2VarF, g0Var, i0Var3, (i6 >> 18) & 896);
            Object objU4 = i0Var3.U();
            if (objU4 == w0Var5) {
                androidx.compose.runtime.a0 a0VarH = androidx.compose.runtime.t.h(new j2(l2VarF, 2));
                i0Var3.t0(a0VarH);
                obj = a0VarH;
            } else {
                obj = objU4;
            }
            y2 y2Var = (y2) obj;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = z2.i(z2.k(androidx.compose.foundation.p.d(nVar5, j2, u0Var).then(n2.f3607c)));
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function5);
            boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
            int i8 = i6 & 29360128;
            boolean z9 = i8 == 8388608;
            Object objU5 = i0Var3.U();
            if (z9 || objU5 == w0Var5) {
                eVar = eVar2;
                w0Var = w0Var5;
                i3 = i8;
                z = true;
                addressFormScreenContentKt$AddressFormScreenContent$2$1$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$1$1(0, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onBackPressed", "onBackPressed()V", 0);
                i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$1$1);
            } else {
                addressFormScreenContentKt$AddressFormScreenContent$2$1$1 = objU5;
                eVar = eVar2;
                i3 = i8;
                w0Var = w0Var5;
                z = true;
            }
            boolean z10 = g0Var4.b;
            List<SlotType> list2 = g0Var4.f28253a;
            boolean z11 = z;
            b(aVar, zBooleanValue, (Function0) ((kotlin.reflect.f) addressFormScreenContentKt$AddressFormScreenContent$2$1$1), !z10, i0Var3, i6 & 14);
            androidx.compose.ui.q qVarH = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(f2.g(new r1(1.0f, z11), l2VarF, z11)));
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar2, eVar, i0Var3, 0);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarH);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function1);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function5);
            if (g0Var4.b) {
                lVar = lVar4;
                list2 = list2;
                g0Var3 = g0Var4;
                view3 = view3;
                i4 = i3;
                w0Var2 = w0Var;
                i5 = 8388608;
                i0Var3.j0(-1649022891);
            } else {
                i0Var3.j0(-191522517);
                androidx.compose.ui.q qVarG = j.g(androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar4, AddressFormFocusField.RECEIVER_DETAILS);
                i4 = i3;
                i5 = 8388608;
                boolean z12 = i4 != 8388608 ? false : z11;
                Object objU6 = i0Var3.U();
                if (z12) {
                    w0Var2 = w0Var;
                } else {
                    w0Var2 = w0Var;
                    if (objU6 != w0Var2) {
                        addressFormScreenContentKt$AddressFormScreenContent$2$2$1$1 = objU6;
                        lVar = lVar4;
                        g0Var3 = g0Var4;
                    }
                    Function0 function6 = (Function0) ((kotlin.reflect.f) addressFormScreenContentKt$AddressFormScreenContent$2$2$1$1);
                    if (i4 != 8388608) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    Object objU7 = i0Var3.U();
                    obj3 = objU7;
                    if (z5 || objU7 == w0Var2) {
                        AddressFormScreenContentKt$AddressFormScreenContent$2$2$2$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$2$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$2$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                        i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$2$1);
                        obj3 = addressFormScreenContentKt$AddressFormScreenContent$2$2$2$1;
                    }
                    Function1 function7 = (Function1) ((kotlin.reflect.f) obj3);
                    if (i4 != 8388608) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    Object objU8 = i0Var3.U();
                    obj4 = objU8;
                    if (z6 || objU8 == w0Var2) {
                        AddressFormScreenContentKt$AddressFormScreenContent$2$2$3$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$3$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$3$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                        i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$3$1);
                        obj4 = addressFormScreenContentKt$AddressFormScreenContent$2$2$3$1;
                    }
                    Function1 function8 = (Function1) ((kotlin.reflect.f) obj4);
                    if (i4 != 8388608) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    Object objU9 = i0Var3.U();
                    obj5 = objU9;
                    if (z7 || objU9 == w0Var2) {
                        AddressFormScreenContentKt$AddressFormScreenContent$2$2$4$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$4$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$4$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                        i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$4$1);
                        obj5 = addressFormScreenContentKt$AddressFormScreenContent$2$2$4$1;
                    }
                    j.d(qVarG, iVar, pVar, false, function6, function7, function8, (Function1) ((kotlin.reflect.f) obj5), false, i0Var3, (i6 & 112) | ((i6 >> 3) & 896), 264);
                }
                g0Var3 = g0Var4;
                lVar = lVar4;
                addressFormScreenContentKt$AddressFormScreenContent$2$2$1$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$1$1(0, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onCheckboxClick", "onCheckboxClick()V", 0);
                i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$1$1);
                Function0 function9 = (Function0) ((kotlin.reflect.f) addressFormScreenContentKt$AddressFormScreenContent$2$2$1$1);
                if (i4 != 8388608) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                Object objU10 = i0Var3.U();
                obj3 = objU10;
                if (z5) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$2$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$2$2 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$2$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$2$2);
                    obj3 = addressFormScreenContentKt$AddressFormScreenContent$2$2$2$2;
                } else {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$2$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$2$3 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$2$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$2$3);
                    obj3 = addressFormScreenContentKt$AddressFormScreenContent$2$2$2$3;
                }
                Function1 function10 = (Function1) ((kotlin.reflect.f) obj3);
                if (i4 != 8388608) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                Object objU11 = i0Var3.U();
                obj4 = objU11;
                if (z6) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$3$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$3$2 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$3$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$3$2);
                    obj4 = addressFormScreenContentKt$AddressFormScreenContent$2$2$3$2;
                } else {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$3$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$3$3 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$3$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$3$3);
                    obj4 = addressFormScreenContentKt$AddressFormScreenContent$2$2$3$3;
                }
                Function1 function11 = (Function1) ((kotlin.reflect.f) obj4);
                if (i4 != 8388608) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                Object objU12 = i0Var3.U();
                obj5 = objU12;
                if (z7) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$4$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$4$2 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$4$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$4$2);
                    obj5 = addressFormScreenContentKt$AddressFormScreenContent$2$2$4$2;
                } else {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$4$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$4$3 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$4$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$4$3);
                    obj5 = addressFormScreenContentKt$AddressFormScreenContent$2$2$4$3;
                }
                j.d(qVarG, iVar, pVar, false, function9, function10, function11, (Function1) ((kotlin.reflect.f) obj5), false, i0Var3, (i6 & 112) | ((i6 >> 3) & 896), 264);
            }
            i0Var3.v();
            if (g0Var3.a()) {
                bVar2 = bVar;
                nVar = nVar5;
                i0Var3.j0(-1649022891);
            } else {
                i0Var3.j0(-191497404);
                nVar = nVar5;
                androidx.compose.ui.q qVarG2 = j.g(androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar, AddressFormFocusField.LOCATION_DETAILS);
                boolean z13 = i4 == i5;
                Object objU13 = i0Var3.U();
                if (z13 || objU13 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$5$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$5$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$5$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$5$1);
                    objU13 = addressFormScreenContentKt$AddressFormScreenContent$2$2$5$1;
                }
                Function1 function12 = (Function1) ((kotlin.reflect.f) objU13);
                boolean z14 = i4 == i5;
                Object objU14 = i0Var3.U();
                if (z14 || objU14 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$6$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$6$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$6$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$6$1);
                    objU14 = addressFormScreenContentKt$AddressFormScreenContent$2$2$6$1;
                }
                Function1 function13 = (Function1) ((kotlin.reflect.f) objU14);
                boolean z15 = i4 == i5;
                Object objU15 = i0Var3.U();
                if (z15 || objU15 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$7$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$7$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$7$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$7$1);
                    objU15 = addressFormScreenContentKt$AddressFormScreenContent$2$2$7$1;
                }
                Function1 function14 = (Function1) ((kotlin.reflect.f) objU15);
                boolean z16 = i4 == i5;
                Object objU16 = i0Var3.U();
                if (z16 || objU16 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$8$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$8$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$8$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTabSelected", "onTabSelected(Lin/swiggy/android/addresskit/models/AddressTag;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$8$1);
                    objU16 = addressFormScreenContentKt$AddressFormScreenContent$2$2$8$1;
                }
                Function1 function15 = (Function1) ((kotlin.reflect.f) objU16);
                boolean z17 = i4 == i5;
                Object objU17 = i0Var3.U();
                if (z17 || objU17 == w0Var2) {
                    bVar2 = bVar;
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$9$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$9$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$9$1(0, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onAreaChangeClick", "onAreaChangeClick()V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$9$1);
                    objU17 = addressFormScreenContentKt$AddressFormScreenContent$2$2$9$1;
                } else {
                    bVar2 = bVar;
                }
                Function0 function16 = (Function0) ((kotlin.reflect.f) objU17);
                int i9 = i6 >> 3;
                j.b(qVarG2, fVar, pVar, true, function12, function13, function14, function15, function16, false, i0Var3, (i9 & 112) | 805309440 | (i9 & 896));
            }
            i0Var3.v();
            if (g0Var3.a()) {
                nVar2 = nVar;
                i0Var3.j0(-1649022891);
            } else {
                i0Var3.j0(-191468020);
                nVar2 = nVar;
                com.payu.otpparser.d.b(j.g(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar, AddressFormFocusField.BUILDING_PHOTO), dVar, bVar2, i0Var3, ((i6 >> 12) & 112) | ((i6 >> 15) & 896));
            }
            i0Var3.v();
            if (g0Var3.a()) {
                nVar2 = nVar2;
                i0Var3.j0(-1649022891);
            } else {
                i0Var3.j0(-191453013);
                androidx.compose.ui.q qVarG3 = j.g(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar, AddressFormFocusField.DELIVERY_INSTRUCTIONS);
                boolean z18 = i4 == i5;
                Object objU18 = i0Var3.U();
                if (z18 || objU18 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$10$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$10$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$10$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$10$1);
                    obj2 = addressFormScreenContentKt$AddressFormScreenContent$2$2$10$1;
                } else {
                    obj2 = objU18;
                }
                Function1 function17 = (Function1) ((kotlin.reflect.f) obj2);
                boolean z19 = i4 == i5;
                Object objU19 = i0Var3.U();
                Object obj8 = objU19;
                if (z19 || objU19 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$11$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$11$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$11$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$11$1);
                    obj8 = addressFormScreenContentKt$AddressFormScreenContent$2$2$11$1;
                }
                Function1 function18 = (Function1) ((kotlin.reflect.f) obj8);
                boolean z20 = i4 == i5;
                Object objU20 = i0Var3.U();
                Object obj9 = objU20;
                if (z20 || objU20 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$12$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$12$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$12$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$12$1);
                    obj9 = addressFormScreenContentKt$AddressFormScreenContent$2$2$12$1;
                }
                Function1 function19 = (Function1) ((kotlin.reflect.f) obj9);
                boolean z21 = i4 == i5;
                Object objU21 = i0Var3.U();
                Object obj10 = objU21;
                if (z21 || objU21 == w0Var2) {
                    AddressFormScreenContentKt$AddressFormScreenContent$2$2$13$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$13$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$13$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onVoiceAction", "onVoiceAction(Lin/swiggy/address/formV2/ui/voice/VoiceRecordingAction;)V", 0);
                    i0Var3.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$13$1);
                    obj10 = addressFormScreenContentKt$AddressFormScreenContent$2$2$13$1;
                }
                h.a(qVarG3, cVar, function17, function18, function19, (Function1) ((kotlin.reflect.f) obj10), i0Var3, (i6 >> 9) & 112);
            }
            i0Var3.v();
            boolean zA = g0Var3.a();
            float f2 = 16.0f;
            int i10 = 1043118094;
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (zA) {
                i0Var3.j0(-1639231076);
                i0 i0Var4 = i0Var3;
                for (SlotType slotType : list2) {
                    float f4 = slotType == ((SlotType) list2.get(0)) ? f3 : 20.0f;
                    int i11 = v.b[slotType.ordinal()];
                    if (i11 != 1) {
                        if (i11 == 2) {
                            w0Var4 = w0Var2;
                            androidx.compose.ui.n nVar6 = nVar2;
                            lVar2 = lVar;
                            i0 i0Var5 = i0Var4;
                            list = list2;
                            i0Var5.j0(-820518691);
                            nVar4 = nVar6;
                            androidx.compose.ui.q qVarG4 = j.g(androidx.compose.foundation.layout.k.o(nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar2, AddressFormFocusField.LOCATION_DETAILS);
                            boolean z22 = i4 == i5;
                            Object objU22 = i0Var5.U();
                            if (z22 || objU22 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$5$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$5$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$5$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                                i0Var5.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$5$1);
                                objU22 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$5$1;
                            }
                            Function1 function20 = (Function1) ((kotlin.reflect.f) objU22);
                            boolean z23 = i4 == i5;
                            Object objU23 = i0Var5.U();
                            if (z23 || objU23 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$6$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$6$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$6$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                                i0Var5.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$6$1);
                                objU23 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$6$1;
                            }
                            Function1 function21 = (Function1) ((kotlin.reflect.f) objU23);
                            boolean z24 = i4 == i5;
                            Object objU24 = i0Var5.U();
                            if (z24 || objU24 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$7$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$7$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$7$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                                i0Var5.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$7$1);
                                objU24 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$7$1;
                            }
                            Function1 function22 = (Function1) ((kotlin.reflect.f) objU24);
                            boolean z25 = i4 == i5;
                            Object objU25 = i0Var5.U();
                            if (z25 || objU25 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$8$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$8$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$8$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTabSelected", "onTabSelected(Lin/swiggy/android/addresskit/models/AddressTag;)V", 0);
                                i0Var5.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$8$1);
                                objU25 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$8$1;
                            }
                            Function1 function23 = (Function1) ((kotlin.reflect.f) objU25);
                            boolean z26 = i4 == i5;
                            Object objU26 = i0Var5.U();
                            if (z26 || objU26 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$9$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$9$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$9$1(0, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onAreaChangeClick", "onAreaChangeClick()V", 0);
                                i0Var5.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$9$1);
                                objU26 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$9$1;
                            }
                            int i12 = i6 >> 3;
                            j.b(qVarG4, fVar, pVar, false, function20, function21, function22, function23, (Function0) ((kotlin.reflect.f) objU26), true, i0Var5, (i12 & 112) | 805309440 | (i12 & 896));
                            i0Var5.v();
                            i0Var = i0Var5;
                        } else if (i11 == 3) {
                            w0Var4 = w0Var2;
                            nVar4 = nVar2;
                            lVar2 = lVar;
                            i0 i0Var6 = i0Var4;
                            list = list2;
                            view3 = view3;
                            i0Var6.j0(-820482863);
                            com.payu.otpparser.d.b(j.g(androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar2, AddressFormFocusField.BUILDING_PHOTO), dVar, bVar, i0Var6, ((i6 >> 12) & 112) | ((i6 >> 15) & 896));
                            i0Var6.v();
                        } else if (i11 == 4) {
                            w0Var4 = w0Var2;
                            androidx.compose.ui.n nVar7 = nVar2;
                            lVar2 = lVar;
                            i0 i0Var7 = i0Var4;
                            i0Var7.j0(-820463756);
                            nVar4 = nVar7;
                            androidx.compose.ui.q qVarG5 = j.g(androidx.compose.foundation.layout.k.o(nVar7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar2, AddressFormFocusField.DELIVERY_INSTRUCTIONS);
                            boolean z27 = i4 == i5;
                            Object objU27 = i0Var7.U();
                            if (z27 || objU27 == w0Var4) {
                                list = list2;
                                i0 i0Var8 = i0Var7;
                                z3 = false;
                                z4 = true;
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$10$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$10$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$10$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                                i0Var8.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$10$1);
                                objU27 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$10$1;
                                i0Var2 = i0Var8;
                            } else {
                                i0Var2 = i0Var7;
                                list = list2;
                                z3 = false;
                                z4 = true;
                            }
                            Function1 function24 = (Function1) ((kotlin.reflect.f) objU27);
                            boolean z28 = i4 != i5 ? z3 : z4;
                            Object objU28 = i0Var2.U();
                            if (z28 || objU28 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$11$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$11$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$11$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                                i0Var2.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$11$1);
                                objU28 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$11$1;
                            }
                            Function1 function25 = (Function1) ((kotlin.reflect.f) objU28);
                            boolean z29 = i4 != i5 ? z3 : z4;
                            Object objU29 = i0Var2.U();
                            if (z29 || objU29 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$12$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$12$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$12$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                                i0Var2.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$12$1);
                                objU29 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$12$1;
                            }
                            Function1 function26 = (Function1) ((kotlin.reflect.f) objU29);
                            boolean z30 = i4 != i5 ? z3 : z4;
                            Object objU30 = i0Var2.U();
                            if (z30 || objU30 == w0Var4) {
                                AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$13$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$13$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$13$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onVoiceAction", "onVoiceAction(Lin/swiggy/address/formV2/ui/voice/VoiceRecordingAction;)V", 0);
                                i0Var2.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$13$1);
                                objU30 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$13$1;
                            }
                            h.a(qVarG5, cVar, function24, function25, function26, (Function1) ((kotlin.reflect.f) objU30), i0Var2, (i6 >> 9) & 112);
                            i0Var2.v();
                            i0Var = i0Var2;
                        } else {
                            if (i11 != 5) {
                                i0 i0Var9 = i0Var4;
                                i0Var9.j0(-820550773);
                                i0Var9.v();
                                throw new NoWhenBranchMatchedException();
                            }
                            i0Var4.j0(336336882);
                            i0Var4.j0(i10);
                            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var4.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                            i0Var4.s(false);
                            d0Var.getClass();
                            w0Var4 = w0Var2;
                            view3 = view3;
                            lVar2 = lVar;
                            j.c(j.g(j.g(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(f2, f3, 2, nVar2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar, AddressFormFocusField.DELIVERY_INSTRUCTIONS), lVar, AddressFormFocusField.BUILDING_PHOTO), dVar, bVar, cVar, i0Var4, ((i6 >> 15) & 896) | ((i6 >> 12) & 112) | ((i6 >> 3) & 7168));
                            i0Var4.v();
                            list = list2;
                            nVar4 = nVar2;
                        }
                        i0Var4 = i0Var;
                    } else {
                        w0Var4 = w0Var2;
                        nVar4 = nVar2;
                        lVar2 = lVar;
                        i0 i0Var10 = i0Var4;
                        list = list2;
                        view3 = view3;
                        i0Var10.j0(332678076);
                        androidx.compose.ui.q qVarG6 = j.g(androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), lVar2, AddressFormFocusField.RECEIVER_DETAILS);
                        boolean z31 = i4 == i5;
                        Object objU31 = i0Var10.U();
                        if (z31 || objU31 == w0Var4) {
                            AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$1$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$1$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$1$1(0, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onCheckboxClick", "onCheckboxClick()V", 0);
                            i0Var10.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$1$1);
                            objU31 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$1$1;
                        }
                        kotlin.reflect.f fVar2 = (kotlin.reflect.f) objU31;
                        boolean z32 = i4 == i5;
                        Object objU32 = i0Var10.U();
                        if (z32 || objU32 == w0Var4) {
                            AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$2$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$2$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$2$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                            i0Var10.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$2$1);
                            objU32 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$2$1;
                        }
                        kotlin.reflect.f fVar3 = (kotlin.reflect.f) objU32;
                        boolean z33 = i4 == i5;
                        Object objU33 = i0Var10.U();
                        if (z33 || objU33 == w0Var4) {
                            AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$3$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$3$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$3$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                            i0Var10.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$3$1);
                            objU33 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$3$1;
                        }
                        kotlin.reflect.f fVar4 = (kotlin.reflect.f) objU33;
                        boolean z34 = i4 == i5;
                        Object objU34 = i0Var10.U();
                        if (z34 || objU34 == w0Var4) {
                            AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$4$1 addressFormScreenContentKt$AddressFormScreenContent$2$2$14$4$1 = new AddressFormScreenContentKt$AddressFormScreenContent$2$2$14$4$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                            i0Var10.t0(addressFormScreenContentKt$AddressFormScreenContent$2$2$14$4$1);
                            objU34 = addressFormScreenContentKt$AddressFormScreenContent$2$2$14$4$1;
                        }
                        j.d(qVarG6, iVar, pVar, true, (Function0) fVar2, (Function1) fVar3, (Function1) fVar4, (Function1) ((kotlin.reflect.f) objU34), true, i0Var10, (i6 & 112) | 100666368 | ((i6 >> 3) & 896), 0);
                        i0Var4 = i0Var10;
                        i0Var4.v();
                    }
                    lVar = lVar2;
                    w0Var2 = w0Var4;
                    view3 = view3;
                    list2 = list;
                    nVar2 = nVar4;
                    f2 = 16.0f;
                    i10 = 1043118094;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i0Var4 = i0Var4;
                }
                w0Var3 = w0Var2;
                nVar3 = nVar2;
                view = view3;
                r13 = 0;
                z2 = true;
                r5 = i0Var4;
            } else {
                w0Var3 = w0Var2;
                nVar3 = nVar2;
                view = view3;
                r13 = 0;
                z2 = true;
                i0Var3.j0(-1649022891);
                r5 = i0Var3;
            }
            r5.v();
            h1 h1VarD = androidx.compose.runtime.t.d(kVar.f28049a, r5, r13);
            boolean zH = r5.h(((Boolean) h1VarD.getValue()).booleanValue());
            Object objU35 = r5.U();
            if (zH || objU35 == w0Var3) {
                objU35 = ((Boolean) h1VarD.getValue()).booleanValue() ? in.swiggy.android.dls.compose.superbutton.e.f44492a : in.swiggy.android.dls.compose.superbutton.d.f44487a;
                r5.t0(objU35);
            }
            in.swiggy.android.dls.compose.superbutton.f fVar5 = (in.swiggy.android.dls.compose.superbutton.f) objU35;
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            int i13 = (r5.i(view) ? 1 : 0) | (i4 != i5 ? r13 : z2);
            Object objU36 = r5.U();
            Object obj11 = objU36;
            if (i13 != 0 || objU36 == w0Var3) {
                o oVar2 = new o(3, view, bVar);
                r5.t0(oVar2);
                obj11 = oVar2;
            }
            in.swiggy.android.dls.compose.superbutton.y yVar = new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, fVar5, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, "Save Address", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj11, 1792);
            r5.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) r5.k(z2Var);
            r5.s(r13);
            d0Var2.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            r5.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) r5.k(z2Var);
            r5.s(r13);
            d0Var3.getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarO);
            r5.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var4 = (in.swiggy.android.dls.compose.theme.d0) r5.k(z2Var);
            r5.s(r13);
            d0Var4.getClass();
            androidx.compose.ui.q qVarL = in.swiggy.android.menu.header.s.l(androidx.compose.foundation.layout.k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), "save_address_button");
            Object objU37 = r5.U();
            Object obj12 = objU37;
            if (objU37 == w0Var3) {
                com.mixpanel.android.sessionreplay.models.a aVar2 = new com.mixpanel.android.sessionreplay.models.a(12);
                r5.t0(aVar2);
                obj12 = aVar2;
            }
            in.swiggy.android.instamart_widgets.di.b.i(yVar, h2.g(androidx.compose.ui.semantics.r.b(qVarL, false, (Function1) obj12), "save_address_button"), null, null, null, null, r5, 0, 60);
            r5.u();
            r5.u();
            r4 = r5;
        } else {
            bVar = bVar;
            i0Var3.c0();
            r4 = i0Var3;
        }
        y1 y1VarW = r4.w();
        if (y1VarW != null) {
            y1VarW.e(new u(aVar, iVar, fVar, pVar, cVar, dVar, kVar, bVar, g0Var, poiLabellingXpVariant, i2, 0));
        }
    }

    public static final void b(in.swiggy.address.formV2.statemanagers.a aVar, final boolean z, final Function0 function0, final boolean z2, androidx.compose.runtime.m mVar, int i2) {
        long jA;
        aVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1223809012);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            final float fD = z2.h(com.moengage.core.internal.utils.a.q(i0Var).f3698g, i0Var).d();
            final View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            final boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(in.swiggy.android.composer.common.s.f37745a));
            final h1 h1VarD = androidx.compose.runtime.t.d(aVar.f27910a, i0Var, 0);
            final h1 h1VarD2 = androidx.compose.runtime.t.d(aVar.b, i0Var, 0);
            if (z2 || z) {
                i0Var.j0(-740556955);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(-740554841);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jA = wVar.r0();
                i0Var.s(false);
            }
            y2 y2VarA = o1.a(jA, androidx.compose.animation.core.c.i(0, 0, null, 7), null, i0Var, 48, 12);
            i0Var = i0Var;
            kotlin.jvm.internal.u.b(com.facebook.appevents.codeless.i.L(n2.e(androidx.compose.ui.n.b, 1.0f), 2.0f), null, ((androidx.compose.ui.graphics.a0) y2VarA.getValue()).f7017a, 0L, null, z ? 4.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-740572624, new Function2() { // from class: in.swiggy.address.formV2.ui.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        float f2 = fD + 24.0f;
                        com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                        androidx.compose.ui.q qVarG = n2.g(com.swiggy.gandalf.widgets.v2.h.j(i0Var2, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 5), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), 30.0f);
                        i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var2, 54);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarG);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function2 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                        Function2 function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function4 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                        Function1 function5 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function5);
                        Function2 function6 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
                        androidx.compose.ui.q qVarO = n2.o(nVar, 30.0f);
                        View view2 = view;
                        boolean zI = i0Var2.i(view2);
                        Function0 function7 = function0;
                        boolean zG = zI | i0Var2.g(function7);
                        Object objU = i0Var2.U();
                        if (zG || objU == androidx.compose.runtime.l.f6605a) {
                            objU = new o(2, view2, function7);
                            i0Var2.t0(objU);
                        }
                        androidx.compose.ui.q qVarV = in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU);
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarV);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                        androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                        androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e);
                        in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                            in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Back", qVarA, zF ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : null, false, i0Var2, 48, 16);
                        i0Var2.s(true);
                        i0Var2.j0(-229944574);
                        androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
                        dVar.b(androidx.compose.ui.text.i.a((String) h1VarD.getValue(), new s0(com.google.android.gms.dynamite.f.b0(i0Var2).B(), 0L, androidx.compose.ui.text.font.t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530), null));
                        boolean z3 = z2;
                        if (z3) {
                            i0Var2.j0(-1957562231);
                            dVar.b(androidx.compose.ui.text.i.a(" | ", new s0(com.google.android.gms.dynamite.f.b0(i0Var2).M1(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), null));
                            dVar.b(androidx.compose.ui.text.i.a((String) h1VarD2.getValue(), new s0(com.google.android.gms.dynamite.f.b0(i0Var2).M1(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), null));
                        } else {
                            i0Var2.j0(-1962997895);
                        }
                        i0Var2.s(false);
                        androidx.compose.ui.text.h hVarJ = dVar.j();
                        i0Var2.s(false);
                        if (z3 || z) {
                            i0Var2.j0(1462653728);
                            in.swiggy.android.commons.utils.c.q(hVarJ, com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(new r1(1.0f, true))), 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, null, com.google.android.gms.dynamite.f.r0(i0Var2).v, false, i0Var2, 0, 3120, 382972);
                            i0Var2 = i0Var2;
                        } else {
                            i0Var2.j0(1456608790);
                        }
                        i0Var2.s(false);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1572870, 26);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(aVar, z, function0, z2, i2);
        }
    }
}
