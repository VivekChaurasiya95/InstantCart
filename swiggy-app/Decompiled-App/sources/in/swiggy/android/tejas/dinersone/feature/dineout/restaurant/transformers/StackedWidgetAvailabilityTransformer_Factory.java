package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedWidgetAvailabilityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final StackedWidgetAvailabilityTransformer_Factory INSTANCE = new StackedWidgetAvailabilityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static StackedWidgetAvailabilityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StackedWidgetAvailabilityTransformer newInstance() {
        return new StackedWidgetAvailabilityTransformer();
    }

    @Override // javax.inject.a
    public StackedWidgetAvailabilityTransformer get() {
        return newInstance();
    }
}
