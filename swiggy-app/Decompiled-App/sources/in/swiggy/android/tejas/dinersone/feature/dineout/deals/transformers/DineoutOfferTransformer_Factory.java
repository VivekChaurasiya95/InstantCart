package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DineoutOfferTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final DineoutOfferTransformer_Factory INSTANCE = new DineoutOfferTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DineoutOfferTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DineoutOfferTransformer newInstance() {
        return new DineoutOfferTransformer();
    }

    @Override // javax.inject.a
    public DineoutOfferTransformer get() {
        return newInstance();
    }
}
