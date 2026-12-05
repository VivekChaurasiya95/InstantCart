package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferLogoCtxTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final OfferLogoCtxTransformer_Factory INSTANCE = new OfferLogoCtxTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static OfferLogoCtxTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OfferLogoCtxTransformer newInstance() {
        return new OfferLogoCtxTransformer();
    }

    @Override // javax.inject.a
    public OfferLogoCtxTransformer get() {
        return newInstance();
    }
}
