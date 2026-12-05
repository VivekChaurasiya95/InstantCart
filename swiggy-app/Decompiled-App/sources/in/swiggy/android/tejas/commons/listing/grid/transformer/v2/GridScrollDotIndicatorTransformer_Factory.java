package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class GridScrollDotIndicatorTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final GridScrollDotIndicatorTransformer_Factory INSTANCE = new GridScrollDotIndicatorTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static GridScrollDotIndicatorTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GridScrollDotIndicatorTransformer newInstance() {
        return new GridScrollDotIndicatorTransformer();
    }

    @Override // javax.inject.a
    public GridScrollDotIndicatorTransformer get() {
        return newInstance();
    }
}
