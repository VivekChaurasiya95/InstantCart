package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantHighlightsEntityTransformer_Factory implements e {
    private final e restaurantHighlightsTransformerProvider;
    private final e scrollAnchorTransformerProvider;

    private RestaurantHighlightsEntityTransformer_Factory(e eVar, e eVar2) {
        this.restaurantHighlightsTransformerProvider = eVar;
        this.scrollAnchorTransformerProvider = eVar2;
    }

    public static RestaurantHighlightsEntityTransformer_Factory create(e eVar, e eVar2) {
        return new RestaurantHighlightsEntityTransformer_Factory(eVar, eVar2);
    }

    public static RestaurantHighlightsEntityTransformer newInstance(c cVar, ScrollAnchorTransformer scrollAnchorTransformer) {
        return new RestaurantHighlightsEntityTransformer(cVar, scrollAnchorTransformer);
    }

    @Override // javax.inject.a
    public RestaurantHighlightsEntityTransformer get() {
        return newInstance((c) this.restaurantHighlightsTransformerProvider.get(), (ScrollAnchorTransformer) this.scrollAnchorTransformerProvider.get());
    }
}
