package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class GridThemeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final GridThemeTransformer_Factory INSTANCE = new GridThemeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static GridThemeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GridThemeTransformer newInstance() {
        return new GridThemeTransformer();
    }

    @Override // javax.inject.a
    public GridThemeTransformer get() {
        return newInstance();
    }
}
