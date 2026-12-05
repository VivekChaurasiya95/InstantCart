package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class AutoscrollTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final AutoscrollTypeTransformer_Factory INSTANCE = new AutoscrollTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static AutoscrollTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AutoscrollTypeTransformer newInstance() {
        return new AutoscrollTypeTransformer();
    }

    @Override // javax.inject.a
    public AutoscrollTypeTransformer get() {
        return newInstance();
    }
}
