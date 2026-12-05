package in.swiggy.android.tejas.im.pdp.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class ImOfferTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final ImOfferTransformer_Factory INSTANCE = new ImOfferTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ImOfferTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ImOfferTransformer newInstance() {
        return new ImOfferTransformer();
    }

    @Override // javax.inject.a
    public ImOfferTransformer get() {
        return newInstance();
    }
}
