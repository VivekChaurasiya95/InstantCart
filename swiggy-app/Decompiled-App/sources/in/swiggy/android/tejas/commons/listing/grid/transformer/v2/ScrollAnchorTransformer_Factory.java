package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class ScrollAnchorTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final ScrollAnchorTransformer_Factory INSTANCE = new ScrollAnchorTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ScrollAnchorTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScrollAnchorTransformer newInstance() {
        return new ScrollAnchorTransformer();
    }

    @Override // javax.inject.a
    public ScrollAnchorTransformer get() {
        return newInstance();
    }
}
