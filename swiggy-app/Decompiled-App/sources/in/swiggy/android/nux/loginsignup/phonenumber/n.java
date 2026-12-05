package in.swiggy.android.nux.loginsignup.phonenumber;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.text.input.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60798a;
    public final /* synthetic */ k b;

    public /* synthetic */ n(k kVar, int i2) {
        this.f60798a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        y yVarA;
        int i2 = this.f60798a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                y yVar = (y) obj;
                yVar.getClass();
                kVar.b4(yVar, null);
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                w2 w2Var = (w2) kVar.t2;
                String str = ((y) w2Var.getValue()).f8540a.b;
                h1 h1Var = kVar.s2;
                if (zBooleanValue) {
                    kVar.W3(kVar.u2 ? StringsKt.i0('+', str, str) : "");
                    kVar.v2 = true;
                    yVarA = y.a((y) w2Var.getValue(), null, com.facebook.appevents.j.e(1, str.length()), 5);
                } else {
                    y yVar2 = (y) w2Var.getValue();
                    int length = str.length();
                    yVarA = y.a(yVar2, null, com.facebook.appevents.j.e(length, length), 5);
                }
                ((w2) h1Var).setValue(yVarA);
                if (!zBooleanValue) {
                    kVar.z2.f(false);
                    q0 q0Var = kVar.A2;
                    Boolean bool = Boolean.FALSE;
                    q0Var.getClass();
                    q0Var.l(null, bool);
                }
                break;
        }
        return Unit.f87273a;
    }
}
