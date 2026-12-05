package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class NearByDinersoneRestaurantsEntityTransformer_Factory implements e {
    private final e restaurantTransformerProvider;
    private final e styleTransformerProvider;

    private NearByDinersoneRestaurantsEntityTransformer_Factory(e eVar, e eVar2) {
        this.restaurantTransformerProvider = eVar;
        this.styleTransformerProvider = eVar2;
    }

    public static NearByDinersoneRestaurantsEntityTransformer_Factory create(e eVar, e eVar2) {
        return new NearByDinersoneRestaurantsEntityTransformer_Factory(eVar, eVar2);
    }

    public static NearByDinersoneRestaurantsEntityTransformer newInstance(c cVar, c cVar2) {
        return new NearByDinersoneRestaurantsEntityTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public NearByDinersoneRestaurantsEntityTransformer get() {
        return newInstance((c) this.restaurantTransformerProvider.get(), (c) this.styleTransformerProvider.get());
    }
}
