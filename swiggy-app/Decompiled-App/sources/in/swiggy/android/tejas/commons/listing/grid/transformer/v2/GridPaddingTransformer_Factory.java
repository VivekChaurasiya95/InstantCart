package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class GridPaddingTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final GridPaddingTransformer_Factory INSTANCE = new GridPaddingTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static GridPaddingTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GridPaddingTransformer newInstance() {
        return new GridPaddingTransformer();
    }

    @Override // javax.inject.a
    public GridPaddingTransformer get() {
        return newInstance();
    }
}
