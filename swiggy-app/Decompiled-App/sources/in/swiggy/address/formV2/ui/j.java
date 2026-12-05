package in.swiggy.address.formV2.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.d1;
import androidx.compose.animation.core.k2;
import androidx.compose.animation.core.x0;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.android.dw.schema.properties.g1;
import in.swiggy.address.formV2.ui.voice.VoiceRecordingAction;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.feature.address.model.TowerInfo;
import in.swiggy.dls.componentkit.checkbox.DlsCheckBoxSize;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f28256a = new androidx.compose.runtime.internal.f(new g1(22), false, 163891658);

    public static final void a(l lVar, l2 l2Var, kotlinx.coroutines.flow.g0 g0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        lVar.getClass();
        l2Var.getClass();
        g0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1233866248);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(l2Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(g0Var) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            boolean zI = i0Var.i(g0Var) | (i4 == 4);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$1$1(g0Var, lVar, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, g0Var, (Function2) objU);
            AddressFormFocusField addressFormFocusField = (AddressFormFocusField) ((w2) lVar.f28265i).getValue();
            int i5 = ((s2) lVar.f28258a).i();
            int i6 = ((s2) lVar.b).i();
            int i7 = ((s2) lVar.f28259c).i();
            int i8 = ((s2) lVar.f28260d).i();
            Boolean bool = (Boolean) ((w2) lVar.f28261e).getValue();
            bool.booleanValue();
            Boolean bool2 = (Boolean) ((w2) lVar.f28262f).getValue();
            bool2.booleanValue();
            Boolean bool3 = (Boolean) ((w2) lVar.f28263g).getValue();
            bool3.booleanValue();
            Boolean bool4 = (Boolean) ((w2) lVar.f28264h).getValue();
            bool4.booleanValue();
            Object[] objArr = {addressFormFocusField, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), bool, bool2, bool3, bool4};
            boolean zE = (i4 == 4) | i0Var.e(addressFormFocusField == null ? -1 : addressFormFocusField.ordinal()) | ((i3 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zE || objU2 == w0Var) {
                objU2 = new AddressFormInitialScrollHandlerKt$AddressFormInitialScrollHandler$2$1(addressFormFocusField, lVar, l2Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU2, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(lVar, l2Var, g0Var, i2, 16);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, final in.swiggy.address.formV2.statemanagers.f fVar, final in.swiggy.address.formV2.statemanagers.p pVar, boolean z, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function0, boolean z2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        int i3;
        boolean z3;
        Function1 function5;
        Function1 function6;
        Function1 function7;
        Function1 function8;
        Function0 function9;
        boolean z4;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(213199106);
        if ((i2 & 6) == 0) {
            qVar2 = qVar;
            i3 = (i0Var.g(qVar2) ? 4 : 2) | i2;
        } else {
            qVar2 = qVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(pVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            z3 = z;
            i3 |= i0Var.h(z3) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            z3 = z;
        }
        if ((i2 & 24576) == 0) {
            function5 = function1;
            i3 |= i0Var.i(function5) ? 16384 : 8192;
        } else {
            function5 = function1;
        }
        if ((196608 & i2) == 0) {
            function6 = function2;
            i3 |= i0Var.i(function6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            function6 = function2;
        }
        if ((1572864 & i2) == 0) {
            function7 = function3;
            i3 |= i0Var.i(function7) ? 1048576 : 524288;
        } else {
            function7 = function3;
        }
        if ((12582912 & i2) == 0) {
            function8 = function4;
            i3 |= i0Var.i(function8) ? 8388608 : 4194304;
        } else {
            function8 = function4;
        }
        if ((100663296 & i2) == 0) {
            function9 = function0;
            i3 |= i0Var.i(function9) ? 67108864 : 33554432;
        } else {
            function9 = function0;
        }
        if ((805306368 & i2) == 0) {
            z4 = z2;
            i3 |= i0Var.h(z4) ? 536870912 : 268435456;
        } else {
            z4 = z2;
        }
        if (i0Var.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            final boolean z5 = z3;
            final Function1 function10 = function5;
            final Function1 function11 = function6;
            final Function1 function12 = function7;
            final Function1 function13 = function8;
            final Function0 function14 = function9;
            final boolean z6 = z4;
            in.swiggy.address.formV2.ui.common.b.b(qVar2, "Location Details", null, androidx.compose.runtime.internal.g.d(1667029781, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.m
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r13v37 */
                /* JADX WARN: Type inference failed for: r13v7 */
                /* JADX WARN: Type inference failed for: r13v8, types: [boolean, int] */
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i4;
                    int i5;
                    ?? r13;
                    boolean z7;
                    int i6;
                    boolean z8;
                    i0 i0Var2;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((androidx.compose.foundation.layout.v) obj).getClass();
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                        View view = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
                        in.swiggy.address.formV2.statemanagers.f fVar2 = fVar;
                        h1 h1VarD = androidx.compose.runtime.t.d(fVar2.f28015f, i0Var3, 0);
                        boolean zE = i0Var3.e(((AddressTag) h1VarD.getValue()).ordinal());
                        Object objU = i0Var3.U();
                        Object obj4 = androidx.compose.runtime.l.f6605a;
                        if (zE || objU == obj4) {
                            int i7 = p.f28287a[((AddressTag) h1VarD.getValue()).ordinal()];
                            if (i7 == 1) {
                                i4 = 0;
                            } else if (i7 == 2) {
                                i4 = 1;
                            } else {
                                if (i7 != 3) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                i4 = 2;
                            }
                            objU = Integer.valueOf(i4);
                            i0Var3.t0(objU);
                        }
                        int iIntValue2 = ((Number) objU).intValue();
                        Object objU2 = i0Var3.U();
                        if (objU2 == obj4) {
                            objU2 = kotlin.collections.a0.j(new in.swiggy.android.composer.common.a0("House", new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_home_filled_16dp), new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_home_outlined_16dp)), new in.swiggy.android.composer.common.a0("Office", new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_work_filled_16dp), new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_work_outlined_16dp)), new in.swiggy.android.composer.common.a0("Other", new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_filled_16dp), new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_outlined_16dp)));
                            i0Var3.t0(objU2);
                        }
                        List list = (List) objU2;
                        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, nVar);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function15 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function15);
                        } else {
                            i0Var3.w0();
                        }
                        Function2 function16 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var3, a0VarA, function16);
                        Function2 function17 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var3, kVarM, function17);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function18 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var3, numValueOf, function18);
                        Function1 function19 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var3, function19);
                        Function2 function20 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var3, qVarD, function20);
                        boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var3.k(in.swiggy.android.composer.common.s.f37745a));
                        com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                        boolean zI = i0Var3.i(view);
                        Function1 function21 = function13;
                        boolean zG = zI | i0Var3.g(function21);
                        Object objU3 = i0Var3.U();
                        if (zG || objU3 == obj4) {
                            objU3 = new b(1, view, function21);
                            i0Var3.t0(objU3);
                        }
                        View view2 = view;
                        in.swiggy.android.widget.grid.rxcards.view.di.b.v(list, iIntValue2, (Function1) objU3, qVarO, false, zF, i0Var3, 24576, 0);
                        h1 h1VarD2 = androidx.compose.runtime.t.d(fVar2.f28011a, i0Var3, 0);
                        com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                        androidx.compose.ui.n nVar2 = nVar;
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar, 12.0f, 8.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                        in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD2.getValue();
                        DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                        dlsKeyboardType.getClass();
                        in.swiggy.android.dls.compose.inputfield.model.p pVar2 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 6, 1, null);
                        Function1 function22 = function10;
                        boolean zG2 = i0Var3.g(function22);
                        Object objU4 = i0Var3.U();
                        if (zG2 || objU4 == obj4) {
                            objU4 = new d1(12, function22);
                            i0Var3.t0(objU4);
                        }
                        Function1 function23 = (Function1) objU4;
                        Function1 function24 = function11;
                        boolean zG3 = i0Var3.g(function24);
                        Object objU5 = i0Var3.U();
                        if (zG3 || objU5 == obj4) {
                            objU5 = new d1(13, function24);
                            i0Var3.t0(objU5);
                        }
                        Function1 function25 = function12;
                        in.swiggy.address.formV2.ui.common.e.c(qVarE, aVar, pVar2, function23, (Function1) objU5, function25, i0Var3, 0);
                        int i8 = 0;
                        boolean z9 = z6;
                        if (z9) {
                            i0Var3.j0(375429256);
                            h1 h1VarD3 = androidx.compose.runtime.t.d(fVar2.f28012c, i0Var3, 0);
                            com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar2, 12.0f, 8.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                            nVar2 = nVar2;
                            androidx.compose.ui.q qVarE2 = n2.e(qVarO2, 1.0f);
                            in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD3.getValue();
                            in.swiggy.android.dls.compose.inputfield.model.p pVar3 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 6, 1, null);
                            boolean zG4 = i0Var3.g(function22);
                            Object objU6 = i0Var3.U();
                            if (zG4 || objU6 == obj4) {
                                objU6 = new d1(6, function22);
                                i0Var3.t0(objU6);
                            }
                            Function1 function26 = (Function1) objU6;
                            boolean zG5 = i0Var3.g(function24);
                            Object objU7 = i0Var3.U();
                            if (zG5 || objU7 == obj4) {
                                objU7 = new d1(7, function24);
                                i0Var3.t0(objU7);
                            }
                            Function1 function27 = (Function1) objU7;
                            i5 = 367979863;
                            in.swiggy.address.formV2.ui.common.e.c(qVarE2, aVar2, pVar3, function26, function27, function25, i0Var3, 0);
                            i8 = 0;
                            r13 = 0;
                        } else {
                            i5 = 367979863;
                            r13 = 0;
                            i0Var3.j0(367979863);
                        }
                        i0Var3.s(r13);
                        h1 h1VarD4 = androidx.compose.runtime.t.d(fVar2.b, i0Var3, r13);
                        h1 h1VarD5 = androidx.compose.runtime.t.d(fVar2.f28017h, i0Var3, r13);
                        if (z9 == 0 || ((TowerInfo) h1VarD5.getValue()) == null) {
                            i0Var3.j0(981986624);
                            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                            androidx.compose.ui.n nVar3 = nVar2;
                            nVar2 = nVar3;
                            androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar3, 12.0f, 4.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                            in.swiggy.address.formV2.statemanagers.common.a aVar3 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD4.getValue();
                            in.swiggy.android.dls.compose.inputfield.model.p pVar4 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 6, 1, null);
                            boolean zG6 = i0Var3.g(function22);
                            Object objU8 = i0Var3.U();
                            if (zG6 || objU8 == obj4) {
                                objU8 = new d1(8, function22);
                                i0Var3.t0(objU8);
                            }
                            Function1 function28 = (Function1) objU8;
                            boolean zG7 = i0Var3.g(function24);
                            Object objU9 = i0Var3.U();
                            if (zG7 || objU9 == obj4) {
                                objU9 = new d1(9, function24);
                                i0Var3.t0(objU9);
                            }
                            z7 = false;
                            in.swiggy.address.formV2.ui.common.e.c(qVarE3, aVar3, pVar4, function28, (Function1) objU9, function25, i0Var3, 0);
                            i6 = 0;
                            i0Var3.s(false);
                        } else {
                            i0Var3.j0(i5);
                            i0Var3.s(r13);
                            i6 = i8;
                            z7 = false;
                        }
                        com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                        androidx.compose.ui.n nVar4 = nVar2;
                        androidx.compose.ui.q qVarE4 = n2.e(androidx.compose.foundation.layout.k.o(nVar4, 12.0f, 4.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                        androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6889l;
                        com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                        i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(z7)), fVar3, i0Var3, 48);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarE4);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function15);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, i2VarA, function16);
                        androidx.compose.runtime.j.r(i0Var3, kVarM2, function17);
                        androidx.activity.a.u(iHashCode2, i0Var3, function18, i0Var3, function19);
                        androidx.compose.runtime.j.r(i0Var3, qVarD2, function20);
                        androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h);
                        Object objU10 = i0Var3.U();
                        if (objU10 == obj4) {
                            objU10 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                            i0Var3.t0(objU10);
                        }
                        h1 h1Var = (h1) objU10;
                        h1 h1VarD6 = androidx.compose.runtime.t.d(fVar2.f28013d, i0Var3, 0);
                        h1 h1VarD7 = androidx.compose.runtime.t.d(fVar2.f28014e, i0Var3, 0);
                        r1 r1Var = new r1(1.0f, true);
                        boolean zG8 = i0Var3.g(dVar2);
                        Object objU11 = i0Var3.U();
                        if (zG8 || objU11 == obj4) {
                            objU11 = new i(1, dVar2, h1Var);
                            i0Var3.t0(objU11);
                        }
                        androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(r1Var, (Function1) objU11);
                        in.swiggy.address.formV2.statemanagers.common.a aVar4 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD6.getValue();
                        in.swiggy.android.dls.compose.inputfield.model.p pVar5 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 0, 6, 1, null);
                        Object objU12 = i0Var3.U();
                        if (objU12 == obj4) {
                            objU12 = new com.mixpanel.android.sessionreplay.models.a(10);
                            i0Var3.t0(objU12);
                        }
                        Function1 function29 = (Function1) objU12;
                        Object objU13 = i0Var3.U();
                        if (objU13 == obj4) {
                            objU13 = new com.mixpanel.android.sessionreplay.models.a(11);
                            i0Var3.t0(objU13);
                        }
                        androidx.compose.ui.n nVar5 = nVar4;
                        in.swiggy.address.formV2.ui.common.b.a(qVarH, aVar4, pVar5, function29, (Function1) objU13, new in.swiggy.android.dls.compose.inputfield.model.c(), i0Var3, 27648);
                        if (((Boolean) h1VarD7.getValue()).booleanValue()) {
                            i0Var3.j0(-1520236730);
                            int iS = dVar2.S(74.0f);
                            int iS2 = dVar2.S(((androidx.compose.ui.unit.g) h1Var.getValue()).f8729a);
                            boolean zG9 = i0Var3.g(view2.getContext()) | i0Var3.e(iS) | i0Var3.e(iS2);
                            Object objU14 = i0Var3.U();
                            if (zG9 || objU14 == obj4) {
                                Context context = view2.getContext();
                                context.getClass();
                                objU14 = in.swiggy.android.menupage.fragment.g.g(iS, iS2, context, "android/static-assets/images/address/address_change_background.png");
                                i0Var3.t0(objU14);
                            }
                            coil.request.k kVar = (coil.request.k) objU14;
                            androidx.compose.ui.q qVarP = n2.p(nVar5, 74.0f, ((androidx.compose.ui.unit.g) h1Var.getValue()).f8729a);
                            com.google.android.gms.dynamite.f.c0(i0Var3).getClass();
                            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarP, androidx.compose.foundation.shape.g.b(12.0f));
                            long jM1 = com.google.android.gms.dynamite.f.b0(i0Var3).m1();
                            com.google.android.gms.dynamite.f.c0(i0Var3).getClass();
                            androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(androidx.compose.foundation.p.f(qVarA, 1.0f, jM1, androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.gms.dynamite.f.b0(i0Var3).r0(), androidx.compose.ui.graphics.i0.b);
                            boolean zI2 = i0Var3.i(view2);
                            Function0 function30 = function14;
                            boolean zG10 = zI2 | i0Var3.g(function30);
                            Object objU15 = i0Var3.U();
                            if (zG10 || objU15 == obj4) {
                                objU15 = new o(0, view2, function30);
                                i0Var3.t0(objU15);
                            }
                            androidx.compose.ui.q qVarV = in.swiggy.android.network.interceptors.v.v(qVarD3, (Function0) objU15);
                            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode3 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarV);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function15);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, z0VarD, function16);
                            androidx.compose.runtime.j.r(i0Var3, kVarM3, function17);
                            androidx.activity.a.u(iHashCode3, i0Var3, function18, i0Var3, function19);
                            androidx.compose.runtime.j.r(i0Var3, qVarD4, function20);
                            view2 = view2;
                            coil.compose.l.a(kVar, "Change Address", n2.f3607c, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var3, 1573296, 952);
                            androidx.compose.ui.q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(nVar5, androidx.compose.ui.b.f6882e);
                            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, androidx.compose.ui.b.n, i0Var3, 48);
                            int iHashCode4 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarA2);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function15);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, a0VarA2, function16);
                            androidx.compose.runtime.j.r(i0Var3, kVarM4, function17);
                            androidx.activity.a.u(iHashCode4, i0Var3, function18, i0Var3, function19);
                            androidx.compose.runtime.j.r(i0Var3, qVarD5, function20);
                            nVar5 = nVar5;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_pin_24dp), "Change Pin", null, zF ? IconColor.COLOR_PRIMARY : IconColor.SPECIAL_BUTTON_TEXT, false, i0Var3, 48, 20);
                            com.facebook.internal.x.g(z9 ? "Edit" : "Change", TextStyleV2.BODY3_NEUTRAL_BOLD, zF ? TextColor.COLOR_PRIMARY : TextColor.SPECIAL_BUTTON_TEXT, null, 0, null, 0, false, null, false, null, null, null, i0Var3, 48, 0, 8184);
                            i0 i0Var4 = i0Var3;
                            z8 = true;
                            a1.x(i0Var4, true, true, false);
                            i0Var2 = i0Var4;
                        } else {
                            z8 = true;
                            i0Var3.j0(-1531688781);
                            i0Var3.s(false);
                            i0Var2 = i0Var3;
                        }
                        i0Var2.s(z8);
                        h1 h1VarD8 = androidx.compose.runtime.t.d(pVar.f28069a, i0Var2, 0);
                        if (z5) {
                            i0Var2.j0(982162040);
                            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                            androidx.compose.ui.q qVarE5 = n2.e(androidx.compose.foundation.layout.k.n(nVar5, 12.0f, 4.0f, r10, r10), 1.0f);
                            in.swiggy.address.formV2.statemanagers.common.a aVar5 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD8.getValue();
                            in.swiggy.android.dls.compose.inputfield.model.p pVar6 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 7, 1, null);
                            boolean zG11 = i0Var2.g(function22);
                            Object objU16 = i0Var2.U();
                            if (zG11 || objU16 == obj4) {
                                objU16 = new d1(10, function22);
                                i0Var2.t0(objU16);
                            }
                            Function1 function31 = (Function1) objU16;
                            boolean zG12 = i0Var2.g(function24);
                            Object objU17 = i0Var2.U();
                            if (zG12 || objU17 == obj4) {
                                objU17 = new d1(11, function24);
                                i0Var2.t0(objU17);
                            }
                            Function1 function32 = (Function1) objU17;
                            View view3 = view2;
                            boolean zI3 = i0Var2.i(view3) | i0Var2.g(function25);
                            Object objU18 = i0Var2.U();
                            if (zI3 || objU18 == obj4) {
                                objU18 = new b(2, view3, function25);
                                i0Var2.t0(objU18);
                            }
                            in.swiggy.address.formV2.ui.common.e.c(qVarE5, aVar5, pVar6, function31, function32, (Function1) objU18, i0Var2, i6);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(982196424);
                            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                            n1.a(i0Var2, n2.g(nVar5, r10));
                            i0Var2.s(false);
                        }
                        i0Var2.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, (i3 & 14) | 24624, 12);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n(qVar, fVar, pVar, z, function1, function2, function3, function4, function0, z2, i2);
        }
    }

    public static final void c(androidx.compose.ui.q qVar, final in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar, final in.swiggy.address.formV2.actionHandler.b bVar, final in.swiggy.address.formV2.statemanagers.c cVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z = dVar.f27934c;
        bVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1086141189);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(dVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? i0Var.g(bVar) : i0Var.i(bVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(cVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        final int i4 = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.address.formV2.ui.common.b.d(null, z ? "Photos and Instructions" : "Delivery Instructions", null, f28256a, i0Var, 3072, 5);
            if (z) {
                i0Var.j0(4458286);
                in.swiggy.address.formV2.ui.common.b.c(null, androidx.compose.runtime.internal.g.d(-1640996829, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.q
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int i6 = i5;
                        Object obj4 = dVar;
                        switch (i6) {
                            case 0:
                                in.swiggy.address.formV2.statemanagers.c cVar2 = (in.swiggy.address.formV2.statemanagers.c) obj4;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ((androidx.compose.foundation.layout.v) obj).getClass();
                                boolean z2 = (iIntValue & 17) != 16;
                                int i7 = iIntValue & 1;
                                i0 i0Var2 = (i0) mVar2;
                                if (i0Var2.Z(i7, z2)) {
                                    in.swiggy.address.formV2.actionHandler.b bVar2 = bVar;
                                    boolean zI = i0Var2.i(bVar2);
                                    Object objU = i0Var2.U();
                                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                                    if (zI || objU == w0Var) {
                                        AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                                        i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1);
                                        objU = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1;
                                    }
                                    Function1 function1 = (Function1) ((kotlin.reflect.f) objU);
                                    boolean zI2 = i0Var2.i(bVar2);
                                    Object objU2 = i0Var2.U();
                                    if (zI2 || objU2 == w0Var) {
                                        AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                                        i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1);
                                        objU2 = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1;
                                    }
                                    Function1 function2 = (Function1) ((kotlin.reflect.f) objU2);
                                    boolean zI3 = i0Var2.i(bVar2);
                                    Object objU3 = i0Var2.U();
                                    if (zI3 || objU3 == w0Var) {
                                        AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                                        i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1);
                                        objU3 = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1;
                                    }
                                    Function1 function3 = (Function1) ((kotlin.reflect.f) objU3);
                                    boolean zI4 = i0Var2.i(bVar2);
                                    Object objU4 = i0Var2.U();
                                    if (zI4 || objU4 == w0Var) {
                                        AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onVoiceAction", "onVoiceAction(Lin/swiggy/address/formV2/ui/voice/VoiceRecordingAction;)V", 0);
                                        i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1);
                                        objU4 = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1;
                                    }
                                    h.b(null, cVar2, function1, function2, function3, (Function1) ((kotlin.reflect.f) objU4), i0Var2, 0);
                                } else {
                                    i0Var2.c0();
                                }
                                break;
                            default:
                                in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar2 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.d) obj4;
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                ((androidx.compose.foundation.layout.v) obj).getClass();
                                i0 i0Var3 = (i0) mVar3;
                                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    com.payu.otpparser.d.c(null, dVar2, bVar, true, i0Var3, 3072);
                                } else {
                                    i0Var3.c0();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 48);
                i0Var.j0(1043118094);
                n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), androidx.compose.ui.n.b, 12.0f));
            } else {
                i0Var.j0(3023699);
            }
            i0Var.s(false);
            in.swiggy.address.formV2.ui.common.b.c(null, androidx.compose.runtime.internal.g.d(1442070750, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.q
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i6 = i4;
                    Object obj4 = cVar;
                    switch (i6) {
                        case 0:
                            in.swiggy.address.formV2.statemanagers.c cVar2 = (in.swiggy.address.formV2.statemanagers.c) obj4;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((androidx.compose.foundation.layout.v) obj).getClass();
                            boolean z2 = (iIntValue & 17) != 16;
                            int i7 = iIntValue & 1;
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.Z(i7, z2)) {
                                in.swiggy.address.formV2.actionHandler.b bVar2 = bVar;
                                boolean zI = i0Var2.i(bVar2);
                                Object objU = i0Var2.U();
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (zI || objU == w0Var) {
                                    AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldUpdate", "onTextFieldUpdate(Lin/swiggy/address/formV2/statemanagers/common/TextFieldUpdate;)V", 0);
                                    i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1);
                                    objU = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$1$1;
                                }
                                Function1 function1 = (Function1) ((kotlin.reflect.f) objU);
                                boolean zI2 = i0Var2.i(bVar2);
                                Object objU2 = i0Var2.U();
                                if (zI2 || objU2 == w0Var) {
                                    AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onTextFieldFocusState", "onTextFieldFocusState(Lin/swiggy/address/formV2/statemanagers/common/TextFieldFocusState;)V", 0);
                                    i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1);
                                    objU2 = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$2$1;
                                }
                                Function1 function2 = (Function1) ((kotlin.reflect.f) objU2);
                                boolean zI3 = i0Var2.i(bVar2);
                                Object objU3 = i0Var2.U();
                                if (zI3 || objU3 == w0Var) {
                                    AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/address/formV2/statemanagers/common/FieldStateRHS;)V", 0);
                                    i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1);
                                    objU3 = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$3$1;
                                }
                                Function1 function3 = (Function1) ((kotlin.reflect.f) objU3);
                                boolean zI4 = i0Var2.i(bVar2);
                                Object objU4 = i0Var2.U();
                                if (zI4 || objU4 == w0Var) {
                                    AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1 addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1 = new AddressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1(1, bVar2, in.swiggy.address.formV2.actionHandler.b.class, "onVoiceAction", "onVoiceAction(Lin/swiggy/address/formV2/ui/voice/VoiceRecordingAction;)V", 0);
                                    i0Var2.t0(addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1);
                                    objU4 = addressFormPhotosAndInstructionsKt$AddressFormPhotosAndInstructions$1$2$4$1;
                                }
                                h.b(null, cVar2, function1, function2, function3, (Function1) ((kotlin.reflect.f) objU4), i0Var2, 0);
                            } else {
                                i0Var2.c0();
                            }
                            break;
                        default:
                            in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar2 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.d) obj4;
                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            ((androidx.compose.foundation.layout.v) obj).getClass();
                            i0 i0Var3 = (i0) mVar3;
                            if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                com.payu.otpparser.d.c(null, dVar2, bVar, true, i0Var3, 3072);
                            } else {
                                i0Var3.c0();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 48);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 2, qVar, dVar, bVar, cVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0139  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void d(final androidx.compose.ui.q qVar, final in.swiggy.address.formV2.statemanagers.i iVar, final in.swiggy.address.formV2.statemanagers.p pVar, boolean z, final Function0 function0, final Function1 function1, final Function1 function2, final Function1 function3, boolean z2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        boolean z3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        final boolean z4;
        int i10;
        int i11;
        boolean z5;
        i0 i0Var;
        final boolean z6;
        y1 y1VarW;
        h1 h1VarD;
        final View view;
        final boolean zF;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2004856145);
        int i12 = (i0Var2.g(qVar) ? 4 : 2) | i2 | (i0Var2.g(iVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i12 |= i0Var2.g(pVar) ? 256 : 128;
        }
        int i13 = i3 & 8;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                z3 = z;
                i12 |= i0Var2.h(z3) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if (i0Var2.i(function0)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            int i14 = i12 | i4;
            if (i0Var2.i(function1)) {
                i5 = 131072;
            } else {
                i5 = Streams.DEFAULT_BUFFER_SIZE;
            }
            int i15 = i14 | i5;
            if (i0Var2.i(function2)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            int i16 = i15 | i6;
            if (i0Var2.i(function3)) {
                i7 = 8388608;
            } else {
                i7 = 4194304;
            }
            i8 = i16 | i7;
            i9 = i3 & 256;
            if (i9 != 0) {
                if ((100663296 & i2) == 0) {
                    z4 = z2;
                    if (i0Var2.h(z4)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                i11 = i8;
                if ((i11 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i0Var2.Z(i11 & 1, z5)) {
                    if (i13 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    } else {
                        z4 = z4;
                    }
                    h1VarD = androidx.compose.runtime.t.d(iVar.f28034e, i0Var2, 0);
                    view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                    zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(in.swiggy.android.composer.common.s.f37745a));
                    if (((Boolean) h1VarD.getValue()).booleanValue()) {
                        i0Var = i0Var2;
                        i0Var.j0(-857574285);
                    } else {
                        i0Var2.j0(-853131768);
                        final h1 h1VarD2 = androidx.compose.runtime.t.d(iVar.f28033d, i0Var2, 0);
                        i0Var = i0Var2;
                        in.swiggy.address.formV2.ui.common.b.b(qVar, "Receiver Details", null, androidx.compose.runtime.internal.g.d(-1576638137, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.s
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                float f2;
                                androidx.compose.ui.q qVarB;
                                long jT0;
                                androidx.compose.ui.n nVar;
                                int i17;
                                boolean z7;
                                boolean z8;
                                boolean z9;
                                long jB;
                                androidx.compose.foundation.layout.v vVar = (androidx.compose.foundation.layout.v) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                vVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((i0) mVar2).g(vVar) ? 4 : 2;
                                }
                                int i18 = 1;
                                i0 i0Var3 = (i0) mVar2;
                                if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                    boolean z10 = zF;
                                    y2 y2Var = h1VarD2;
                                    if (!z10 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                        i0Var3.j0(131349051);
                                    } else {
                                        i0Var3.j0(135676744);
                                        androidx.compose.ui.q qVarB2 = vVar.b(nVar2);
                                        i0Var3.j0(468356887);
                                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var3.s(false);
                                        long jM = wVar.m();
                                        i0Var3.j0(1043118094);
                                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                                        i0Var3.s(false);
                                        d0Var.getClass();
                                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(qVarB2, 1.0f, jM, androidx.compose.foundation.shape.g.b(16.0f)), i0Var3, 0);
                                    }
                                    i0Var3.s(false);
                                    boolean z11 = z4;
                                    float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    if (z11 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                        f3 = 1.0f;
                                    }
                                    y2 y2VarB = androidx.compose.animation.core.e.b(f3, null, null, null, i0Var3, 0, 30);
                                    if (((Boolean) y2Var.getValue()).booleanValue()) {
                                        f2 = 32.0f;
                                    } else {
                                        f2 = z10 ? 58.0f : 54.0f;
                                    }
                                    y2 y2VarA = androidx.compose.animation.core.e.a(f2, null, null, i0Var3, 0, 14);
                                    long jL1 = com.google.android.gms.dynamite.f.b0(i0Var3).l1();
                                    com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                                    androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var3, i0Var3);
                                    androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarG, androidx.compose.foundation.shape.g.d(12.0f, 12.0f, 0.0f, f3, 12));
                                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                                    if (z10 && ((Boolean) y2Var.getValue()).booleanValue()) {
                                        i0Var3.j0(137083617);
                                        i0Var3.s(false);
                                        qVarB = androidx.compose.foundation.p.d(nVar2, jL1, androidx.compose.ui.graphics.i0.b);
                                    } else if (z10) {
                                        i0Var3.j0(137198875);
                                        i0Var3.s(false);
                                        qVarB = nVar2;
                                    } else {
                                        i0Var3.j0(137282668);
                                        boolean zF2 = i0Var3.f(jL1) | i0Var3.g(y2VarB);
                                        Object objU = i0Var3.U();
                                        if (zF2 || objU == w0Var) {
                                            objU = new androidx.compose.material.y1(jL1, y2VarB, 1);
                                            i0Var3.t0(objU);
                                        }
                                        qVarB = androidx.compose.ui.draw.h.b(nVar2, (Function1) objU);
                                        i0Var3.s(false);
                                    }
                                    androidx.compose.foundation.layout.r.a(qVarA.then(qVarB), i0Var3, 0);
                                    androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                                    androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                                    androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                                    int iHashCode = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function4 = androidx.compose.ui.node.f.b;
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function4);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    Function2 function5 = androidx.compose.ui.node.f.f7797g;
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA, function5);
                                    Function2 function6 = androidx.compose.ui.node.f.f7796f;
                                    androidx.compose.runtime.j.r(i0Var3, kVarM, function6);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    Function2 function7 = androidx.compose.ui.node.f.f7800j;
                                    androidx.compose.runtime.j.r(i0Var3, numValueOf, function7);
                                    Function1 function8 = androidx.compose.ui.node.f.f7801k;
                                    androidx.compose.runtime.j.q(i0Var3, function8);
                                    Function2 function9 = androidx.compose.ui.node.f.f7794d;
                                    androidx.compose.runtime.j.r(i0Var3, qVarD, function9);
                                    in.swiggy.address.formV2.statemanagers.i iVar2 = iVar;
                                    h1 h1VarD3 = androidx.compose.runtime.t.d(iVar2.f28031a, i0Var3, 0);
                                    h1 h1VarD4 = androidx.compose.runtime.t.d(iVar2.f28035f, i0Var3, 0);
                                    androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                                    com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                                    androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(qVarE2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 48);
                                    int iHashCode2 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG2);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function4);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, i2VarA, function5);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM2, function6);
                                    androidx.activity.a.u(iHashCode2, i0Var3, function7, i0Var3, function8);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD2, function9);
                                    boolean z12 = !((Boolean) y2Var.getValue()).booleanValue();
                                    DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE16;
                                    View view2 = view;
                                    boolean zI = i0Var3.i(view2);
                                    Function0 function10 = function0;
                                    boolean zG = zI | i0Var3.g(function10);
                                    Object objU2 = i0Var3.U();
                                    if (zG || objU2 == w0Var) {
                                        objU2 = new i(2, view2, function10);
                                        i0Var3.t0(objU2);
                                    }
                                    in.swiggy.dls.componentkit.checkbox.a aVar = new in.swiggy.dls.componentkit.checkbox.a(z12, dlsCheckBoxSize, (Function1) objU2);
                                    androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar2, 12.0f, 8.0f, 8.0f, 8.0f);
                                    in.swiggy.dls.componentkit.checkbox.c cVarH = in.swiggy.android.instamart_widgets.di.a.H(i0Var3);
                                    if (z10) {
                                        i0Var3.j0(-591687896);
                                        jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).I();
                                        i0Var3.s(false);
                                    } else {
                                        i0Var3.j0(-591685966);
                                        jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).T0();
                                        i0Var3.s(false);
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a.b(aVar, qVarN, new in.swiggy.dls.componentkit.checkbox.c(jT0, cVarH.b, cVarH.f80254c), i0Var3, 0);
                                    androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                                    int iHashCode3 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, nVar2);
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function4);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA2, function5);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM3, function6);
                                    androidx.activity.a.u(iHashCode3, i0Var3, function7, i0Var3, function8);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD3, function9);
                                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) androidx.compose.animation.core.e.a(((Boolean) y2Var.getValue()).booleanValue() ? 9.0f : 8.0f, null, null, i0Var3, 0, 14).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    boolean zI2 = i0Var3.i(view2) | i0Var3.g(function10);
                                    Object objU3 = i0Var3.U();
                                    if (zI2 || objU3 == w0Var) {
                                        objU3 = new o(i18, view2, function10);
                                        i0Var3.t0(objU3);
                                    }
                                    com.facebook.internal.x.g("Use my account details", ((Boolean) y2Var.getValue()).booleanValue() ? TextStyleV2.BODY3_NEUTRAL_REGULAR : TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU3), 0, null, 0, false, null, false, null, null, null, i0Var3, 390, 0, 8176);
                                    androidx.compose.animation.o.f(!((Boolean) y2Var.getValue()).booleanValue(), null, androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(234302959, new androidx.compose.foundation.gestures.v(h1VarD3, 8), i0Var3), i0Var3, 1600518, 18);
                                    i0Var3.s(true);
                                    i0Var3.s(true);
                                    boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
                                    androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(null, 3);
                                    androidx.compose.ui.geometry.c cVar = k2.f2589a;
                                    androidx.compose.animation.f0 f0VarA = f0VarE.a(androidx.compose.animation.c0.d(new x0(0.75f, 400.0f, new androidx.compose.ui.unit.m(4294967297L)), 14));
                                    Function1 function11 = function1;
                                    Function1 function12 = function2;
                                    Function1 function13 = function3;
                                    androidx.compose.animation.o.f(zBooleanValue, null, f0VarA, null, null, androidx.compose.runtime.internal.g.d(267315221, new androidx.compose.foundation.contextmenu.e(iVar2, function11, function12, function13, 2), i0Var3), i0Var3, 1572870, 26);
                                    i0 i0Var4 = i0Var3;
                                    h1 h1VarD5 = androidx.compose.runtime.t.d(pVar.f28069a, i0Var4, 0);
                                    if (z6) {
                                        i0Var4.j0(738308811);
                                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                        androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 2), 1.0f);
                                        in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD5.getValue();
                                        DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                                        dlsKeyboardType.getClass();
                                        in.swiggy.android.dls.compose.inputfield.model.p pVar2 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 7, 1, null);
                                        boolean zG2 = i0Var4.g(function11);
                                        Object objU4 = i0Var4.U();
                                        if (zG2 || objU4 == w0Var) {
                                            objU4 = new d1(14, function11);
                                            i0Var4.t0(objU4);
                                        }
                                        Function1 function14 = (Function1) objU4;
                                        boolean zG3 = i0Var4.g(function12);
                                        Object objU5 = i0Var4.U();
                                        if (zG3 || objU5 == w0Var) {
                                            objU5 = new d1(15, function12);
                                            i0Var4.t0(objU5);
                                        }
                                        Function1 function15 = (Function1) objU5;
                                        boolean zI3 = i0Var4.i(view2) | i0Var4.g(function13);
                                        Object objU6 = i0Var4.U();
                                        if (zI3 || objU6 == w0Var) {
                                            objU6 = new b(3, view2, function13);
                                            i0Var4.t0(objU6);
                                        }
                                        nVar = nVar2;
                                        i17 = 725062821;
                                        in.swiggy.address.formV2.ui.common.e.c(qVarE3, aVar2, pVar2, function14, function15, (Function1) objU6, i0Var4, 0);
                                        i0Var4 = i0Var4;
                                        z7 = false;
                                    } else {
                                        nVar = nVar2;
                                        i17 = 725062821;
                                        z7 = false;
                                        i0Var4.j0(725062821);
                                    }
                                    i0Var4.s(z7);
                                    if (((Boolean) h1VarD4.getValue()).booleanValue()) {
                                        i0Var4.j0(739632387);
                                        if (z10) {
                                            i0Var4.j0(739652816);
                                            jB = com.google.android.gms.dynamite.f.b0(i0Var4).l1();
                                            i0Var4.s(false);
                                        } else {
                                            i0Var4.j0(739742840);
                                            i0Var4.s(false);
                                            jB = androidx.compose.ui.graphics.i0.b(Color.parseColor("#FFF0CD"));
                                        }
                                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                        androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                        androidx.compose.ui.q qVarE4 = n2.e(androidx.compose.foundation.layout.k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), 1.0f);
                                        m0 m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jB), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jB, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                        com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                        com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                        androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarE4, m0VarZ, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 3), 4);
                                        z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                        int iHashCode4 = Long.hashCode(i0Var4.T);
                                        androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
                                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarC);
                                        i0Var4.n0();
                                        if (i0Var4.S) {
                                            i0Var4.l(function4);
                                        } else {
                                            i0Var4.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var4, z0VarD, function5);
                                        androidx.compose.runtime.j.r(i0Var4, kVarM4, function6);
                                        androidx.activity.a.u(iHashCode4, i0Var4, function7, i0Var4, function8);
                                        androidx.compose.runtime.j.r(i0Var4, qVarD4, function9);
                                        i0 i0Var5 = i0Var4;
                                        com.facebook.internal.x.g("Delivery partners can only call on Indian numbers", TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5), 0, null, 0, false, null, false, null, null, null, i0Var5, 438, 0, 8176);
                                        i0Var4 = i0Var5;
                                        z9 = true;
                                        i0Var4.s(true);
                                        z8 = false;
                                    } else {
                                        z8 = false;
                                        z9 = true;
                                        i0Var4.j0(i17);
                                    }
                                    i0Var4.s(z8);
                                    i0Var4.s(z9);
                                } else {
                                    i0Var3.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var2), i0Var, (i11 & 14) | 24624, 12);
                    }
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    z6 = z3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final boolean z7 = z6;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.formV2.ui.t
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            j.d(qVar, iVar, pVar, z7, function0, function1, function2, function3, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i8 |= 100663296;
            z4 = z2;
            i11 = i8;
            if ((i11 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i0Var2.Z(i11 & 1, z5)) {
                if (i13 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i9 != 0) {
                    z4 = false;
                } else {
                    z4 = z4;
                }
                h1VarD = androidx.compose.runtime.t.d(iVar.f28034e, i0Var2, 0);
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(in.swiggy.android.composer.common.s.f37745a));
                if (((Boolean) h1VarD.getValue()).booleanValue()) {
                    i0Var2.j0(-853131768);
                    final h1 h1VarD3 = androidx.compose.runtime.t.d(iVar.f28033d, i0Var2, 0);
                    i0Var = i0Var2;
                    in.swiggy.address.formV2.ui.common.b.b(qVar, "Receiver Details", null, androidx.compose.runtime.internal.g.d(-1576638137, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.s
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            float f2;
                            androidx.compose.ui.q qVarB;
                            long jT0;
                            androidx.compose.ui.n nVar;
                            int i17;
                            boolean z8;
                            boolean z9;
                            boolean z10;
                            long jB;
                            androidx.compose.foundation.layout.v vVar = (androidx.compose.foundation.layout.v) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            vVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((i0) mVar2).g(vVar) ? 4 : 2;
                            }
                            int i18 = 1;
                            i0 i0Var3 = (i0) mVar2;
                            if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                boolean z11 = zF;
                                y2 y2Var = h1VarD3;
                                if (!z11 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                    i0Var3.j0(131349051);
                                } else {
                                    i0Var3.j0(135676744);
                                    androidx.compose.ui.q qVarB2 = vVar.b(nVar2);
                                    i0Var3.j0(468356887);
                                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                    i0Var3.s(false);
                                    long jM = wVar.m();
                                    i0Var3.j0(1043118094);
                                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                                    i0Var3.s(false);
                                    d0Var.getClass();
                                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(qVarB2, 1.0f, jM, androidx.compose.foundation.shape.g.b(16.0f)), i0Var3, 0);
                                }
                                i0Var3.s(false);
                                boolean z12 = z4;
                                float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                if (z12 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                    f3 = 1.0f;
                                }
                                y2 y2VarB = androidx.compose.animation.core.e.b(f3, null, null, null, i0Var3, 0, 30);
                                if (((Boolean) y2Var.getValue()).booleanValue()) {
                                    f2 = 32.0f;
                                } else {
                                    f2 = z11 ? 58.0f : 54.0f;
                                }
                                y2 y2VarA = androidx.compose.animation.core.e.a(f2, null, null, i0Var3, 0, 14);
                                long jL1 = com.google.android.gms.dynamite.f.b0(i0Var3).l1();
                                com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                                androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var3, i0Var3);
                                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarG, androidx.compose.foundation.shape.g.d(12.0f, 12.0f, 0.0f, f3, 12));
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (z11 && ((Boolean) y2Var.getValue()).booleanValue()) {
                                    i0Var3.j0(137083617);
                                    i0Var3.s(false);
                                    qVarB = androidx.compose.foundation.p.d(nVar2, jL1, androidx.compose.ui.graphics.i0.b);
                                } else if (z11) {
                                    i0Var3.j0(137198875);
                                    i0Var3.s(false);
                                    qVarB = nVar2;
                                } else {
                                    i0Var3.j0(137282668);
                                    boolean zF2 = i0Var3.f(jL1) | i0Var3.g(y2VarB);
                                    Object objU = i0Var3.U();
                                    if (zF2 || objU == w0Var) {
                                        objU = new androidx.compose.material.y1(jL1, y2VarB, 1);
                                        i0Var3.t0(objU);
                                    }
                                    qVarB = androidx.compose.ui.draw.h.b(nVar2, (Function1) objU);
                                    i0Var3.s(false);
                                }
                                androidx.compose.foundation.layout.r.a(qVarA.then(qVarB), i0Var3, 0);
                                androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                                androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                                int iHashCode = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function4 = androidx.compose.ui.node.f.b;
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function4);
                                } else {
                                    i0Var3.w0();
                                }
                                Function2 function5 = androidx.compose.ui.node.f.f7797g;
                                androidx.compose.runtime.j.r(i0Var3, a0VarA, function5);
                                Function2 function6 = androidx.compose.ui.node.f.f7796f;
                                androidx.compose.runtime.j.r(i0Var3, kVarM, function6);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                Function2 function7 = androidx.compose.ui.node.f.f7800j;
                                androidx.compose.runtime.j.r(i0Var3, numValueOf, function7);
                                Function1 function8 = androidx.compose.ui.node.f.f7801k;
                                androidx.compose.runtime.j.q(i0Var3, function8);
                                Function2 function9 = androidx.compose.ui.node.f.f7794d;
                                androidx.compose.runtime.j.r(i0Var3, qVarD, function9);
                                in.swiggy.address.formV2.statemanagers.i iVar2 = iVar;
                                h1 h1VarD4 = androidx.compose.runtime.t.d(iVar2.f28031a, i0Var3, 0);
                                h1 h1VarD5 = androidx.compose.runtime.t.d(iVar2.f28035f, i0Var3, 0);
                                androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                                com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                                androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(qVarE2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 48);
                                int iHashCode2 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG2);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function4);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, i2VarA, function5);
                                androidx.compose.runtime.j.r(i0Var3, kVarM2, function6);
                                androidx.activity.a.u(iHashCode2, i0Var3, function7, i0Var3, function8);
                                androidx.compose.runtime.j.r(i0Var3, qVarD2, function9);
                                boolean z13 = !((Boolean) y2Var.getValue()).booleanValue();
                                DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE16;
                                View view2 = view;
                                boolean zI = i0Var3.i(view2);
                                Function0 function10 = function0;
                                boolean zG = zI | i0Var3.g(function10);
                                Object objU2 = i0Var3.U();
                                if (zG || objU2 == w0Var) {
                                    objU2 = new i(2, view2, function10);
                                    i0Var3.t0(objU2);
                                }
                                in.swiggy.dls.componentkit.checkbox.a aVar = new in.swiggy.dls.componentkit.checkbox.a(z13, dlsCheckBoxSize, (Function1) objU2);
                                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar2, 12.0f, 8.0f, 8.0f, 8.0f);
                                in.swiggy.dls.componentkit.checkbox.c cVarH = in.swiggy.android.instamart_widgets.di.a.H(i0Var3);
                                if (z11) {
                                    i0Var3.j0(-591687896);
                                    jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).I();
                                    i0Var3.s(false);
                                } else {
                                    i0Var3.j0(-591685966);
                                    jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).T0();
                                    i0Var3.s(false);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a.b(aVar, qVarN, new in.swiggy.dls.componentkit.checkbox.c(jT0, cVarH.b, cVarH.f80254c), i0Var3, 0);
                                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                                int iHashCode3 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, nVar2);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function4);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA2, function5);
                                androidx.compose.runtime.j.r(i0Var3, kVarM3, function6);
                                androidx.activity.a.u(iHashCode3, i0Var3, function7, i0Var3, function8);
                                androidx.compose.runtime.j.r(i0Var3, qVarD3, function9);
                                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) androidx.compose.animation.core.e.a(((Boolean) y2Var.getValue()).booleanValue() ? 9.0f : 8.0f, null, null, i0Var3, 0, 14).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                boolean zI2 = i0Var3.i(view2) | i0Var3.g(function10);
                                Object objU3 = i0Var3.U();
                                if (zI2 || objU3 == w0Var) {
                                    objU3 = new o(i18, view2, function10);
                                    i0Var3.t0(objU3);
                                }
                                com.facebook.internal.x.g("Use my account details", ((Boolean) y2Var.getValue()).booleanValue() ? TextStyleV2.BODY3_NEUTRAL_REGULAR : TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU3), 0, null, 0, false, null, false, null, null, null, i0Var3, 390, 0, 8176);
                                androidx.compose.animation.o.f(!((Boolean) y2Var.getValue()).booleanValue(), null, androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(234302959, new androidx.compose.foundation.gestures.v(h1VarD4, 8), i0Var3), i0Var3, 1600518, 18);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
                                androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(null, 3);
                                androidx.compose.ui.geometry.c cVar = k2.f2589a;
                                androidx.compose.animation.f0 f0VarA = f0VarE.a(androidx.compose.animation.c0.d(new x0(0.75f, 400.0f, new androidx.compose.ui.unit.m(4294967297L)), 14));
                                Function1 function11 = function1;
                                Function1 function12 = function2;
                                Function1 function13 = function3;
                                androidx.compose.animation.o.f(zBooleanValue, null, f0VarA, null, null, androidx.compose.runtime.internal.g.d(267315221, new androidx.compose.foundation.contextmenu.e(iVar2, function11, function12, function13, 2), i0Var3), i0Var3, 1572870, 26);
                                i0 i0Var4 = i0Var3;
                                h1 h1VarD6 = androidx.compose.runtime.t.d(pVar.f28069a, i0Var4, 0);
                                if (z6) {
                                    i0Var4.j0(738308811);
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 2), 1.0f);
                                    in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD6.getValue();
                                    DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                                    dlsKeyboardType.getClass();
                                    in.swiggy.android.dls.compose.inputfield.model.p pVar2 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 7, 1, null);
                                    boolean zG2 = i0Var4.g(function11);
                                    Object objU4 = i0Var4.U();
                                    if (zG2 || objU4 == w0Var) {
                                        objU4 = new d1(14, function11);
                                        i0Var4.t0(objU4);
                                    }
                                    Function1 function14 = (Function1) objU4;
                                    boolean zG3 = i0Var4.g(function12);
                                    Object objU5 = i0Var4.U();
                                    if (zG3 || objU5 == w0Var) {
                                        objU5 = new d1(15, function12);
                                        i0Var4.t0(objU5);
                                    }
                                    Function1 function15 = (Function1) objU5;
                                    boolean zI3 = i0Var4.i(view2) | i0Var4.g(function13);
                                    Object objU6 = i0Var4.U();
                                    if (zI3 || objU6 == w0Var) {
                                        objU6 = new b(3, view2, function13);
                                        i0Var4.t0(objU6);
                                    }
                                    nVar = nVar2;
                                    i17 = 725062821;
                                    in.swiggy.address.formV2.ui.common.e.c(qVarE3, aVar2, pVar2, function14, function15, (Function1) objU6, i0Var4, 0);
                                    i0Var4 = i0Var4;
                                    z8 = false;
                                } else {
                                    nVar = nVar2;
                                    i17 = 725062821;
                                    z8 = false;
                                    i0Var4.j0(725062821);
                                }
                                i0Var4.s(z8);
                                if (((Boolean) h1VarD5.getValue()).booleanValue()) {
                                    i0Var4.j0(739632387);
                                    if (z11) {
                                        i0Var4.j0(739652816);
                                        jB = com.google.android.gms.dynamite.f.b0(i0Var4).l1();
                                        i0Var4.s(false);
                                    } else {
                                        i0Var4.j0(739742840);
                                        i0Var4.s(false);
                                        jB = androidx.compose.ui.graphics.i0.b(Color.parseColor("#FFF0CD"));
                                    }
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarE4 = n2.e(androidx.compose.foundation.layout.k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), 1.0f);
                                    m0 m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jB), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jB, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                    com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                    com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarE4, m0VarZ, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 3), 4);
                                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                    int iHashCode4 = Long.hashCode(i0Var4.T);
                                    androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
                                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarC);
                                    i0Var4.n0();
                                    if (i0Var4.S) {
                                        i0Var4.l(function4);
                                    } else {
                                        i0Var4.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var4, z0VarD, function5);
                                    androidx.compose.runtime.j.r(i0Var4, kVarM4, function6);
                                    androidx.activity.a.u(iHashCode4, i0Var4, function7, i0Var4, function8);
                                    androidx.compose.runtime.j.r(i0Var4, qVarD4, function9);
                                    i0 i0Var5 = i0Var4;
                                    com.facebook.internal.x.g("Delivery partners can only call on Indian numbers", TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5), 0, null, 0, false, null, false, null, null, null, i0Var5, 438, 0, 8176);
                                    i0Var4 = i0Var5;
                                    z10 = true;
                                    i0Var4.s(true);
                                    z9 = false;
                                } else {
                                    z9 = false;
                                    z10 = true;
                                    i0Var4.j0(i17);
                                }
                                i0Var4.s(z9);
                                i0Var4.s(z10);
                            } else {
                                i0Var3.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var, (i11 & 14) | 24624, 12);
                } else {
                    i0Var = i0Var2;
                    i0Var.j0(-857574285);
                }
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z6 = z3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final boolean z8 = z6;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.formV2.ui.t
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j.d(qVar, iVar, pVar, z8, function0, function1, function2, function3, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 |= 3072;
        z3 = z;
        if (i0Var2.i(function0)) {
            i4 = 16384;
        } else {
            i4 = 8192;
        }
        int i17 = i12 | i4;
        if (i0Var2.i(function1)) {
            i5 = 131072;
        } else {
            i5 = Streams.DEFAULT_BUFFER_SIZE;
        }
        int i18 = i17 | i5;
        if (i0Var2.i(function2)) {
            i6 = 1048576;
        } else {
            i6 = 524288;
        }
        int i19 = i18 | i6;
        if (i0Var2.i(function3)) {
            i7 = 8388608;
        } else {
            i7 = 4194304;
        }
        i8 = i19 | i7;
        i9 = i3 & 256;
        if (i9 != 0) {
            if ((100663296 & i2) == 0) {
                z4 = z2;
                if (i0Var2.h(z4)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            i11 = i8;
            if ((i11 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i0Var2.Z(i11 & 1, z5)) {
                if (i13 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i9 != 0) {
                    z4 = false;
                } else {
                    z4 = z4;
                }
                h1VarD = androidx.compose.runtime.t.d(iVar.f28034e, i0Var2, 0);
                view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
                zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(in.swiggy.android.composer.common.s.f37745a));
                if (((Boolean) h1VarD.getValue()).booleanValue()) {
                    i0Var2.j0(-853131768);
                    final h1 h1VarD4 = androidx.compose.runtime.t.d(iVar.f28033d, i0Var2, 0);
                    i0Var = i0Var2;
                    in.swiggy.address.formV2.ui.common.b.b(qVar, "Receiver Details", null, androidx.compose.runtime.internal.g.d(-1576638137, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.s
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            float f2;
                            androidx.compose.ui.q qVarB;
                            long jT0;
                            androidx.compose.ui.n nVar;
                            int i110;
                            boolean z9;
                            boolean z10;
                            boolean z11;
                            long jB;
                            androidx.compose.foundation.layout.v vVar = (androidx.compose.foundation.layout.v) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            vVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((i0) mVar2).g(vVar) ? 4 : 2;
                            }
                            int i111 = 1;
                            i0 i0Var3 = (i0) mVar2;
                            if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                                boolean z12 = zF;
                                y2 y2Var = h1VarD4;
                                if (!z12 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                    i0Var3.j0(131349051);
                                } else {
                                    i0Var3.j0(135676744);
                                    androidx.compose.ui.q qVarB2 = vVar.b(nVar2);
                                    i0Var3.j0(468356887);
                                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                    i0Var3.s(false);
                                    long jM = wVar.m();
                                    i0Var3.j0(1043118094);
                                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                                    i0Var3.s(false);
                                    d0Var.getClass();
                                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(qVarB2, 1.0f, jM, androidx.compose.foundation.shape.g.b(16.0f)), i0Var3, 0);
                                }
                                i0Var3.s(false);
                                boolean z13 = z4;
                                float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                if (z13 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                    f3 = 1.0f;
                                }
                                y2 y2VarB = androidx.compose.animation.core.e.b(f3, null, null, null, i0Var3, 0, 30);
                                if (((Boolean) y2Var.getValue()).booleanValue()) {
                                    f2 = 32.0f;
                                } else {
                                    f2 = z12 ? 58.0f : 54.0f;
                                }
                                y2 y2VarA = androidx.compose.animation.core.e.a(f2, null, null, i0Var3, 0, 14);
                                long jL1 = com.google.android.gms.dynamite.f.b0(i0Var3).l1();
                                com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                                androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var3, i0Var3);
                                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarG, androidx.compose.foundation.shape.g.d(12.0f, 12.0f, 0.0f, f3, 12));
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (z12 && ((Boolean) y2Var.getValue()).booleanValue()) {
                                    i0Var3.j0(137083617);
                                    i0Var3.s(false);
                                    qVarB = androidx.compose.foundation.p.d(nVar2, jL1, androidx.compose.ui.graphics.i0.b);
                                } else if (z12) {
                                    i0Var3.j0(137198875);
                                    i0Var3.s(false);
                                    qVarB = nVar2;
                                } else {
                                    i0Var3.j0(137282668);
                                    boolean zF2 = i0Var3.f(jL1) | i0Var3.g(y2VarB);
                                    Object objU = i0Var3.U();
                                    if (zF2 || objU == w0Var) {
                                        objU = new androidx.compose.material.y1(jL1, y2VarB, 1);
                                        i0Var3.t0(objU);
                                    }
                                    qVarB = androidx.compose.ui.draw.h.b(nVar2, (Function1) objU);
                                    i0Var3.s(false);
                                }
                                androidx.compose.foundation.layout.r.a(qVarA.then(qVarB), i0Var3, 0);
                                androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                                androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                                int iHashCode = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function4 = androidx.compose.ui.node.f.b;
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function4);
                                } else {
                                    i0Var3.w0();
                                }
                                Function2 function5 = androidx.compose.ui.node.f.f7797g;
                                androidx.compose.runtime.j.r(i0Var3, a0VarA, function5);
                                Function2 function6 = androidx.compose.ui.node.f.f7796f;
                                androidx.compose.runtime.j.r(i0Var3, kVarM, function6);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                Function2 function7 = androidx.compose.ui.node.f.f7800j;
                                androidx.compose.runtime.j.r(i0Var3, numValueOf, function7);
                                Function1 function8 = androidx.compose.ui.node.f.f7801k;
                                androidx.compose.runtime.j.q(i0Var3, function8);
                                Function2 function9 = androidx.compose.ui.node.f.f7794d;
                                androidx.compose.runtime.j.r(i0Var3, qVarD, function9);
                                in.swiggy.address.formV2.statemanagers.i iVar2 = iVar;
                                h1 h1VarD5 = androidx.compose.runtime.t.d(iVar2.f28031a, i0Var3, 0);
                                h1 h1VarD6 = androidx.compose.runtime.t.d(iVar2.f28035f, i0Var3, 0);
                                androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                                com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                                androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(qVarE2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 48);
                                int iHashCode2 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG2);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function4);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, i2VarA, function5);
                                androidx.compose.runtime.j.r(i0Var3, kVarM2, function6);
                                androidx.activity.a.u(iHashCode2, i0Var3, function7, i0Var3, function8);
                                androidx.compose.runtime.j.r(i0Var3, qVarD2, function9);
                                boolean z14 = !((Boolean) y2Var.getValue()).booleanValue();
                                DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE16;
                                View view2 = view;
                                boolean zI = i0Var3.i(view2);
                                Function0 function10 = function0;
                                boolean zG = zI | i0Var3.g(function10);
                                Object objU2 = i0Var3.U();
                                if (zG || objU2 == w0Var) {
                                    objU2 = new i(2, view2, function10);
                                    i0Var3.t0(objU2);
                                }
                                in.swiggy.dls.componentkit.checkbox.a aVar = new in.swiggy.dls.componentkit.checkbox.a(z14, dlsCheckBoxSize, (Function1) objU2);
                                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar2, 12.0f, 8.0f, 8.0f, 8.0f);
                                in.swiggy.dls.componentkit.checkbox.c cVarH = in.swiggy.android.instamart_widgets.di.a.H(i0Var3);
                                if (z12) {
                                    i0Var3.j0(-591687896);
                                    jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).I();
                                    i0Var3.s(false);
                                } else {
                                    i0Var3.j0(-591685966);
                                    jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).T0();
                                    i0Var3.s(false);
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a.b(aVar, qVarN, new in.swiggy.dls.componentkit.checkbox.c(jT0, cVarH.b, cVarH.f80254c), i0Var3, 0);
                                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                                int iHashCode3 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, nVar2);
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function4);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, a0VarA2, function5);
                                androidx.compose.runtime.j.r(i0Var3, kVarM3, function6);
                                androidx.activity.a.u(iHashCode3, i0Var3, function7, i0Var3, function8);
                                androidx.compose.runtime.j.r(i0Var3, qVarD3, function9);
                                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) androidx.compose.animation.core.e.a(((Boolean) y2Var.getValue()).booleanValue() ? 9.0f : 8.0f, null, null, i0Var3, 0, 14).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                boolean zI2 = i0Var3.i(view2) | i0Var3.g(function10);
                                Object objU3 = i0Var3.U();
                                if (zI2 || objU3 == w0Var) {
                                    objU3 = new o(i111, view2, function10);
                                    i0Var3.t0(objU3);
                                }
                                com.facebook.internal.x.g("Use my account details", ((Boolean) y2Var.getValue()).booleanValue() ? TextStyleV2.BODY3_NEUTRAL_REGULAR : TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU3), 0, null, 0, false, null, false, null, null, null, i0Var3, 390, 0, 8176);
                                androidx.compose.animation.o.f(!((Boolean) y2Var.getValue()).booleanValue(), null, androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(234302959, new androidx.compose.foundation.gestures.v(h1VarD5, 8), i0Var3), i0Var3, 1600518, 18);
                                i0Var3.s(true);
                                i0Var3.s(true);
                                boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
                                androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(null, 3);
                                androidx.compose.ui.geometry.c cVar = k2.f2589a;
                                androidx.compose.animation.f0 f0VarA = f0VarE.a(androidx.compose.animation.c0.d(new x0(0.75f, 400.0f, new androidx.compose.ui.unit.m(4294967297L)), 14));
                                Function1 function11 = function1;
                                Function1 function12 = function2;
                                Function1 function13 = function3;
                                androidx.compose.animation.o.f(zBooleanValue, null, f0VarA, null, null, androidx.compose.runtime.internal.g.d(267315221, new androidx.compose.foundation.contextmenu.e(iVar2, function11, function12, function13, 2), i0Var3), i0Var3, 1572870, 26);
                                i0 i0Var4 = i0Var3;
                                h1 h1VarD7 = androidx.compose.runtime.t.d(pVar.f28069a, i0Var4, 0);
                                if (z6) {
                                    i0Var4.j0(738308811);
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 2), 1.0f);
                                    in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD7.getValue();
                                    DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                                    dlsKeyboardType.getClass();
                                    in.swiggy.android.dls.compose.inputfield.model.p pVar2 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 7, 1, null);
                                    boolean zG2 = i0Var4.g(function11);
                                    Object objU4 = i0Var4.U();
                                    if (zG2 || objU4 == w0Var) {
                                        objU4 = new d1(14, function11);
                                        i0Var4.t0(objU4);
                                    }
                                    Function1 function14 = (Function1) objU4;
                                    boolean zG3 = i0Var4.g(function12);
                                    Object objU5 = i0Var4.U();
                                    if (zG3 || objU5 == w0Var) {
                                        objU5 = new d1(15, function12);
                                        i0Var4.t0(objU5);
                                    }
                                    Function1 function15 = (Function1) objU5;
                                    boolean zI3 = i0Var4.i(view2) | i0Var4.g(function13);
                                    Object objU6 = i0Var4.U();
                                    if (zI3 || objU6 == w0Var) {
                                        objU6 = new b(3, view2, function13);
                                        i0Var4.t0(objU6);
                                    }
                                    nVar = nVar2;
                                    i110 = 725062821;
                                    in.swiggy.address.formV2.ui.common.e.c(qVarE3, aVar2, pVar2, function14, function15, (Function1) objU6, i0Var4, 0);
                                    i0Var4 = i0Var4;
                                    z9 = false;
                                } else {
                                    nVar = nVar2;
                                    i110 = 725062821;
                                    z9 = false;
                                    i0Var4.j0(725062821);
                                }
                                i0Var4.s(z9);
                                if (((Boolean) h1VarD6.getValue()).booleanValue()) {
                                    i0Var4.j0(739632387);
                                    if (z12) {
                                        i0Var4.j0(739652816);
                                        jB = com.google.android.gms.dynamite.f.b0(i0Var4).l1();
                                        i0Var4.s(false);
                                    } else {
                                        i0Var4.j0(739742840);
                                        i0Var4.s(false);
                                        jB = androidx.compose.ui.graphics.i0.b(Color.parseColor("#FFF0CD"));
                                    }
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                                    com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarE4 = n2.e(androidx.compose.foundation.layout.k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), 1.0f);
                                    m0 m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jB), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jB, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                    com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                    com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                    androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarE4, m0VarZ, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 3), 4);
                                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                    int iHashCode4 = Long.hashCode(i0Var4.T);
                                    androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
                                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarC);
                                    i0Var4.n0();
                                    if (i0Var4.S) {
                                        i0Var4.l(function4);
                                    } else {
                                        i0Var4.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var4, z0VarD, function5);
                                    androidx.compose.runtime.j.r(i0Var4, kVarM4, function6);
                                    androidx.activity.a.u(iHashCode4, i0Var4, function7, i0Var4, function8);
                                    androidx.compose.runtime.j.r(i0Var4, qVarD4, function9);
                                    i0 i0Var5 = i0Var4;
                                    com.facebook.internal.x.g("Delivery partners can only call on Indian numbers", TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5), 0, null, 0, false, null, false, null, null, null, i0Var5, 438, 0, 8176);
                                    i0Var4 = i0Var5;
                                    z11 = true;
                                    i0Var4.s(true);
                                    z10 = false;
                                } else {
                                    z10 = false;
                                    z11 = true;
                                    i0Var4.j0(i110);
                                }
                                i0Var4.s(z10);
                                i0Var4.s(z11);
                            } else {
                                i0Var3.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var, (i11 & 14) | 24624, 12);
                } else {
                    i0Var = i0Var2;
                    i0Var.j0(-857574285);
                }
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                z6 = z3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final boolean z9 = z6;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.formV2.ui.t
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j.d(qVar, iVar, pVar, z9, function0, function1, function2, function3, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 100663296;
        z4 = z2;
        i11 = i8;
        if ((i11 & 38347923) != 38347922) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i0Var2.Z(i11 & 1, z5)) {
            if (i13 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            if (i9 != 0) {
                z4 = false;
            } else {
                z4 = z4;
            }
            h1VarD = androidx.compose.runtime.t.d(iVar.f28034e, i0Var2, 0);
            view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(in.swiggy.android.composer.common.s.f37745a));
            if (((Boolean) h1VarD.getValue()).booleanValue()) {
                i0Var2.j0(-853131768);
                final h1 h1VarD5 = androidx.compose.runtime.t.d(iVar.f28033d, i0Var2, 0);
                i0Var = i0Var2;
                in.swiggy.address.formV2.ui.common.b.b(qVar, "Receiver Details", null, androidx.compose.runtime.internal.g.d(-1576638137, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.s
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        float f2;
                        androidx.compose.ui.q qVarB;
                        long jT0;
                        androidx.compose.ui.n nVar;
                        int i110;
                        boolean z10;
                        boolean z11;
                        boolean z12;
                        long jB;
                        androidx.compose.foundation.layout.v vVar = (androidx.compose.foundation.layout.v) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        vVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((i0) mVar2).g(vVar) ? 4 : 2;
                        }
                        int i111 = 1;
                        i0 i0Var3 = (i0) mVar2;
                        if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                            boolean z13 = zF;
                            y2 y2Var = h1VarD5;
                            if (!z13 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                i0Var3.j0(131349051);
                            } else {
                                i0Var3.j0(135676744);
                                androidx.compose.ui.q qVarB2 = vVar.b(nVar2);
                                i0Var3.j0(468356887);
                                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var3.s(false);
                                long jM = wVar.m();
                                i0Var3.j0(1043118094);
                                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                                i0Var3.s(false);
                                d0Var.getClass();
                                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(qVarB2, 1.0f, jM, androidx.compose.foundation.shape.g.b(16.0f)), i0Var3, 0);
                            }
                            i0Var3.s(false);
                            boolean z14 = z4;
                            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if (z14 || ((Boolean) y2Var.getValue()).booleanValue()) {
                                f3 = 1.0f;
                            }
                            y2 y2VarB = androidx.compose.animation.core.e.b(f3, null, null, null, i0Var3, 0, 30);
                            if (((Boolean) y2Var.getValue()).booleanValue()) {
                                f2 = 32.0f;
                            } else {
                                f2 = z13 ? 58.0f : 54.0f;
                            }
                            y2 y2VarA = androidx.compose.animation.core.e.a(f2, null, null, i0Var3, 0, 14);
                            long jL1 = com.google.android.gms.dynamite.f.b0(i0Var3).l1();
                            com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var3, i0Var3);
                            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarG, androidx.compose.foundation.shape.g.d(12.0f, 12.0f, 0.0f, f3, 12));
                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (z13 && ((Boolean) y2Var.getValue()).booleanValue()) {
                                i0Var3.j0(137083617);
                                i0Var3.s(false);
                                qVarB = androidx.compose.foundation.p.d(nVar2, jL1, androidx.compose.ui.graphics.i0.b);
                            } else if (z13) {
                                i0Var3.j0(137198875);
                                i0Var3.s(false);
                                qVarB = nVar2;
                            } else {
                                i0Var3.j0(137282668);
                                boolean zF2 = i0Var3.f(jL1) | i0Var3.g(y2VarB);
                                Object objU = i0Var3.U();
                                if (zF2 || objU == w0Var) {
                                    objU = new androidx.compose.material.y1(jL1, y2VarB, 1);
                                    i0Var3.t0(objU);
                                }
                                qVarB = androidx.compose.ui.draw.h.b(nVar2, (Function1) objU);
                                i0Var3.s(false);
                            }
                            androidx.compose.foundation.layout.r.a(qVarA.then(qVarB), i0Var3, 0);
                            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                            int iHashCode = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function4 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function4);
                            } else {
                                i0Var3.w0();
                            }
                            Function2 function5 = androidx.compose.ui.node.f.f7797g;
                            androidx.compose.runtime.j.r(i0Var3, a0VarA, function5);
                            Function2 function6 = androidx.compose.ui.node.f.f7796f;
                            androidx.compose.runtime.j.r(i0Var3, kVarM, function6);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            Function2 function7 = androidx.compose.ui.node.f.f7800j;
                            androidx.compose.runtime.j.r(i0Var3, numValueOf, function7);
                            Function1 function8 = androidx.compose.ui.node.f.f7801k;
                            androidx.compose.runtime.j.q(i0Var3, function8);
                            Function2 function9 = androidx.compose.ui.node.f.f7794d;
                            androidx.compose.runtime.j.r(i0Var3, qVarD, function9);
                            in.swiggy.address.formV2.statemanagers.i iVar2 = iVar;
                            h1 h1VarD6 = androidx.compose.runtime.t.d(iVar2.f28031a, i0Var3, 0);
                            h1 h1VarD7 = androidx.compose.runtime.t.d(iVar2.f28035f, i0Var3, 0);
                            androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                            com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
                            androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(qVarE2, 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a);
                            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 48);
                            int iHashCode2 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG2);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function4);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, i2VarA, function5);
                            androidx.compose.runtime.j.r(i0Var3, kVarM2, function6);
                            androidx.activity.a.u(iHashCode2, i0Var3, function7, i0Var3, function8);
                            androidx.compose.runtime.j.r(i0Var3, qVarD2, function9);
                            boolean z15 = !((Boolean) y2Var.getValue()).booleanValue();
                            DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE16;
                            View view2 = view;
                            boolean zI = i0Var3.i(view2);
                            Function0 function10 = function0;
                            boolean zG = zI | i0Var3.g(function10);
                            Object objU2 = i0Var3.U();
                            if (zG || objU2 == w0Var) {
                                objU2 = new i(2, view2, function10);
                                i0Var3.t0(objU2);
                            }
                            in.swiggy.dls.componentkit.checkbox.a aVar = new in.swiggy.dls.componentkit.checkbox.a(z15, dlsCheckBoxSize, (Function1) objU2);
                            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar2, 12.0f, 8.0f, 8.0f, 8.0f);
                            in.swiggy.dls.componentkit.checkbox.c cVarH = in.swiggy.android.instamart_widgets.di.a.H(i0Var3);
                            if (z13) {
                                i0Var3.j0(-591687896);
                                jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).I();
                                i0Var3.s(false);
                            } else {
                                i0Var3.j0(-591685966);
                                jT0 = com.google.android.gms.dynamite.f.b0(i0Var3).T0();
                                i0Var3.s(false);
                            }
                            in.swiggy.android.widget.griddishfirst.view.di.a.b(aVar, qVarN, new in.swiggy.dls.componentkit.checkbox.c(jT0, cVarH.b, cVarH.f80254c), i0Var3, 0);
                            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                            int iHashCode3 = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, nVar2);
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function4);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, a0VarA2, function5);
                            androidx.compose.runtime.j.r(i0Var3, kVarM3, function6);
                            androidx.activity.a.u(iHashCode3, i0Var3, function7, i0Var3, function8);
                            androidx.compose.runtime.j.r(i0Var3, qVarD3, function9);
                            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) androidx.compose.animation.core.e.a(((Boolean) y2Var.getValue()).booleanValue() ? 9.0f : 8.0f, null, null, i0Var3, 0, 14).getValue()).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                            boolean zI2 = i0Var3.i(view2) | i0Var3.g(function10);
                            Object objU3 = i0Var3.U();
                            if (zI2 || objU3 == w0Var) {
                                objU3 = new o(i111, view2, function10);
                                i0Var3.t0(objU3);
                            }
                            com.facebook.internal.x.g("Use my account details", ((Boolean) y2Var.getValue()).booleanValue() ? TextStyleV2.BODY3_NEUTRAL_REGULAR : TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU3), 0, null, 0, false, null, false, null, null, null, i0Var3, 390, 0, 8176);
                            androidx.compose.animation.o.f(!((Boolean) y2Var.getValue()).booleanValue(), null, androidx.compose.animation.c0.e(null, 3), androidx.compose.animation.c0.f(null, 3), null, androidx.compose.runtime.internal.g.d(234302959, new androidx.compose.foundation.gestures.v(h1VarD6, 8), i0Var3), i0Var3, 1600518, 18);
                            i0Var3.s(true);
                            i0Var3.s(true);
                            boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
                            androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(null, 3);
                            androidx.compose.ui.geometry.c cVar = k2.f2589a;
                            androidx.compose.animation.f0 f0VarA = f0VarE.a(androidx.compose.animation.c0.d(new x0(0.75f, 400.0f, new androidx.compose.ui.unit.m(4294967297L)), 14));
                            Function1 function11 = function1;
                            Function1 function12 = function2;
                            Function1 function13 = function3;
                            androidx.compose.animation.o.f(zBooleanValue, null, f0VarA, null, null, androidx.compose.runtime.internal.g.d(267315221, new androidx.compose.foundation.contextmenu.e(iVar2, function11, function12, function13, 2), i0Var3), i0Var3, 1572870, 26);
                            i0 i0Var4 = i0Var3;
                            h1 h1VarD8 = androidx.compose.runtime.t.d(pVar.f28069a, i0Var4, 0);
                            if (z6) {
                                i0Var4.j0(738308811);
                                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 2), 1.0f);
                                in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD8.getValue();
                                DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                                dlsKeyboardType.getClass();
                                in.swiggy.android.dls.compose.inputfield.model.p pVar2 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 7, 1, null);
                                boolean zG2 = i0Var4.g(function11);
                                Object objU4 = i0Var4.U();
                                if (zG2 || objU4 == w0Var) {
                                    objU4 = new d1(14, function11);
                                    i0Var4.t0(objU4);
                                }
                                Function1 function14 = (Function1) objU4;
                                boolean zG3 = i0Var4.g(function12);
                                Object objU5 = i0Var4.U();
                                if (zG3 || objU5 == w0Var) {
                                    objU5 = new d1(15, function12);
                                    i0Var4.t0(objU5);
                                }
                                Function1 function15 = (Function1) objU5;
                                boolean zI3 = i0Var4.i(view2) | i0Var4.g(function13);
                                Object objU6 = i0Var4.U();
                                if (zI3 || objU6 == w0Var) {
                                    objU6 = new b(3, view2, function13);
                                    i0Var4.t0(objU6);
                                }
                                nVar = nVar2;
                                i110 = 725062821;
                                in.swiggy.address.formV2.ui.common.e.c(qVarE3, aVar2, pVar2, function14, function15, (Function1) objU6, i0Var4, 0);
                                i0Var4 = i0Var4;
                                z10 = false;
                            } else {
                                nVar = nVar2;
                                i110 = 725062821;
                                z10 = false;
                                i0Var4.j0(725062821);
                            }
                            i0Var4.s(z10);
                            if (((Boolean) h1VarD7.getValue()).booleanValue()) {
                                i0Var4.j0(739632387);
                                if (z13) {
                                    i0Var4.j0(739652816);
                                    jB = com.google.android.gms.dynamite.f.b0(i0Var4).l1();
                                    i0Var4.s(false);
                                } else {
                                    i0Var4.j0(739742840);
                                    i0Var4.s(false);
                                    jB = androidx.compose.ui.graphics.i0.b(Color.parseColor("#FFF0CD"));
                                }
                                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                                androidx.compose.ui.q qVarE4 = n2.e(androidx.compose.foundation.layout.k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), 1.0f);
                                m0 m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jB), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jB, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                                com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                com.google.android.gms.dynamite.f.c0(i0Var4).getClass();
                                androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarE4, m0VarZ, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 3), 4);
                                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                int iHashCode4 = Long.hashCode(i0Var4.T);
                                androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
                                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var4, qVarC);
                                i0Var4.n0();
                                if (i0Var4.S) {
                                    i0Var4.l(function4);
                                } else {
                                    i0Var4.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var4, z0VarD, function5);
                                androidx.compose.runtime.j.r(i0Var4, kVarM4, function6);
                                androidx.activity.a.u(iHashCode4, i0Var4, function7, i0Var4, function8);
                                androidx.compose.runtime.j.r(i0Var4, qVarD4, function9);
                                i0 i0Var5 = i0Var4;
                                com.facebook.internal.x.g("Delivery partners can only call on Indian numbers", TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_HIGHLIGHT, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5), 0, null, 0, false, null, false, null, null, null, i0Var5, 438, 0, 8176);
                                i0Var4 = i0Var5;
                                z12 = true;
                                i0Var4.s(true);
                                z11 = false;
                            } else {
                                z11 = false;
                                z12 = true;
                                i0Var4.j0(i110);
                            }
                            i0Var4.s(z11);
                            i0Var4.s(z12);
                        } else {
                            i0Var3.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var2), i0Var, (i11 & 14) | 24624, 12);
            } else {
                i0Var = i0Var2;
                i0Var.j0(-857574285);
            }
            i0Var.s(false);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z6 = z3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final boolean z10 = z6;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.formV2.ui.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j.d(qVar, iVar, pVar, z10, function0, function1, function2, function3, z4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(final in.swiggy.address.formV2.m mVar, in.swiggy.address.formV2.actionHandler.b bVar, androidx.compose.runtime.m mVar2, int i2) {
        i0 i0Var;
        Object addressFormScreenKt$AddressFormScreen$5$1;
        String str;
        int i3;
        w0 w0Var;
        Object addressFormScreenKt$AddressFormScreen$6$1;
        Function0 function0;
        final in.swiggy.address.formV2.actionHandler.b bVar2;
        final int i4;
        in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar;
        Function1 function1;
        in.swiggy.address.formV2.actionHandler.b bVar3 = bVar;
        mVar.getClass();
        bVar3.getClass();
        i0 i0Var2 = (i0) mVar2;
        i0Var2.l0(2141629686);
        int i5 = (i0Var2.i(mVar) ? 4 : 2) | i2 | (i0Var2.g(bVar3) ? 32 : 16);
        final int i6 = 1;
        final int i7 = 0;
        if (i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            boolean zBooleanValue = ((Boolean) androidx.compose.runtime.t.d(mVar.t, i0Var2, 0).getValue()).booleanValue();
            List listJ = kotlin.collections.a0.j("Go to settings", "Select Contacts", "Grant permission to Swiggy");
            boolean zI = i0Var2.i(mVar);
            Object objU = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var2) {
                objU = new Function1() { // from class: in.swiggy.address.formV2.ui.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i8 = i7;
                        in.swiggy.address.formV2.m mVar3 = mVar;
                        AddressFromAnalyticsActions addressFromAnalyticsActions = (AddressFromAnalyticsActions) obj;
                        switch (i8) {
                            case 0:
                                addressFromAnalyticsActions.getClass();
                                mVar3.getClass();
                                if (in.swiggy.address.formV2.k.f27859a[addressFromAnalyticsActions.ordinal()] == 1) {
                                    in.swiggy.address.formV2.analytics.b bVar4 = mVar3.f27868i;
                                    bVar4.getClass();
                                    in.swiggy.address.formV2.analytics.b.i(bVar4, "click-contact-permission-card", "cancel", null, 12);
                                }
                                q0 q0Var = mVar3.s;
                                Boolean bool = Boolean.FALSE;
                                q0Var.getClass();
                                q0Var.l(null, bool);
                                break;
                            default:
                                addressFromAnalyticsActions.getClass();
                                mVar3.getClass();
                                if (in.swiggy.address.formV2.k.f27859a[addressFromAnalyticsActions.ordinal()] == 1) {
                                    in.swiggy.address.formV2.analytics.b bVar5 = mVar3.f27868i;
                                    bVar5.getClass();
                                    in.swiggy.address.formV2.analytics.b.i(bVar5, "click-audio-permission-card", "cancel", null, 12);
                                }
                                q0 q0Var2 = mVar3.w;
                                Boolean bool2 = Boolean.FALSE;
                                q0Var2.getClass();
                                q0Var2.l(null, bool2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU);
            }
            Function1 function2 = (Function1) objU;
            boolean zI2 = i0Var2.i(mVar);
            Object objU2 = i0Var2.U();
            if (zI2 || objU2 == w0Var2) {
                objU2 = new Function0() { // from class: in.swiggy.address.formV2.ui.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i7) {
                            case 0:
                                in.swiggy.address.formV2.m.T3(mVar, true, false, 4);
                                break;
                            case 1:
                                in.swiggy.address.formV2.m.T3(mVar, false, true, 4);
                                break;
                            default:
                                in.swiggy.address.formV2.m.T3(mVar, false, false, 3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU2);
            }
            in.swiggy.address.formV2.ui.common.e.d(zBooleanValue, "Grant permission to select contact", listJ, function2, (Function0) objU2, i0Var2, 432);
            boolean zBooleanValue2 = ((Boolean) androidx.compose.runtime.t.d(mVar.x, i0Var2, 0).getValue()).booleanValue();
            List listJ2 = kotlin.collections.a0.j("Go to settings", "Select Microphone", "Grant permission to Swiggy");
            boolean zI3 = i0Var2.i(mVar);
            Object objU3 = i0Var2.U();
            if (zI3 || objU3 == w0Var2) {
                objU3 = new Function1() { // from class: in.swiggy.address.formV2.ui.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i8 = i6;
                        in.swiggy.address.formV2.m mVar3 = mVar;
                        AddressFromAnalyticsActions addressFromAnalyticsActions = (AddressFromAnalyticsActions) obj;
                        switch (i8) {
                            case 0:
                                addressFromAnalyticsActions.getClass();
                                mVar3.getClass();
                                if (in.swiggy.address.formV2.k.f27859a[addressFromAnalyticsActions.ordinal()] == 1) {
                                    in.swiggy.address.formV2.analytics.b bVar4 = mVar3.f27868i;
                                    bVar4.getClass();
                                    in.swiggy.address.formV2.analytics.b.i(bVar4, "click-contact-permission-card", "cancel", null, 12);
                                }
                                q0 q0Var = mVar3.s;
                                Boolean bool = Boolean.FALSE;
                                q0Var.getClass();
                                q0Var.l(null, bool);
                                break;
                            default:
                                addressFromAnalyticsActions.getClass();
                                mVar3.getClass();
                                if (in.swiggy.address.formV2.k.f27859a[addressFromAnalyticsActions.ordinal()] == 1) {
                                    in.swiggy.address.formV2.analytics.b bVar5 = mVar3.f27868i;
                                    bVar5.getClass();
                                    in.swiggy.address.formV2.analytics.b.i(bVar5, "click-audio-permission-card", "cancel", null, 12);
                                }
                                q0 q0Var2 = mVar3.w;
                                Boolean bool2 = Boolean.FALSE;
                                q0Var2.getClass();
                                q0Var2.l(null, bool2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU3);
            }
            Function1 function3 = (Function1) objU3;
            boolean zI4 = i0Var2.i(mVar);
            Object objU4 = i0Var2.U();
            if (zI4 || objU4 == w0Var2) {
                objU4 = new Function0() { // from class: in.swiggy.address.formV2.ui.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i6) {
                            case 0:
                                in.swiggy.address.formV2.m.T3(mVar, true, false, 4);
                                break;
                            case 1:
                                in.swiggy.address.formV2.m.T3(mVar, false, true, 4);
                                break;
                            default:
                                in.swiggy.address.formV2.m.T3(mVar, false, false, 3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU4);
            }
            in.swiggy.address.formV2.ui.common.e.d(zBooleanValue2, "Grant permission to record audio", listJ2, function3, (Function0) objU4, i0Var2, 432);
            in.swiggy.address.formV2.statemanagers.l lVar = (in.swiggy.address.formV2.statemanagers.l) androidx.compose.runtime.t.d(((in.swiggy.address.formV2.statemanagers.k) mVar.I.getF87262a()).b, i0Var2, 0).getValue();
            int i8 = i5 & 112;
            boolean z = i8 == 32;
            Object objU5 = i0Var2.U();
            if (z || objU5 == w0Var2) {
                str = "Go to settings";
                i3 = 32;
                w0Var = w0Var2;
                addressFormScreenKt$AddressFormScreen$5$1 = new AddressFormScreenKt$AddressFormScreen$5$1(0, bVar3, in.swiggy.address.formV2.actionHandler.b.class, "onDismissDialog", "onDismissDialog()V", 0);
                i0Var2.t0(addressFormScreenKt$AddressFormScreen$5$1);
            } else {
                i3 = 32;
                str = "Go to settings";
                addressFormScreenKt$AddressFormScreen$5$1 = objU5;
                w0Var = w0Var2;
            }
            Function0 function4 = (Function0) ((kotlin.reflect.f) addressFormScreenKt$AddressFormScreen$5$1);
            boolean z2 = i8 == i3;
            Object objU6 = i0Var2.U();
            if (z2 || objU6 == w0Var) {
                function0 = function4;
                addressFormScreenKt$AddressFormScreen$6$1 = new AddressFormScreenKt$AddressFormScreen$6$1(0, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onConfirmAddressClick", "onConfirmAddressClick()V", 0);
                bVar2 = bVar;
                i0Var2.t0(addressFormScreenKt$AddressFormScreen$6$1);
            } else {
                function0 = function4;
                addressFormScreenKt$AddressFormScreen$6$1 = objU6;
                bVar2 = bVar;
            }
            final int i9 = 0;
            in.swiggy.address.formV2.ui.common.e.a(lVar, function0, (Function0) ((kotlin.reflect.f) addressFormScreenKt$AddressFormScreen$6$1), i0Var2, 0);
            if (((Boolean) androidx.compose.runtime.t.d(mVar.z, i0Var2, 0).getValue()).booleanValue()) {
                i0Var2.j0(-447243935);
                boolean z3 = i8 == 32;
                Object objU7 = i0Var2.U();
                if (z3 || objU7 == w0Var) {
                    objU7 = new Function0() { // from class: in.swiggy.address.formV2.ui.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i10 = i9;
                            in.swiggy.address.formV2.actionHandler.b bVar4 = bVar2;
                            switch (i10) {
                                case 0:
                                    bVar4.g(VoiceRecordingAction.DELETE);
                                    break;
                                default:
                                    AddressFromAnalyticsActions addressFromAnalyticsActions = AddressFromAnalyticsActions.DISMISS;
                                    bVar4.getClass();
                                    addressFromAnalyticsActions.getClass();
                                    bVar4.f27832a.O3(false, addressFromAnalyticsActions);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU7);
                }
                Function0 function5 = (Function0) objU7;
                boolean z4 = i8 == 32;
                Object objU8 = i0Var2.U();
                if (z4 || objU8 == w0Var) {
                    i4 = 1;
                    objU8 = new Function0() { // from class: in.swiggy.address.formV2.ui.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i10 = i4;
                            in.swiggy.address.formV2.actionHandler.b bVar4 = bVar2;
                            switch (i10) {
                                case 0:
                                    bVar4.g(VoiceRecordingAction.DELETE);
                                    break;
                                default:
                                    AddressFromAnalyticsActions addressFromAnalyticsActions = AddressFromAnalyticsActions.DISMISS;
                                    bVar4.getClass();
                                    addressFromAnalyticsActions.getClass();
                                    bVar4.f27832a.O3(false, addressFromAnalyticsActions);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var2.t0(objU8);
                } else {
                    i4 = 1;
                }
                in.swiggy.address.formV2.ui.common.b.e(function5, (Function0) objU8, i0Var2, 0);
            } else {
                i4 = 1;
                i0Var2.j0(-451811444);
            }
            i0Var2.s(false);
            in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVarL3 = mVar.L3();
            p0 p0Var = mVar.D;
            if (p0Var == null) {
                Intrinsics.l("formConfig");
                throw null;
            }
            androidx.compose.runtime.t.d(p0Var, i0Var2, 0);
            boolean zBooleanValue3 = ((Boolean) androidx.compose.runtime.t.d(dVarL3.f27936e, i0Var2, 0).getValue()).booleanValue();
            List listJ3 = kotlin.collections.a0.j(str, "Select Camera", "Grant permission to Swiggy");
            int i10 = i8 != 32 ? 0 : i4;
            Object objU9 = i0Var2.U();
            if (i10 != 0 || objU9 == w0Var) {
                objU9 = new coil3.disk.a(bVar2, 10);
                i0Var2.t0(objU9);
            }
            Function1 function6 = (Function1) objU9;
            boolean zI5 = i0Var2.i(mVar);
            Object objU10 = i0Var2.U();
            if (zI5 || objU10 == w0Var) {
                final int i11 = 2;
                objU10 = new Function0() { // from class: in.swiggy.address.formV2.ui.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i11) {
                            case 0:
                                in.swiggy.address.formV2.m.T3(mVar, true, false, 4);
                                break;
                            case 1:
                                in.swiggy.address.formV2.m.T3(mVar, false, true, 4);
                                break;
                            default:
                                in.swiggy.address.formV2.m.T3(mVar, false, false, 3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(objU10);
            }
            in.swiggy.address.formV2.ui.common.e.d(zBooleanValue3, "Grant permission to use camera", listJ3, function6, (Function0) objU10, i0Var2, 432);
            i0Var = i0Var2;
            in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar2 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.c) androidx.compose.runtime.t.d(dVarL3.f27937f, i0Var, 0).getValue();
            int i12 = i8 != 32 ? 0 : i4;
            Object objU11 = i0Var.U();
            if (i12 != 0 || objU11 == w0Var) {
                cVar = cVar2;
                AddressFormScreenKt$AddressFormScreen$11$1 addressFormScreenKt$AddressFormScreen$11$1 = new AddressFormScreenKt$AddressFormScreen$11$1(1, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onDeletePhotoConfirm", "onDeletePhotoConfirm(Lin/swiggy/address/formV2/statemanagers/buildingPhoto/AddressImageItem;)V", 0);
                i0Var.t0(addressFormScreenKt$AddressFormScreen$11$1);
                objU11 = addressFormScreenKt$AddressFormScreen$11$1;
            } else {
                cVar = cVar2;
            }
            Function1 function7 = (Function1) ((kotlin.reflect.f) objU11);
            boolean z5 = i8 == 32;
            Object objU12 = i0Var.U();
            if (z5 || objU12 == w0Var) {
                function1 = function7;
                bVar3 = bVar;
                objU12 = new AddressFormScreenKt$AddressFormScreen$12$1(0, bVar3, in.swiggy.address.formV2.actionHandler.b.class, "onDeletePhotoDismiss", "onDeletePhotoDismiss()V", 0);
                i0Var.t0(objU12);
            } else {
                bVar3 = bVar;
                function1 = function7;
            }
            in.swiggy.android.commons.utils.c.a(cVar, function1, (Function0) ((kotlin.reflect.f) objU12), i0Var, 0);
            androidx.compose.animation.i1.a(null, androidx.compose.runtime.internal.g.d(1009926708, new y(dVarL3, mVar, bVar3), i0Var), i0Var, 48);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(mVar, bVar3, i2);
        }
    }

    public static final void f(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-189200359);
        int i3 = i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BLACK;
            TextColor textColor = TextColor.COLOR_PRIMARY;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.f7014j, i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            m0 m0Var = new m0(0, 0L, 9187343241974906880L, null, kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(wVar.I())));
            i0Var.j0(49132942);
            in.swiggy.android.dls.compose.theme.x xVar = (in.swiggy.android.dls.compose.theme.x) i0Var.k(in.swiggy.android.dls.compose.theme.y.f44895a);
            i0Var.s(false);
            xVar.getClass();
            com.facebook.internal.x.g("RECOMMENDED", textStyleV2, textColor, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.g(qVarO, 0.1f, m0Var, androidx.compose.foundation.shape.g.b(8.0f)), 6.0f, 2.0f), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar2, i2, 0);
        }
    }

    public static final androidx.compose.ui.q g(androidx.compose.ui.q qVar, l lVar, AddressFormFocusField addressFormFocusField) {
        qVar.getClass();
        addressFormFocusField.getClass();
        return j1.b(qVar, new i(0, lVar, addressFormFocusField));
    }
}
