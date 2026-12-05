package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantHighlightsTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final RestaurantHighlightsTypeTransformer_Factory INSTANCE = new RestaurantHighlightsTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static RestaurantHighlightsTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RestaurantHighlightsTypeTransformer newInstance() {
        return new RestaurantHighlightsTypeTransformer();
    }

    @Override // javax.inject.a
    public RestaurantHighlightsTypeTransformer get() {
        return newInstance();
    }
}
