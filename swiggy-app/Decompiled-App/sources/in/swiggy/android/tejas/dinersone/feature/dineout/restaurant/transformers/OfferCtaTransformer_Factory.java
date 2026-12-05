package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferCtaTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final OfferCtaTransformer_Factory INSTANCE = new OfferCtaTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static OfferCtaTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OfferCtaTransformer newInstance() {
        return new OfferCtaTransformer();
    }

    @Override // javax.inject.a
    public OfferCtaTransformer get() {
        return newInstance();
    }
}
