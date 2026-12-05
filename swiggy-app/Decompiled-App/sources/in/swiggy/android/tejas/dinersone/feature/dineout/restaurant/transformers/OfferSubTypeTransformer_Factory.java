package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferSubTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final OfferSubTypeTransformer_Factory INSTANCE = new OfferSubTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static OfferSubTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OfferSubTypeTransformer newInstance() {
        return new OfferSubTypeTransformer();
    }

    @Override // javax.inject.a
    public OfferSubTypeTransformer get() {
        return newInstance();
    }
}
