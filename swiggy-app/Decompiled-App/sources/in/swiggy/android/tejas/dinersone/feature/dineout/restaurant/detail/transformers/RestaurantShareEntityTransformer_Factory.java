package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class RestaurantShareEntityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final RestaurantShareEntityTransformer_Factory INSTANCE = new RestaurantShareEntityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static RestaurantShareEntityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RestaurantShareEntityTransformer newInstance() {
        return new RestaurantShareEntityTransformer();
    }

    @Override // javax.inject.a
    public RestaurantShareEntityTransformer get() {
        return newInstance();
    }
}
