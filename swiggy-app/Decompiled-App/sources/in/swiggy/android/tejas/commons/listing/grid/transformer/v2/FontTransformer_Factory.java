package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class FontTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final FontTransformer_Factory INSTANCE = new FontTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static FontTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FontTransformer newInstance() {
        return new FontTransformer();
    }

    @Override // javax.inject.a
    public FontTransformer get() {
        return newInstance();
    }
}
