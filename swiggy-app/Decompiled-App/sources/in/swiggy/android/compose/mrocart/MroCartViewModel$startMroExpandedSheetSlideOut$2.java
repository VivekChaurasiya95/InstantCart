package in.swiggy.android.compose.mrocart;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MroCartViewModel$startMroExpandedSheetSlideOut$2 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        x xVar = (x) this.receiver;
        xVar.q = false;
        xVar.n = false;
        xVar.p = false;
        q0 q0Var = xVar.f33827l;
        q0Var.l(null, t.a((t) q0Var.getValue(), false, null, null, false, false, null, false, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE));
        xVar.m(xVar.y, false);
        xVar.u();
        return Unit.f87273a;
    }
}
