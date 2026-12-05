package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionMatchHourCoordinator$callbacks$6 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        kotlinx.coroutines.flow.q0 q0Var = ((z5) this.receiver).f35964d;
        if (!((in.swiggy.matchhours.ui.compose.i) q0Var.getValue()).b) {
            q0Var.l(null, new in.swiggy.matchhours.ui.compose.i());
        }
        return Unit.f87273a;
    }
}
