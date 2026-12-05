package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.runtime.i0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69125a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f69126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f69127d;

    public /* synthetic */ c(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        this.f69125a = 2;
        this.f69126c = str;
        this.f69127d = textStyleV2;
        this.b = textColor;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69125a;
        Object obj3 = this.b;
        Object obj4 = this.f69127d;
        Object obj5 = this.f69126c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                androidx.transition.o.d((a) obj5, (in.swiggy.android.widget.cart.crouton.compose.kit.f) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
            case 1:
                ((Integer) obj2).getClass();
                g.a((in.swiggy.android.widget.cart.crouton.compose.kit.h) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                String str = (String) obj5;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj4;
                TextColor textColor = (TextColor) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.n.b, 1, null, 1, false, null, false, null, null, androidx.compose.ui.text.style.k.b, i0Var, 0, 0, 1952);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(int i2, int i3, androidx.compose.ui.q qVar, Object obj, Object obj2) {
        this.f69125a = i3;
        this.f69126c = obj;
        this.f69127d = obj2;
        this.b = qVar;
    }
}
