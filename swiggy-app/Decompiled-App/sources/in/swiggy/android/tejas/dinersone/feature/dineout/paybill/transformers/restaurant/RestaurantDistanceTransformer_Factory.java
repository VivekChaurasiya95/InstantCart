package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.g;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantDistanceTransformer_Factory implements e {
    private final e textInfoV2TransformerProvider;

    private RestaurantDistanceTransformer_Factory(e eVar) {
        this.textInfoV2TransformerProvider = eVar;
    }

    public static RestaurantDistanceTransformer_Factory create(e eVar) {
        return new RestaurantDistanceTransformer_Factory(eVar);
    }

    public static RestaurantDistanceTransformer newInstance(g gVar) {
        return new RestaurantDistanceTransformer(gVar);
    }

    @Override // javax.inject.a
    public RestaurantDistanceTransformer get() {
        return newInstance((g) this.textInfoV2TransformerProvider.get());
    }
}
