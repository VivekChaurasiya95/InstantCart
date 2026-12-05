package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantBackgroundTransformer_Factory implements e {
    private final e dimensionTransformerProvider;

    private RestaurantBackgroundTransformer_Factory(e eVar) {
        this.dimensionTransformerProvider = eVar;
    }

    public static RestaurantBackgroundTransformer_Factory create(e eVar) {
        return new RestaurantBackgroundTransformer_Factory(eVar);
    }

    public static RestaurantBackgroundTransformer newInstance(DimensionTransformer dimensionTransformer) {
        return new RestaurantBackgroundTransformer(dimensionTransformer);
    }

    @Override // javax.inject.a
    public RestaurantBackgroundTransformer get() {
        return newInstance((DimensionTransformer) this.dimensionTransformerProvider.get());
    }
}
