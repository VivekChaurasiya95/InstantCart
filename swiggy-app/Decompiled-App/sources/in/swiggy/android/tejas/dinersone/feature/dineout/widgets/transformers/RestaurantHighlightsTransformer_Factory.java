package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantHighlightsTransformer_Factory implements e {
    private final e gridLayoutTransformerProvider;
    private final e restaurantHighlightsTypeTransformerProvider;
    private final e textInfoV2TransformerProvider;
    private final e widgetV2StyleTransformerProvider;

    private RestaurantHighlightsTransformer_Factory(e eVar, e eVar2, e eVar3, e eVar4) {
        this.textInfoV2TransformerProvider = eVar;
        this.widgetV2StyleTransformerProvider = eVar2;
        this.gridLayoutTransformerProvider = eVar3;
        this.restaurantHighlightsTypeTransformerProvider = eVar4;
    }

    public static RestaurantHighlightsTransformer_Factory create(e eVar, e eVar2, e eVar3, e eVar4) {
        return new RestaurantHighlightsTransformer_Factory(eVar, eVar2, eVar3, eVar4);
    }

    public static RestaurantHighlightsTransformer newInstance(c cVar, c cVar2, c cVar3, c cVar4) {
        return new RestaurantHighlightsTransformer(cVar, cVar2, cVar3, cVar4);
    }

    @Override // javax.inject.a
    public RestaurantHighlightsTransformer get() {
        return newInstance((c) this.textInfoV2TransformerProvider.get(), (c) this.widgetV2StyleTransformerProvider.get(), (c) this.gridLayoutTransformerProvider.get(), (c) this.restaurantHighlightsTypeTransformerProvider.get());
    }
}
