package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class DinersoneRestaurantEntityTransformer_Factory implements e {
    private final e analyticsTransformerProvider;
    private final e ctaTransformerProvider;
    private final e restaurantTransformerProvider;

    private DinersoneRestaurantEntityTransformer_Factory(e eVar, e eVar2, e eVar3) {
        this.restaurantTransformerProvider = eVar;
        this.analyticsTransformerProvider = eVar2;
        this.ctaTransformerProvider = eVar3;
    }

    public static DinersoneRestaurantEntityTransformer_Factory create(e eVar, e eVar2, e eVar3) {
        return new DinersoneRestaurantEntityTransformer_Factory(eVar, eVar2, eVar3);
    }

    public static DinersoneRestaurantEntityTransformer newInstance(c cVar, c cVar2, c cVar3) {
        return new DinersoneRestaurantEntityTransformer(cVar, cVar2, cVar3);
    }

    @Override // javax.inject.a
    public DinersoneRestaurantEntityTransformer get() {
        return newInstance((c) this.restaurantTransformerProvider.get(), (c) this.analyticsTransformerProvider.get(), (c) this.ctaTransformerProvider.get());
    }
}
