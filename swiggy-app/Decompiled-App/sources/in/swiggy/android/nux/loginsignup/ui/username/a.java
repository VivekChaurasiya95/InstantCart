package in.swiggy.android.nux.loginsignup.ui.username;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.ui.n;
import androidx.compose.ui.text.input.y;
import com.facebook.appevents.j;
import in.swiggy.android.dls.compose.inputfield.model.p;
import in.swiggy.android.dls.compose.inputfield.model.q;
import in.swiggy.android.dls.compose.inputfield.model.x;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60853a = 1;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(SignUpFragmentV3 signUpFragmentV3) {
        this.b = signUpFragmentV3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f60853a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = t.p(Boolean.FALSE);
                        i0Var.t0(objU);
                    }
                    final h1 h1Var = (h1) objU;
                    h1 h1VarD0 = com.google.android.gms.dynamite.f.D0(fVar.B, i0Var);
                    h1 h1VarD1 = com.google.android.gms.dynamite.f.D0(fVar.L, i0Var);
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = t.p(null);
                        i0Var.t0(objU2);
                    }
                    h1 h1Var2 = (h1) objU2;
                    Object objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = t.p(Boolean.FALSE);
                        i0Var.t0(objU3);
                    }
                    h1 h1Var3 = (h1) objU3;
                    Object objU4 = i0Var.U();
                    if (objU4 == w0Var) {
                        String str = (String) h1VarD0.getValue();
                        if (str == null) {
                            str = "";
                        }
                        String str2 = (String) h1VarD0.getValue();
                        if (str2 == null) {
                            str2 = "";
                        }
                        int length = str2.length();
                        objU4 = t.p(new y(4, str, j.e(length, length)));
                        i0Var.t0(objU4);
                    }
                    h1 h1Var4 = (h1) objU4;
                    String str3 = (String) h1VarD0.getValue();
                    boolean zG = i0Var.g(h1VarD0);
                    Object objU5 = i0Var.U();
                    if (zG || objU5 == w0Var) {
                        objU5 = new NameTextFieldV2Kt$NameTextFieldV2$1$1$1(h1Var4, h1VarD0, null);
                        i0Var.t0(objU5);
                    }
                    androidx.compose.runtime.j.g(i0Var, str3, (Function2) objU5);
                    String str4 = (String) h1VarD1.getValue();
                    if (str4 != null && str4.length() != 0) {
                        h1Var2.setValue((String) h1VarD1.getValue());
                        h1Var3.setValue(Boolean.TRUE);
                    }
                    String str5 = (String) h1VarD0.getValue();
                    q qVar = new q("Enter Full Name", str5 != null ? str5 : "", new x((String) h1Var2.getValue(), null, ((Boolean) h1Var3.getValue()).booleanValue(), null, 10), new p(null, null, 31));
                    boolean zI = i0Var.i(fVar);
                    Object objU6 = i0Var.U();
                    if (zI || objU6 == w0Var) {
                        objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(14, fVar, h1Var2, h1Var3);
                        i0Var.t0(objU6);
                    }
                    Function1 function1 = (Function1) objU6;
                    Object objU7 = i0Var.U();
                    if (objU7 == w0Var) {
                        objU7 = new Function1() { // from class: in.swiggy.android.nux.loginsignup.ui.username.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                Boolean bool = (Boolean) obj4;
                                bool.booleanValue();
                                h1Var.setValue(bool);
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU7);
                    }
                    com.bumptech.glide.e.b(qVar, n.b, function1, (Function1) objU7, null, h1Var4, false, i0Var, 199680, 208);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                SignUpFragmentV3 signUpFragmentV3 = (SignUpFragmentV3) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = SignUpFragmentV3.c1;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.listingkit.e.f((f) signUpFragmentV3.u1(), null, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(f fVar) {
        this.b = fVar;
    }
}
