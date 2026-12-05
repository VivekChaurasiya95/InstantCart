package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionMatchHourCoordinator$observeMatchState$2 extends FunctionReferenceImpl implements Function1<in.swiggy.matchhours_kit.state.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strA;
        in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
        fVar.getClass();
        z5 z5Var = (z5) this.receiver;
        in.swiggy.android.mvvm.services.k kVar = z5Var.f35963c;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar = fVar.a().f85344a;
        kotlinx.coroutines.flow.q0 q0Var = z5Var.f35964d;
        if ((eVar != null ? eVar.a() : null) == MediaCreativeType.Lottie) {
            strA = eVar.b();
            if (strA == null) {
                strA = "";
            }
        } else {
            strA = z5Var.a(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_100dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_100dp), eVar != null ? eVar.b() : null);
        }
        in.swiggy.matchhours.ui.compose.i iVar = new in.swiggy.matchhours.ui.compose.i(fVar, true, strA, z5Var.a(-1, -1, eVar != null ? eVar.i() : null), z5Var.a(-1, -1, eVar != null ? eVar.d() : null), z5Var.f35966f);
        q0Var.getClass();
        q0Var.l(null, iVar);
        return Unit.f87273a;
    }
}
