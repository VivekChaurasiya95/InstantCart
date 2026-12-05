package in.swiggy.android.track.editreceiverdetails.ui;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.c0;
import androidx.compose.animation.o;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.composer.common.generictextfield.data.f;
import in.swiggy.android.dls.bottomhalfcards.h;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.inputfield.model.p;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.referral.y;
import in.swiggy.android.tejas.r;
import in.swiggy.android.track.editreceiverdetails.data.FieldUpdateState;
import in.swiggy.android.track.editreceiverdetails.data.TextFieldFocusState;
import in.swiggy.android.track.editreceiverdetails.data.TextFieldUpdate;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final void a(final in.swiggy.android.track.editreceiverdetails.handlers.a aVar, e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, final String str, q qVar, m mVar, int i2) {
        i0 i0Var;
        q qVar2;
        aVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1395133743);
        int i3 = (i0Var2.g(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(e0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(e0Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(e0Var3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(e0Var4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(e0Var5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.g(str) ? 1048576 : 524288;
        }
        int i4 = i3 | 12582912;
        if (i0Var2.Z(i4 & 1, (4793491 & i4) != 4793490)) {
            final h1 h1VarD = t.d(e0Var, i0Var2, (i4 >> 3) & 14);
            final h1 h1VarD2 = t.d(e0Var2, i0Var2, (i4 >> 6) & 14);
            final h1 h1VarD3 = t.d(e0Var3, i0Var2, (i4 >> 9) & 14);
            final h1 h1VarD4 = t.d(e0Var4, i0Var2, (i4 >> 12) & 14);
            final h1 h1VarD5 = t.d(e0Var5, i0Var2, (i4 >> 15) & 14);
            final View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            final l2 l2VarF = f2.f(i0Var2);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.h(new in.swiggy.android.atlas.b(h1VarD, h1VarD2, 2));
                i0Var2.t0(objU);
            }
            y2 y2Var = (y2) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var2.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            final androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) i0Var2.k(i1.q);
            Boolean bool = (Boolean) y2Var.getValue();
            bool.getClass();
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = new EditReceiverHalfCardKt$EditReceiverHalfCard$1$1(h1Var, y2Var, null);
                i0Var2.t0(objU3);
            }
            j.g(i0Var2, bool, (Function2) objU3);
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = t.h(new y(12, y2Var, h1VarD, h1VarD2));
                i0Var2.t0(objU4);
            }
            final y2 y2Var2 = (y2) objU4;
            final boolean z = ((Boolean) h1VarD5.getValue()).booleanValue() || ((Boolean) h1Var.getValue()).booleanValue();
            final boolean z2 = ((FieldUpdateState) h1VarD2.getValue()).getFieldState().f37695f instanceof f;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = new androidx.compose.foundation.text.contextmenu.a(1);
                i0Var2.t0(objU5);
            }
            final kotlin.jvm.functions.e eVar = (kotlin.jvm.functions.e) objU5;
            boolean zE = com.facebook.appevents.c.E((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b));
            long j2 = a0.f7014j;
            boolean z3 = (i4 & 14) == 4;
            Object objU6 = i0Var2.U();
            if (z3 || objU6 == w0Var) {
                objU6 = new a(aVar, 4);
                i0Var2.t0(objU6);
            }
            androidx.compose.runtime.internal.f fVarD = g.d(-675823693, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.track.editreceiverdetails.ui.b
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    in.swiggy.android.track.editreceiverdetails.handlers.a aVar2;
                    in.swiggy.android.track.editreceiverdetails.handlers.a aVar3;
                    ((Boolean) obj2).getClass();
                    m mVar2 = (m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((v) obj).getClass();
                    final int i5 = 1;
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                        n nVar = n.b;
                        q qVarE = n2.e(k.o(k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, f2.g(z2.i(nVar), l2VarF, true)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30.0f, 7), 1.0f);
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3589e, androidx.compose.ui.b.n, i0Var3, 54);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var3, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function0);
                        } else {
                            i0Var3.w0();
                        }
                        j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                        j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                        j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                        final int i6 = 3;
                        x.g("Receiver Details", TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.w(n2.e(nVar, 1.0f), null, 3), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600950, 0, 8096);
                        n1.a(i0Var3, n2.g(nVar, 1.0f));
                        x.g("Editing allowed only once for a order.", TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.w(n2.e(nVar, 1.0f), null, 3), 1, null, 2, false, null, false, null, null, null, i0Var3, 1600950, 0, 8096);
                        q qVarO = k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        in.swiggy.android.composer.common.generictextfield.data.a fieldState = ((FieldUpdateState) h1VarD.getValue()).getFieldState();
                        DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                        dlsKeyboardType.getClass();
                        p pVar = new p(dlsKeyboardType, 3, 6, 1, null);
                        final in.swiggy.android.track.editreceiverdetails.handlers.a aVar4 = aVar;
                        boolean zI = i0Var3.i(aVar4);
                        Object objU7 = i0Var3.U();
                        w0 w0Var2 = l.f6605a;
                        if (zI || objU7 == w0Var2) {
                            final int i7 = 0;
                            objU7 = new Function1() { // from class: in.swiggy.android.track.editreceiverdetails.ui.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    int i8 = i7;
                                    in.swiggy.android.track.editreceiverdetails.handlers.a aVar5 = aVar4;
                                    switch (i8) {
                                        case 0:
                                            String str2 = (String) obj5;
                                            str2.getClass();
                                            aVar5.c(new TextFieldUpdate.ReceiverName(str2));
                                            break;
                                        case 1:
                                            aVar5.b(new TextFieldFocusState.ReceiverName(((Boolean) obj5).booleanValue()));
                                            break;
                                        case 2:
                                            String str3 = (String) obj5;
                                            str3.getClass();
                                            aVar5.c(new TextFieldUpdate.ReceiverPhone(str3));
                                            break;
                                        default:
                                            aVar5.b(new TextFieldFocusState.ReceiverPhone(((Boolean) obj5).booleanValue()));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU7);
                        }
                        Function1 function1 = (Function1) objU7;
                        boolean zI2 = i0Var3.i(aVar4);
                        Object objU8 = i0Var3.U();
                        if (zI2 || objU8 == w0Var2) {
                            objU8 = new Function1() { // from class: in.swiggy.android.track.editreceiverdetails.ui.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    int i8 = i5;
                                    in.swiggy.android.track.editreceiverdetails.handlers.a aVar5 = aVar4;
                                    switch (i8) {
                                        case 0:
                                            String str2 = (String) obj5;
                                            str2.getClass();
                                            aVar5.c(new TextFieldUpdate.ReceiverName(str2));
                                            break;
                                        case 1:
                                            aVar5.b(new TextFieldFocusState.ReceiverName(((Boolean) obj5).booleanValue()));
                                            break;
                                        case 2:
                                            String str3 = (String) obj5;
                                            str3.getClass();
                                            aVar5.c(new TextFieldUpdate.ReceiverPhone(str3));
                                            break;
                                        default:
                                            aVar5.b(new TextFieldFocusState.ReceiverPhone(((Boolean) obj5).booleanValue()));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU8);
                        }
                        Function1 function2 = (Function1) objU8;
                        boolean zI3 = i0Var3.i(aVar4);
                        Object objU9 = i0Var3.U();
                        if (zI3 || objU9 == w0Var2) {
                            aVar2 = aVar4;
                            objU9 = new EditReceiverHalfCardKt$EditReceiverHalfCard$3$1$3$1(1, aVar2, in.swiggy.android.track.editreceiverdetails.handlers.a.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/android/composer/common/generictextfield/data/FieldStateRHS;)V", 0);
                            i0Var3.t0(objU9);
                        } else {
                            aVar2 = aVar4;
                        }
                        kotlin.jvm.functions.e eVar2 = eVar;
                        in.swiggy.android.composer.common.generictextfield.b.a(qVarO, fieldState, pVar, function1, function2, (Function1) ((kotlin.reflect.f) objU9), eVar2, i0Var3, 1572870);
                        q qVarO2 = k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30.0f, 5);
                        in.swiggy.android.composer.common.generictextfield.data.a fieldState2 = ((FieldUpdateState) h1VarD2.getValue()).getFieldState();
                        DlsKeyboardType dlsKeyboardType2 = DlsKeyboardType.Number;
                        dlsKeyboardType2.getClass();
                        final in.swiggy.android.track.editreceiverdetails.handlers.a aVar5 = aVar2;
                        final int i8 = 2;
                        p pVar2 = new p(dlsKeyboardType2, 0, 7, 1, null);
                        boolean zI4 = i0Var3.i(aVar5);
                        Object objU10 = i0Var3.U();
                        if (zI4 || objU10 == w0Var2) {
                            objU10 = new Function1() { // from class: in.swiggy.android.track.editreceiverdetails.ui.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    int i9 = i8;
                                    in.swiggy.android.track.editreceiverdetails.handlers.a aVar6 = aVar5;
                                    switch (i9) {
                                        case 0:
                                            String str2 = (String) obj5;
                                            str2.getClass();
                                            aVar6.c(new TextFieldUpdate.ReceiverName(str2));
                                            break;
                                        case 1:
                                            aVar6.b(new TextFieldFocusState.ReceiverName(((Boolean) obj5).booleanValue()));
                                            break;
                                        case 2:
                                            String str3 = (String) obj5;
                                            str3.getClass();
                                            aVar6.c(new TextFieldUpdate.ReceiverPhone(str3));
                                            break;
                                        default:
                                            aVar6.b(new TextFieldFocusState.ReceiverPhone(((Boolean) obj5).booleanValue()));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU10);
                        }
                        Function1 function3 = (Function1) objU10;
                        boolean zI5 = i0Var3.i(aVar5);
                        Object objU11 = i0Var3.U();
                        if (zI5 || objU11 == w0Var2) {
                            objU11 = new Function1() { // from class: in.swiggy.android.track.editreceiverdetails.ui.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    int i9 = i6;
                                    in.swiggy.android.track.editreceiverdetails.handlers.a aVar6 = aVar5;
                                    switch (i9) {
                                        case 0:
                                            String str2 = (String) obj5;
                                            str2.getClass();
                                            aVar6.c(new TextFieldUpdate.ReceiverName(str2));
                                            break;
                                        case 1:
                                            aVar6.b(new TextFieldFocusState.ReceiverName(((Boolean) obj5).booleanValue()));
                                            break;
                                        case 2:
                                            String str3 = (String) obj5;
                                            str3.getClass();
                                            aVar6.c(new TextFieldUpdate.ReceiverPhone(str3));
                                            break;
                                        default:
                                            aVar6.b(new TextFieldFocusState.ReceiverPhone(((Boolean) obj5).booleanValue()));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU11);
                        }
                        Function1 function4 = (Function1) objU11;
                        boolean zI6 = i0Var3.i(aVar5);
                        Object objU12 = i0Var3.U();
                        if (zI6 || objU12 == w0Var2) {
                            aVar3 = aVar5;
                            objU12 = new EditReceiverHalfCardKt$EditReceiverHalfCard$3$1$6$1(1, aVar3, in.swiggy.android.track.editreceiverdetails.handlers.a.class, "onRHSIconClick", "onRHSIconClick(Lin/swiggy/android/composer/common/generictextfield/data/FieldStateRHS;)V", 0);
                            i0Var3.t0(objU12);
                        } else {
                            aVar3 = aVar5;
                        }
                        in.swiggy.android.composer.common.generictextfield.b.a(qVarO2, fieldState2, pVar2, function3, function4, (Function1) ((kotlin.reflect.f) objU12), eVar2, i0Var3, 1572870);
                        in.swiggy.android.track.editreceiverdetails.handlers.a aVar6 = aVar3;
                        o.f(z, null, c0.e(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, null, 4), 2).a(c0.d(androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 0, null, 6), 14)), null, null, g.d(-1289532891, new androidx.compose.foundation.contextmenu.e(view, aVar6, h1VarD4, str, 6), i0Var3), i0Var3, 1575942, 26);
                        q qVarE2 = n2.e(nVar, 1.0f);
                        in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                        in.swiggy.android.dls.compose.superbutton.f fVar = ((((Boolean) h1VarD5.getValue()).booleanValue() || ((Boolean) y2Var2.getValue()).booleanValue()) && z2) ? in.swiggy.android.dls.compose.superbutton.e.f44492a : in.swiggy.android.dls.compose.superbutton.d.f44487a;
                        in.swiggy.android.dls.compose.superbutton.x xVar = ((Boolean) h1VarD3.getValue()).booleanValue() ? in.swiggy.android.dls.compose.superbutton.v.f44518a : w.f44519a;
                        ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                        androidx.compose.ui.platform.f2 f2Var2 = f2Var;
                        boolean zG = i0Var3.g(f2Var2) | i0Var3.i(aVar6);
                        Object objU13 = i0Var3.U();
                        if (zG || objU13 == w0Var2) {
                            objU13 = new in.swiggy.android.payment.utility.placeorder.e(16, f2Var2, aVar6);
                            i0Var3.t0(objU13);
                        }
                        in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, fVar, xVar, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, "Update receiver details", (String) null, (i) null, (Function0) objU13, 1536), qVarE2, null, null, null, null, i0Var3, 48, 60);
                        i0Var3.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2);
            i0Var = i0Var2;
            h.a(null, 0.9f, j2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, (Function0) objU6, false, zE, fVarD, i0Var, 100663728, 89);
            qVar2 = n.b;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.e(aVar, e0Var, e0Var2, e0Var3, e0Var4, e0Var5, str, qVar2, i2);
        }
    }
}
