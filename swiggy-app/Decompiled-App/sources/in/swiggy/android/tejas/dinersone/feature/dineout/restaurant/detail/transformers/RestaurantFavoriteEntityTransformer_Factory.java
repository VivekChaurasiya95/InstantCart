package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantFavoriteEntityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final RestaurantFavoriteEntityTransformer_Factory INSTANCE = new RestaurantFavoriteEntityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static RestaurantFavoriteEntityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RestaurantFavoriteEntityTransformer newInstance() {
        return new RestaurantFavoriteEntityTransformer();
    }

    @Override // javax.inject.a
    public RestaurantFavoriteEntityTransformer get() {
        return newInstance();
    }
}
