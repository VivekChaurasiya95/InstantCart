package in.swiggy.android.feature.search;

import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchCategoriesViewModel$2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.feature.listing.navigation.model.a, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj;
        aVar.getClass();
        e0 e0Var = (e0) this.receiver;
        e0Var.getClass();
        if (Intrinsics.e(aVar.d(), MarketPlaces.FOOD.getMarketplace())) {
            e0Var.a0().e();
        } else {
            e0Var.a0().o.f(false);
        }
        MarketPlace marketPlaceD = aVar.d();
        if (marketPlaceD != null && marketPlaceD.getBusinessLineId() != null) {
            e0Var.M().getClass();
        }
        return Unit.f87273a;
    }
}
