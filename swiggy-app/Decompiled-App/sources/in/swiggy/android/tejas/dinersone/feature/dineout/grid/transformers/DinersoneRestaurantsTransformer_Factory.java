package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DinersoneRestaurantsTransformer_Factory implements e {
    private final e ctaTransformerProvider;
    private final e restaurantTransformerProvider;
    private final e styleTransformerProvider;

    private DinersoneRestaurantsTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.restaurantTransformerProvider = eVar;
        this.styleTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
    }

    public static DinersoneRestaurantsTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new DinersoneRestaurantsTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static DinersoneRestaurantsTransformer newInstance(c cVar, c cVar2, c cVar3) {
        return new DinersoneRestaurantsTransformer(cVar, cVar2, cVar3);
    }

    @Override // javax.inject.a
    public DinersoneRestaurantsTransformer get() {
        return newInstance((c) this.restaurantTransformerProvider.get(), (c) this.styleTransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
