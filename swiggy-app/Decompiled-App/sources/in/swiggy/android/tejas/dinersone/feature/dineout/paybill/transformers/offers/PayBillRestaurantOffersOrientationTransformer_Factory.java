package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class PayBillRestaurantOffersOrientationTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final PayBillRestaurantOffersOrientationTransformer_Factory INSTANCE = new PayBillRestaurantOffersOrientationTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static PayBillRestaurantOffersOrientationTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PayBillRestaurantOffersOrientationTransformer newInstance() {
        return new PayBillRestaurantOffersOrientationTransformer();
    }

    @Override // javax.inject.a
    public PayBillRestaurantOffersOrientationTransformer get() {
        return newInstance();
    }
}
