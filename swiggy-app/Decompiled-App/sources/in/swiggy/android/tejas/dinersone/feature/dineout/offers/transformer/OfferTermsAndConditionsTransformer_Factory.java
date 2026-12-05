package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferTermsAndConditionsTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final OfferTermsAndConditionsTransformer_Factory INSTANCE = new OfferTermsAndConditionsTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static OfferTermsAndConditionsTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OfferTermsAndConditionsTransformer newInstance() {
        return new OfferTermsAndConditionsTransformer();
    }

    @Override // javax.inject.a
    public OfferTermsAndConditionsTransformer get() {
        return newInstance();
    }
}
