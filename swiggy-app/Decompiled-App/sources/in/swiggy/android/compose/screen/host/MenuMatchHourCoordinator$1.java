package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuMatchHourCoordinator$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        td tdVar = (td) this.receiver;
        tdVar.f35646a.g(new a8(26), new MenuMatchHourCoordinator$observeMatchState$2(1, tdVar, td.class, "showMatchHour", "showMatchHour(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), null);
        return Unit.f87273a;
    }
}
