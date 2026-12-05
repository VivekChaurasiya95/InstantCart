package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class FeaturedDinersoneRestaurantsEntityTransformer_Factory implements e {
    private final e itemStyleTransformerProvider;
    private final e restaurantTransformerProvider;

    private FeaturedDinersoneRestaurantsEntityTransformer_Factory(e eVar, e eVar2) {
        this.restaurantTransformerProvider = eVar;
        this.itemStyleTransformerProvider = eVar2;
    }

    public static FeaturedDinersoneRestaurantsEntityTransformer_Factory create(e eVar, e eVar2) {
        return new FeaturedDinersoneRestaurantsEntityTransformer_Factory(eVar, eVar2);
    }

    public static FeaturedDinersoneRestaurantsEntityTransformer newInstance(c cVar, c cVar2) {
        return new FeaturedDinersoneRestaurantsEntityTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public FeaturedDinersoneRestaurantsEntityTransformer get() {
        return newInstance((c) this.restaurantTransformerProvider.get(), (c) this.itemStyleTransformerProvider.get());
    }
}
