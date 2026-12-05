package in.swiggy.android.mxn.feature.reels;

import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59125a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f59125a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listA;
        int i2 = this.f59125a;
        Object obj = null;
        d dVar = this.b;
        switch (i2) {
            case 0:
                dVar.s(ThemeType.LIGHT);
                return Unit.f87273a;
            case 1:
                dVar.q(ThemeType.LIGHT);
                return Unit.f87273a;
            case 2:
                return dVar.n().getCart();
            case 3:
                ReelListingEntity reelListingEntity = dVar.f59126i;
                Restaurant restaurantJ = reelListingEntity.getData().j();
                if (restaurantJ == null) {
                    return null;
                }
                RestaurantEntity restaurantEntity = new RestaurantEntity(restaurantJ, null, null, null, null, null, false, null, null, 510, null);
                restaurantEntity.setContextMetadata(reelListingEntity.getContextMetadata());
                return restaurantEntity;
            default:
                AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = dVar.z.mAggregatedDiscountInfoV4;
                if (aggregatedDiscountInfoV4 == null || (listA = aggregatedDiscountInfoV4.getDiscountInfosList()) == null) {
                    return null;
                }
                for (Object obj2 : listA) {
                    AggregatedDiscountInfoV3 aggregatedDiscountInfoV3 = (AggregatedDiscountInfoV3) obj2;
                    if (aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREEBIE && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_NEXT_ORDER_BENEFIT && aggregatedDiscountInfoV3.getHeaderType() != HeaderTypeV2.HEADER_TYPE_V2_FREE_DELIVERY) {
                        obj = obj2;
                        return (AggregatedDiscountInfoV3) obj;
                    }
                }
                return (AggregatedDiscountInfoV3) obj;
        }
    }
}
