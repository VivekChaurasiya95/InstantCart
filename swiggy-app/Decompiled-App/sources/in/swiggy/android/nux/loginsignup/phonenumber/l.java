package in.swiggy.android.nux.loginsignup.phonenumber;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.input.y;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import defpackage.w;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.inputfield.model.q;
import in.swiggy.android.dls.compose.inputfield.model.s;
import in.swiggy.android.dls.compose.inputfield.model.x;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60795a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(k kVar) {
        this.f60795a = 0;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        q qVar;
        int i2 = this.f60795a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h1 h1VarD0 = com.google.android.gms.dynamite.f.D0(kVar.C, i0Var);
                    h1 h1VarD1 = com.google.android.gms.dynamite.f.D0(kVar.D, i0Var);
                    h1 h1VarC0 = com.google.android.gms.dynamite.f.C0(kVar.A1, i0Var);
                    h1 h1VarC1 = com.google.android.gms.dynamite.f.C0(kVar.C1, i0Var);
                    Object objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var) {
                        objU = w.d(i0Var);
                    }
                    r rVar = (r) objU;
                    h1 h1VarD = t.d(((LifecycleOwner) i0Var.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle().getCurrentStateFlow(), i0Var, 0);
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        String str = (String) h1VarD0.getValue();
                        String str2 = str == null ? "" : str;
                        String str3 = (String) h1VarD0.getValue();
                        if (str3 == null) {
                            str3 = "";
                        }
                        int length = str3.length();
                        objU2 = t.p(new y(4, str2, com.facebook.appevents.j.e(length, length)));
                        i0Var.t0(objU2);
                    }
                    h1 h1Var = (h1) objU2;
                    String str4 = (String) h1VarD0.getValue();
                    boolean zG = i0Var.g(h1VarD0);
                    Object objU3 = i0Var.U();
                    if (zG || objU3 == w0Var) {
                        objU3 = new PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$1$1(h1Var, h1VarD0, null);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.runtime.j.g(i0Var, str4, (Function2) objU3);
                    Lifecycle.State state = (Lifecycle.State) h1VarD.getValue();
                    boolean zG2 = i0Var.g(h1VarD) | i0Var.i(kVar);
                    Object objU4 = i0Var.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$2$1(kVar, h1VarD, rVar, null);
                        i0Var.t0(objU4);
                    }
                    androidx.compose.runtime.j.g(i0Var, state, (Function2) objU4);
                    boolean zG3 = i0Var.g((String) h1VarD0.getValue()) | i0Var.g((String) h1VarD1.getValue()) | i0Var.h(((Boolean) h1VarC1.getValue()).booleanValue());
                    Object objU5 = i0Var.U();
                    if (zG3 || objU5 == w0Var) {
                        if (((Boolean) h1VarC1.getValue()).booleanValue()) {
                            String str5 = (String) h1VarD0.getValue();
                            String str6 = str5 != null ? str5 : "";
                            com.facebook.appevents.cloudbridge.c rVar2 = ((Boolean) kVar.m2.getF87262a()).booleanValue() ? new in.swiggy.android.dls.compose.inputfield.model.r(kVar.y2, kVar.t2, new n(kVar, 0), new n(kVar, 1)) : new s();
                            String str7 = (String) h1VarD1.getValue();
                            String str8 = (str7 == null || str7.length() == 0) ? null : (String) h1VarD1.getValue();
                            String str9 = (String) h1VarD1.getValue();
                            qVar = new q("Mobile Number", str6, new x(str8, null, !(str9 == null || str9.length() == 0), rVar2, 2), new in.swiggy.android.dls.compose.inputfield.model.p(DlsKeyboardType.Number, null, 30));
                        } else {
                            String str10 = (String) h1VarD0.getValue();
                            qVar = new q("Mobile Number", str10 != null ? str10 : "", new in.swiggy.android.dls.compose.inputfield.model.w(null, true, null, false, new s(), 12), new in.swiggy.android.dls.compose.inputfield.model.p(DlsKeyboardType.Number, null, 30));
                        }
                        objU5 = qVar;
                        i0Var.t0(objU5);
                    }
                    q qVar2 = (q) objU5;
                    boolean zBooleanValue = ((Boolean) h1VarC0.getValue()).booleanValue();
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    if (zBooleanValue) {
                        i0Var.j0(-1656447105);
                        boolean zI = i0Var.i(kVar);
                        Object objU6 = i0Var.U();
                        if (zI || objU6 == w0Var) {
                            objU6 = new PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$3$1(kVar);
                            i0Var.t0(objU6);
                        }
                        Function1 function1 = (Function1) ((kotlin.reflect.f) objU6);
                        Object objU7 = i0Var.U();
                        if (objU7 == w0Var) {
                            objU7 = new in.swiggy.android.mvvm.home.viewmodel.t(2);
                            i0Var.t0(objU7);
                        }
                        com.bumptech.glide.e.b(qVar2, nVar, function1, (Function1) objU7, rVar, h1Var, false, i0Var, 224256, 192);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1656117761);
                        boolean zI2 = i0Var.i(kVar);
                        Object objU8 = i0Var.U();
                        if (zI2 || objU8 == w0Var) {
                            PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$5$1 phoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$5$1 = new PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$5$1(1, kVar, k.class, "validateMobileNumber", "validateMobileNumber(Ljava/lang/String;)Z", 0);
                            i0Var.t0(phoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$5$1);
                            objU8 = phoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$5$1;
                        }
                        Function1 function2 = (Function1) ((kotlin.reflect.f) objU8);
                        Object objU9 = i0Var.U();
                        if (objU9 == w0Var) {
                            objU9 = new in.swiggy.android.mvvm.home.viewmodel.t(3);
                            i0Var.t0(objU9);
                        }
                        com.bumptech.glide.e.b(qVar2, nVar, function2, (Function1) objU9, rVar, h1Var, false, i0Var, 224256, 192);
                        i0Var.s(false);
                    }
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                k kVar2 = (k) obj3;
                in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) obj;
                String str11 = (String) obj2;
                dVar.getClass();
                str11.getClass();
                String strValueOf = String.valueOf(dVar.f60874a);
                y yVar = (y) ((w2) kVar2.t2).getValue();
                String strK = w.k("+", strValueOf);
                int length2 = strValueOf.length();
                kVar2.b4(y.b(yVar, strK, com.facebook.appevents.j.e(length2, length2), 4), str11);
                q0 q0Var = kVar2.A2;
                Boolean bool = Boolean.TRUE;
                q0Var.getClass();
                q0Var.l(null, bool);
                break;
            default:
                PhoneNumberFragmentV3 phoneNumberFragmentV3 = (PhoneNumberFragmentV3) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = PhoneNumberFragmentV3.y1;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o.a((k) phoneNumberFragmentV3.u1(), null, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(Object obj, int i2) {
        this.f60795a = i2;
        this.b = obj;
    }
}
