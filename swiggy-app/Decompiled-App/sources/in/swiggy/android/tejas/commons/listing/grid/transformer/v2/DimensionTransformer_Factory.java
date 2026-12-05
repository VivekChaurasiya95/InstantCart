package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DimensionTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final DimensionTransformer_Factory INSTANCE = new DimensionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DimensionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DimensionTransformer newInstance() {
        return new DimensionTransformer();
    }

    @Override // javax.inject.a
    public DimensionTransformer get() {
        return newInstance();
    }
}
