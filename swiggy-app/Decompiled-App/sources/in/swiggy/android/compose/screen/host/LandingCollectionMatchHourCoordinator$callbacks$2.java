package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionMatchHourCoordinator$callbacks$2 extends FunctionReferenceImpl implements Function1<in.swiggy.matchhours_kit.state.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CTA ctaD;
        in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
        fVar.getClass();
        in.swiggy.matchhours.viewmodel.b bVar = ((z5) this.receiver).f35962a;
        in.swiggy.android.listingkit.interfaces.k kVar = bVar.f85340j;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a aVar = bVar.q;
        in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", (aVar == null || (ctaD = aVar.d()) == null) ? null : ctaD.getLink(), null, 4);
        Object obj2 = bVar.f85336f.get();
        obj2.getClass();
        ((in.swiggy.matchhours.analytics.b) ((in.swiggy.matchhours.analytics.a) obj2)).c(bVar.f85333c, fVar);
        return Unit.f87273a;
    }
}
