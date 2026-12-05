package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class SimilarDinersoneRestaurantsEntityTransformer_Factory implements e {
    private final e restaurantTransformerProvider;
    private final e styleTransformerProvider;

    private SimilarDinersoneRestaurantsEntityTransformer_Factory(e eVar, e eVar2) {
        this.restaurantTransformerProvider = eVar;
        this.styleTransformerProvider = eVar2;
    }

    public static SimilarDinersoneRestaurantsEntityTransformer_Factory create(e eVar, e eVar2) {
        return new SimilarDinersoneRestaurantsEntityTransformer_Factory(eVar, eVar2);
    }

    public static SimilarDinersoneRestaurantsEntityTransformer newInstance(c cVar, c cVar2) {
        return new SimilarDinersoneRestaurantsEntityTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public SimilarDinersoneRestaurantsEntityTransformer get() {
        return newInstance((c) this.restaurantTransformerProvider.get(), (c) this.styleTransformerProvider.get());
    }
}
