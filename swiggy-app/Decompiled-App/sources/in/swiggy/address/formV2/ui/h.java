package in.swiggy.address.formV2.ui;

import android.view.View;
import androidx.compose.animation.core.d1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.b3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    public static final void a(androidx.compose.ui.q qVar, in.swiggy.address.formV2.statemanagers.c cVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-689401136);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(cVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            in.swiggy.address.formV2.ui.common.b.b(qVar, "Delivery Instructions", "(Recommended)", androidx.compose.runtime.internal.g.d(159726755, new c(cVar, function1, function2, function3, function4), i0Var), i0Var, (i3 & 14) | 25008, 8);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(qVar, cVar, function1, function2, function3, function4, i2, 3);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, final in.swiggy.address.formV2.statemanagers.c cVar, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1318387423);
        int i3 = i2 | 6 | (i0Var2.g(cVar) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function3) ? 16384 : 8192) | (i0Var2.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            final View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            final j0 j0Var = (j0) i0Var2.k(k0.f44780a);
            final h1 h1VarD = androidx.compose.runtime.t.d(cVar.f27957c, i0Var2, 0);
            h1 h1VarW = androidx.compose.runtime.t.w((VoiceRecordingState) h1VarD.getValue(), i0Var2);
            boolean zG = ((i3 & 458752) == 131072) | i0Var2.g(h1VarW);
            Object objU = i0Var2.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new d(h1VarW, function4);
                i0Var2.t0(objU);
            }
            in.swiggy.address.v5.utils.e.a(null, (Function2) objU, i0Var2, 0);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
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
            h1 h1VarD2 = androidx.compose.runtime.t.d(cVar.b, i0Var2, 0);
            final h1 h1VarD3 = androidx.compose.runtime.t.d(cVar.f27956a, i0Var2, 0);
            Boolean bool = (Boolean) h1VarD2.getValue();
            bool.getClass();
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1299541832, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.formV2.ui.e
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    ((Integer) obj4).getClass();
                    ((androidx.compose.animation.h) obj).getClass();
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    final View view2 = view;
                    final y2 y2Var = h1VarD3;
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zBooleanValue) {
                        i0 i0Var3 = (i0) mVar2;
                        i0Var3.j0(184577756);
                        i0Var3.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var3.s(false);
                        d0Var.getClass();
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.k(nVar2, 16.0f), 1.0f);
                        i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(22.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var3, 54);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function5 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function5);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                        String str = ((in.swiggy.address.formV2.statemanagers.common.a) y2Var.getValue()).f27961a;
                        if (str.length() == 0) {
                            str = "Instructions to reach location";
                        }
                        com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                        if (((in.swiggy.address.formV2.statemanagers.common.a) y2Var.getValue()).f27968i instanceof in.swiggy.address.formV2.statemanagers.common.c) {
                            i0Var3.j0(2067754002);
                            boolean zI = i0Var3.i(view2);
                            final Function1 function6 = function3;
                            boolean zG2 = zI | i0Var3.g(function6) | i0Var3.g(y2Var);
                            Object objU2 = i0Var3.U();
                            if (zG2 || objU2 == w0Var) {
                                objU2 = new Function0() { // from class: in.swiggy.address.formV2.ui.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                                        function6.invoke(((in.swiggy.address.formV2.statemanagers.common.a) y2Var.getValue()).f27968i);
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var3.t0(objU2);
                            }
                            androidx.compose.ui.q qVarV = in.swiggy.android.network.interceptors.v.v(nVar2, (Function0) objU2);
                            in.swiggy.address.formV2.statemanagers.common.e eVar = ((in.swiggy.address.formV2.statemanagers.common.a) y2Var.getValue()).f27968i;
                            eVar.getClass();
                            com.facebook.internal.x.g(((in.swiggy.address.formV2.statemanagers.common.c) eVar).f27972a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.SPECIAL_BUTTON_TEXT, qVarV, 0, null, 0, false, null, false, null, null, null, i0Var3, 432, 0, 8176);
                        } else {
                            i0Var3.j0(2061844875);
                        }
                        i0Var3.s(false);
                        i0Var3.s(true);
                        i0Var3.s(false);
                    } else {
                        i0 i0Var4 = (i0) mVar2;
                        i0Var4.j0(186201629);
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
                        int iHashCode3 = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, nVar2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function7 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function7);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var4, kVarM3, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var4, qVarD3, androidx.compose.ui.node.f.f7794d);
                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                        com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var4, i0Var4);
                        androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.foundation.layout.k.n(nVar2, 12.0f, 8.0f, 12.0f, 12.0f), 1.0f);
                        in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) y2Var.getValue();
                        DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                        dlsKeyboardType.getClass();
                        in.swiggy.android.dls.compose.inputfield.model.p pVar = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 6, 1, null);
                        Function1 function8 = function1;
                        boolean zG3 = i0Var4.g(function8);
                        Object objU3 = i0Var4.U();
                        if (zG3 || objU3 == w0Var) {
                            objU3 = new d1(4, function8);
                            i0Var4.t0(objU3);
                        }
                        Function1 function9 = (Function1) objU3;
                        Function1 function10 = function2;
                        boolean zG4 = i0Var4.g(function10);
                        Object objU4 = i0Var4.U();
                        if (zG4 || objU4 == w0Var) {
                            objU4 = new d1(5, function10);
                            i0Var4.t0(objU4);
                        }
                        in.swiggy.address.formV2.ui.common.b.a(qVarE2, aVar, pVar, function9, (Function1) objU4, new in.swiggy.android.dls.compose.inputfield.model.b(), i0Var4, 0);
                        in.swiggy.address.formV2.statemanagers.c cVar2 = cVar;
                        h1 h1VarC = androidx.compose.runtime.t.c(cVar2.f27958d, in.swiggy.address.formV2.statemanagers.common.z.f27999g, null, i0Var4, 48, 2);
                        h1 h1VarD4 = androidx.compose.runtime.t.d(cVar2.f27959e, i0Var4, 0);
                        com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
                        com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var4, i0Var4);
                        androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(n2.e(n2.g(androidx.compose.foundation.layout.k.o(nVar2, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 46.0f), 1.0f), 1.0f, com.google.android.gms.dynamite.f.b0(i0Var4).m1(), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var4, j0Var.f44774d)));
                        VoiceRecordingState voiceRecordingState = (VoiceRecordingState) h1VarD.getValue();
                        in.swiggy.address.formV2.statemanagers.common.e0 e0Var = (in.swiggy.address.formV2.statemanagers.common.e0) h1VarC.getValue();
                        String str2 = (String) h1VarD4.getValue();
                        boolean zI2 = i0Var4.i(view2);
                        Function1 function11 = function4;
                        boolean zG5 = zI2 | i0Var4.g(function11);
                        Object objU5 = i0Var4.U();
                        if (zG5 || objU5 == w0Var) {
                            objU5 = new b(0, view2, function11);
                            i0Var4.t0(objU5);
                        }
                        in.swiggy.android.discovery.b.i(qVarO, qVarF, voiceRecordingState, e0Var, str2, (Function1) objU5, i0Var4, 0);
                        i0Var4.s(true);
                        i0Var4.s(false);
                    }
                    return Unit.f87273a;
                }
            }, i0Var2);
            i0Var = i0Var2;
            androidx.compose.animation.f.b(bool, null, null, null, null, null, fVarD, i0Var, 1572864, 62);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(qVar2, cVar, function1, function2, function3, function4, i2);
        }
    }
}
