package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferAvailabilityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final OfferAvailabilityTransformer_Factory INSTANCE = new OfferAvailabilityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static OfferAvailabilityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OfferAvailabilityTransformer newInstance() {
        return new OfferAvailabilityTransformer();
    }

    @Override // javax.inject.a
    public OfferAvailabilityTransformer get() {
        return newInstance();
    }
}
