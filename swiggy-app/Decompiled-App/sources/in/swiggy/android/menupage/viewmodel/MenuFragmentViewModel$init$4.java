package in.swiggy.android.menupage.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFragmentViewModel$init$4 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        s sVar = (s) this.receiver;
        sVar.T4().g(new MenuFragmentViewModel$observeMatchState$1(1, sVar, s.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0), new f(sVar, 5), null);
        return Unit.f87273a;
    }
}
