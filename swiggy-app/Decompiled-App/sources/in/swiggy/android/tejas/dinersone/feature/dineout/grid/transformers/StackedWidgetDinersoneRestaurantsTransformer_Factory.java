package in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedWidgetDinersoneRestaurantsTransformer_Factory implements e {
    private final e restaurantTransformerProvider;
    private final e styleTransformerProvider;

    private StackedWidgetDinersoneRestaurantsTransformer_Factory(e eVar, e eVar2) {
        this.restaurantTransformerProvider = eVar;
        this.styleTransformerProvider = eVar2;
    }

    public static StackedWidgetDinersoneRestaurantsTransformer_Factory create(e eVar, e eVar2) {
        return new StackedWidgetDinersoneRestaurantsTransformer_Factory(eVar, eVar2);
    }

    public static StackedWidgetDinersoneRestaurantsTransformer newInstance(c cVar, c cVar2) {
        return new StackedWidgetDinersoneRestaurantsTransformer(cVar, cVar2);
    }

    @Override // javax.inject.a
    public StackedWidgetDinersoneRestaurantsTransformer get() {
        return newInstance((c) this.restaurantTransformerProvider.get(), (c) this.styleTransformerProvider.get());
    }
}
