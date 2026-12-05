package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class AvailabilityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final AvailabilityTransformer_Factory INSTANCE = new AvailabilityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static AvailabilityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AvailabilityTransformer newInstance() {
        return new AvailabilityTransformer();
    }

    @Override // javax.inject.a
    public AvailabilityTransformer get() {
        return newInstance();
    }
}
