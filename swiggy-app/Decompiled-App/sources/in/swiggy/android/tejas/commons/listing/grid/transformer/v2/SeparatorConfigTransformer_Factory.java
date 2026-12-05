package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class SeparatorConfigTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final SeparatorConfigTransformer_Factory INSTANCE = new SeparatorConfigTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static SeparatorConfigTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SeparatorConfigTransformer newInstance() {
        return new SeparatorConfigTransformer();
    }

    @Override // javax.inject.a
    public SeparatorConfigTransformer get() {
        return newInstance();
    }
}
