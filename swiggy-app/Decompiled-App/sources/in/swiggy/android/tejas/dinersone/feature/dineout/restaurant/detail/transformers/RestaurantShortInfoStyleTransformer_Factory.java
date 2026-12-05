package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantShortInfoStyleTransformer_Factory implements e {
    private final e widgetV2StyleTransformerProvider;

    private RestaurantShortInfoStyleTransformer_Factory(e eVar) {
        this.widgetV2StyleTransformerProvider = eVar;
    }

    public static RestaurantShortInfoStyleTransformer_Factory create(e eVar) {
        return new RestaurantShortInfoStyleTransformer_Factory(eVar);
    }

    public static RestaurantShortInfoStyleTransformer newInstance(c cVar) {
        return new RestaurantShortInfoStyleTransformer(cVar);
    }

    @Override // javax.inject.a
    public RestaurantShortInfoStyleTransformer get() {
        return newInstance((c) this.widgetV2StyleTransformerProvider.get());
    }
}
