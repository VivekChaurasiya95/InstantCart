package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class OfferTypeV2Transformer_Factory implements e {

    public static final class InstanceHolder {
        static final OfferTypeV2Transformer_Factory INSTANCE = new OfferTypeV2Transformer_Factory();

        private InstanceHolder() {
        }
    }

    public static OfferTypeV2Transformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OfferTypeV2Transformer newInstance() {
        return new OfferTypeV2Transformer();
    }

    @Override // javax.inject.a
    public OfferTypeV2Transformer get() {
        return newInstance();
    }
}
