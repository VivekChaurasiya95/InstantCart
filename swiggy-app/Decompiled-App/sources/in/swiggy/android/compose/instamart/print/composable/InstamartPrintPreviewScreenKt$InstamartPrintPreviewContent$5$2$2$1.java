package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.compose.instamart.print.viewmodel.a0;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.compose.screen.host.u1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$InstamartPrintPreviewContent$5$2$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        q0 q0Var = kVar.A;
        a0 a0Var = (a0) q0Var.getValue();
        if (a0Var != null) {
            String str = a0Var.f33660e;
            String str2 = a0Var.b;
            q0Var.k(null);
            int i2 = in.swiggy.android.compose.instamart.print.viewmodel.i.f33690a[a0Var.f33657a.ordinal()];
            if (i2 == 1 || i2 == 2) {
                if (str == null) {
                    str = "";
                }
                kVar.k4(str, str2);
            } else if (i2 == 3) {
                if (str == null) {
                    str = "";
                }
                kVar.h4("server error", str2, str);
                a2 a2Var = kVar.s;
                a2Var.f34619a.a(u1.f35670a);
            }
        }
        return Unit.f87273a;
    }
}
