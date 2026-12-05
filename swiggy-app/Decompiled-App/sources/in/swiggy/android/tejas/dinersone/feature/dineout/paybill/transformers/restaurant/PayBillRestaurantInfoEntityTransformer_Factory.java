package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.LocationInfoTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class PayBillRestaurantInfoEntityTransformer_Factory implements e {
    private final e locationInfoTransformerProvider;
    private final e restaurantBackgroundTransformerProvider;
    private final e restaurantDistanceTransformerProvider;
    private final e textInfoV2TransformerProvider;

    private PayBillRestaurantInfoEntityTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.textInfoV2TransformerProvider = eVar;
        this.restaurantBackgroundTransformerProvider = eVar2;
        this.restaurantDistanceTransformerProvider = eVar3;
        this.locationInfoTransformerProvider = eVar4;
    }

    public static PayBillRestaurantInfoEntityTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new PayBillRestaurantInfoEntityTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static PayBillRestaurantInfoEntityTransformer newInstance(g gVar, RestaurantBackgroundTransformer restaurantBackgroundTransformer, RestaurantDistanceTransformer restaurantDistanceTransformer, LocationInfoTransformer locationInfoTransformer) {
        return new PayBillRestaurantInfoEntityTransformer(gVar, restaurantBackgroundTransformer, restaurantDistanceTransformer, locationInfoTransformer);
    }

    @Override // javax.inject.a
    public PayBillRestaurantInfoEntityTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get(), (RestaurantBackgroundTransformer) this.restaurantBackgroundTransformerProvider.get(), (RestaurantDistanceTransformer) this.restaurantDistanceTransformerProvider.get(), (LocationInfoTransformer) this.locationInfoTransformerProvider.get());
    }
}
