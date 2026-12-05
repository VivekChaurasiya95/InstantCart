package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class CouponTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final CouponTransformer_Factory INSTANCE = new CouponTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static CouponTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CouponTransformer newInstance() {
        return new CouponTransformer();
    }

    @Override // javax.inject.a
    public CouponTransformer get() {
        return newInstance();
    }
}
