package in.swiggy.android.tejas.commons.home.transformers.pageconfig.floatywidget;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class FloatyWidgetPositionTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final FloatyWidgetPositionTransformer_Factory INSTANCE = new FloatyWidgetPositionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static FloatyWidgetPositionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FloatyWidgetPositionTransformer newInstance() {
        return new FloatyWidgetPositionTransformer();
    }

    @Override // javax.inject.a
    public FloatyWidgetPositionTransformer get() {
        return newInstance();
    }
}
