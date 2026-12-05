package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class CityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final CityTransformer_Factory INSTANCE = new CityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static CityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CityTransformer newInstance() {
        return new CityTransformer();
    }

    @Override // javax.inject.a
    public CityTransformer get() {
        return newInstance();
    }
}
