package in.swiggy.android.compose.instamart.print.composable;

import in.swiggy.android.compose.instamart.print.viewmodel.b0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartPrintPreviewScreenKt$PreviewBody$1$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) this.receiver;
        q0 q0Var = kVar.w;
        in.swiggy.android.feature.print.model.k kVar2 = kVar.f33694d.f49717d;
        if (kVar2 != null) {
            ArrayList arrayList = kVar2.f49742a;
            if (iIntValue >= 0 && iIntValue < arrayList.size()) {
                kVar.K = iIntValue;
                q0 q0Var2 = kVar.G;
                Integer numValueOf = Integer.valueOf(iIntValue);
                q0Var2.getClass();
                q0Var2.l(null, numValueOf);
                Object value = q0Var.getValue();
                b0 b0Var = value instanceof b0 ? (b0) value : null;
                if (b0Var != null) {
                    q0Var.l(null, b0.a(b0Var, null, kVar.p4((in.swiggy.android.feature.print.model.b) arrayList.get(iIntValue)), false, false, false, 61));
                }
            }
        }
        return Unit.f87273a;
    }
}
