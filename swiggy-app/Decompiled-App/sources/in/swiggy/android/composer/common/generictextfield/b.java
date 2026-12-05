package in.swiggy.android.composer.common.generictextfield;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.composer.common.generictextfield.data.c;
import in.swiggy.android.composer.common.generictextfield.data.d;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.inputfield.model.p;
import in.swiggy.android.dls.compose.inputfield.model.v;
import in.swiggy.android.dls.compose.inputfield.model.x;
import in.swiggy.android.dls.compose.inputfield.model.y;
import in.swiggy.android.dls.compose.inputfield.model.z;
import in.swiggy.android.dls.icon.IconColor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final void a(q qVar, in.swiggy.android.composer.common.generictextfield.data.a aVar, p pVar, Function1 function1, Function1 function2, Function1 function3, e eVar, m mVar, int i2) {
        q qVar2;
        i0 i0Var;
        Object aVar2;
        h1 h1Var;
        Object wVar;
        DlsKeyboardType dlsKeyboardType = pVar.f44416a;
        aVar.getClass();
        String str = aVar.f37691a;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        eVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1111086692);
        int i3 = i2 | (i0Var2.g(aVar) ? 32 : 16) | (i0Var2.g(pVar) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function2) ? 16384 : 8192) | (i0Var2.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i3 & 1, (599187 & i3) != 599186)) {
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = w.d(i0Var2);
            }
            r rVar = (r) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var2.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU3 = i0Var2.U();
            if (z || objU3 == w0Var) {
                objU3 = Boolean.valueOf(dlsKeyboardType == DlsKeyboardType.Number);
                i0Var2.t0(objU3);
            }
            boolean zBooleanValue = ((Boolean) objU3).booleanValue();
            boolean z2 = i4 == 256;
            Object objU4 = i0Var2.U();
            if (z2 || objU4 == w0Var) {
                objU4 = Boolean.valueOf(dlsKeyboardType == DlsKeyboardType.Default);
                i0Var2.t0(objU4);
            }
            boolean zBooleanValue2 = ((Boolean) objU4).booleanValue();
            h1 h1VarW = t.w(function3, i0Var2);
            int i5 = i3 & 112;
            boolean zH = (i5 == 32) | i0Var2.h(zBooleanValue) | i0Var2.h(zBooleanValue2) | ((i3 & 7168) == 2048);
            Object objU5 = i0Var2.U();
            if (zH || objU5 == w0Var) {
                h1Var = h1Var2;
                aVar2 = new a(eVar, aVar, zBooleanValue, zBooleanValue2, function1, h1Var);
                i0Var2.t0(aVar2);
            } else {
                aVar2 = objU5;
                h1Var = h1Var2;
            }
            Function1 function4 = (Function1) aVar2;
            boolean z3 = (57344 & i3) == 16384;
            Object objU6 = i0Var2.U();
            if (z3 || objU6 == w0Var) {
                objU6 = new androidx.compose.foundation.text.t(function2, h1Var, 6);
                i0Var2.t0(objU6);
            }
            Function1 function5 = (Function1) objU6;
            boolean z4 = aVar.f37692c;
            String str2 = aVar.b;
            in.swiggy.android.widget.list.label.di.a aVar3 = aVar.f37695f;
            d dVar = aVar.f37696g;
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean z5 = r21 == 32;
            Object objU7 = i0Var2.U();
            if (z5 || objU7 == w0Var) {
                objU7 = new GenericTextFieldKt$GenericTextField$1$1(aVar, rVar, null);
                i0Var2.t0(objU7);
            }
            j.g(i0Var2, boolValueOf, (Function2) objU7);
            boolean zG = i0Var2.g(dVar);
            Object objU8 = i0Var2.U();
            if (zG || objU8 == w0Var) {
                if (dVar instanceof in.swiggy.android.composer.common.generictextfield.data.b) {
                    objU8 = new in.swiggy.android.dls.compose.inputfield.model.t(new in.swiggy.android.dls.icon.compose.b(((in.swiggy.android.composer.common.generictextfield.data.b) dVar).f37697a), IconColor.TEXT_COLOR_MED_EMPHASIS, new in.swiggy.android.dls.a("Phone Picker", "Phone Picker"), new in.swiggy.android.commonapp.search.compose.result.r(25, aVar, h1VarW));
                } else {
                    if (!Intrinsics.e(dVar, c.f37698a)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    objU8 = null;
                }
                i0Var2.t0(objU8);
            } else {
                rVar = rVar;
                function5 = function5;
            }
            v vVar = (v) objU8;
            boolean zH2 = i0Var2.h(((Boolean) h1Var.getValue()).booleanValue()) | i0Var2.g(str) | i0Var2.g(aVar3) | i0Var2.g(vVar);
            Object objU9 = i0Var2.U();
            if (zH2 || objU9 == w0Var) {
                if (((Boolean) h1Var.getValue()).booleanValue()) {
                    wVar = aVar3 instanceof in.swiggy.android.composer.common.generictextfield.data.e ? new x(((in.swiggy.android.composer.common.generictextfield.data.e) aVar3).f37699d, vVar, true, null, 8) : new x(null, vVar, false, null, 12);
                } else if (aVar3 instanceof in.swiggy.android.composer.common.generictextfield.data.e) {
                    wVar = new in.swiggy.android.dls.compose.inputfield.model.w(((in.swiggy.android.composer.common.generictextfield.data.e) aVar3).f37699d, aVar.f37693d, vVar, true, null, 16);
                } else {
                    boolean z6 = str.length() > 0;
                    boolean z7 = aVar.f37693d;
                    if (z6) {
                        wVar = new in.swiggy.android.dls.compose.inputfield.model.w(null, z7, vVar, false, null, 16);
                    } else {
                        objU9 = new y(null, z7, vVar);
                    }
                    i0Var2.t0(objU9);
                }
                objU9 = wVar;
                i0Var2.t0(objU9);
            }
            z zVar = (z) objU9;
            boolean zG2 = i0Var2.g(str2) | i0Var2.g(str) | i0Var2.g(zVar);
            Object objU10 = i0Var2.U();
            if (zG2 || objU10 == w0Var) {
                objU10 = new in.swiggy.android.dls.compose.inputfield.model.q(str2, str, zVar, pVar);
                i0Var2.t0(objU10);
            }
            in.swiggy.android.dls.compose.inputfield.model.q qVar3 = (in.swiggy.android.dls.compose.inputfield.model.q) objU10;
            Object objU11 = i0Var2.U();
            if (objU11 == w0Var) {
                int length = str.length();
                objU11 = t.p(new androidx.compose.ui.text.input.y(4, str, com.facebook.appevents.j.e(length, length)));
                i0Var2.t0(objU11);
            }
            h1 h1Var3 = (h1) objU11;
            Boolean bool = (Boolean) h1Var.getValue();
            bool.getClass();
            boolean z8 = r21 == 32;
            Object objU12 = i0Var2.U();
            if (z8 || objU12 == w0Var) {
                objU12 = new GenericTextFieldKt$GenericTextField$2$1(aVar, h1Var3, h1Var, null);
                i0Var2.t0(objU12);
            }
            j.g(i0Var2, bool, (Function2) objU12);
            boolean z9 = i5 == 32;
            Object objU13 = i0Var2.U();
            if (z9 || objU13 == w0Var) {
                objU13 = new GenericTextFieldKt$GenericTextField$3$1(h1Var3, aVar, null);
                i0Var2.t0(objU13);
            }
            j.g(i0Var2, str, (Function2) objU13);
            qVar2 = qVar;
            i0Var = i0Var2;
            com.bumptech.glide.e.b(qVar3, androidx.compose.ui.focus.t.c(qVar2, rVar), function4, function5, null, h1Var3, false, i0Var, 196608, 208);
        } else {
            qVar2 = qVar;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(qVar2, aVar, pVar, function1, function2, function3, eVar, i2, 3);
        }
    }
}
