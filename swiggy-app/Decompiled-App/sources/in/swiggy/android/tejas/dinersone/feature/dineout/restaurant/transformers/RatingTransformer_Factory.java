package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class RatingTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final RatingTransformer_Factory INSTANCE = new RatingTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static RatingTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RatingTransformer newInstance() {
        return new RatingTransformer();
    }

    @Override // javax.inject.a
    public RatingTransformer get() {
        return newInstance();
    }
}
