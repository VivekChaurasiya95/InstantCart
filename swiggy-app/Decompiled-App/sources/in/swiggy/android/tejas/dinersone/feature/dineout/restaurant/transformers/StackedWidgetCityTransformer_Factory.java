package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedWidgetCityTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final StackedWidgetCityTransformer_Factory INSTANCE = new StackedWidgetCityTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static StackedWidgetCityTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StackedWidgetCityTransformer newInstance() {
        return new StackedWidgetCityTransformer();
    }

    @Override // javax.inject.a
    public StackedWidgetCityTransformer get() {
        return newInstance();
    }
}
