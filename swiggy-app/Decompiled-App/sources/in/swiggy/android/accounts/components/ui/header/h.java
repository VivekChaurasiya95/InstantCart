package in.swiggy.android.accounts.components.ui.header;

import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.v3;
import androidx.compose.runtime.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29444a = 0;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29445c;

    public /* synthetic */ h(int i2, String str, Function0 function0) {
        this.f29445c = str;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29444a;
        String str = this.f29445c;
        Function0 function0 = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                t.e(str, function0, mVar, androidx.compose.runtime.j.t(7));
                break;
            default:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zG = i0Var.g(function0);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(4, function0);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarA = n2.a(androidx.compose.ui.draw.n.a(in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "error_button"), androidx.compose.foundation.shape.g.b(4.0f)), 1.0f, 1.0f);
                    c2 c2Var = androidx.compose.material.t.f5979a;
                    androidx.compose.material.l.a((Function0) objU, qVarA, false, null, null, androidx.compose.material.t.a(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.error_button_color), 0L, 0L, 0L, i0Var, 0, 14), androidx.compose.foundation.layout.k.a(), androidx.compose.runtime.internal.g.d(1186944799, new v3(str, 6), i0Var), i0Var, 905969664, 124);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(String str, Function0 function0) {
        this.b = function0;
        this.f29445c = str;
    }
}
