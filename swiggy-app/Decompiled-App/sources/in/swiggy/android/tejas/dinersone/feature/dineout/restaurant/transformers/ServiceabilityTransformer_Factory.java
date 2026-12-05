package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class ServiceabilityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final ServiceabilityTransformer_Factory INSTANCE = new ServiceabilityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ServiceabilityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ServiceabilityTransformer newInstance() {
        return new ServiceabilityTransformer();
    }

    @Override // javax.inject.a
    public ServiceabilityTransformer get() {
        return newInstance();
    }
}
