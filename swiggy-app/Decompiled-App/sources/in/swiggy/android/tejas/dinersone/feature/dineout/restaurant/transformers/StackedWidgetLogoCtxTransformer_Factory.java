package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class StackedWidgetLogoCtxTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final StackedWidgetLogoCtxTransformer_Factory INSTANCE = new StackedWidgetLogoCtxTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static StackedWidgetLogoCtxTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StackedWidgetLogoCtxTransformer newInstance() {
        return new StackedWidgetLogoCtxTransformer();
    }

    @Override // javax.inject.a
    public StackedWidgetLogoCtxTransformer get() {
        return newInstance();
    }
}
