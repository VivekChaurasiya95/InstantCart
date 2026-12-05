package in.swiggy.android.commonapp.search.compose.result.overlays;

import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchCategoriesBridge$viewModel$2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.feature.listing.navigation.model.a, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj;
        aVar.getClass();
        in.swiggy.android.commonapp.search.compose.result.veg.b bVar = (in.swiggy.android.commonapp.search.compose.result.veg.b) this.receiver;
        bVar.getClass();
        if (!bVar.b) {
            bVar.f31705e = Intrinsics.e(aVar.d(), MarketPlaces.FOOD.getMarketplace());
            bVar.u();
            bVar.q();
        }
        return Unit.f87273a;
    }
}
