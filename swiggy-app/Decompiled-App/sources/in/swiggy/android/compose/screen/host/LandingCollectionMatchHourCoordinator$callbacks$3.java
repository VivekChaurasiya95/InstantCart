package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionMatchHourCoordinator$callbacks$3 extends FunctionReferenceImpl implements Function1<in.swiggy.matchhours_kit.state.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
        fVar.getClass();
        z5 z5Var = (z5) this.receiver;
        in.swiggy.matchhours.viewmodel.b bVar = z5Var.f35962a;
        in.swiggy.matchhours.state.a aVar = bVar.s;
        if (aVar != null) {
            ((in.swiggy.matchhours.state.b) aVar).f85146g = true;
        }
        Function0 function0 = bVar.o;
        if (function0 != null) {
            function0.invoke();
        }
        Object obj2 = bVar.f85336f.get();
        obj2.getClass();
        ((in.swiggy.matchhours.analytics.b) ((in.swiggy.matchhours.analytics.a) obj2)).d(bVar.f85333c, fVar);
        z5Var.b();
        return Unit.f87273a;
    }
}
