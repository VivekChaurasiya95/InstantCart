package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeScreenKt$MenuComposeScreen$7$14$7$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        pb pbVar = (pb) this.receiver;
        m8 m8Var = (m8) pbVar.r2.getValue();
        if (iIntValue != m8Var.b && iIntValue >= 0 && iIntValue < m8Var.f35242a.size()) {
            pbVar.P3(m8Var, iIntValue);
            pbVar.A4();
        }
        return Unit.f87273a;
    }
}
