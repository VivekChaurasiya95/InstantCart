package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class PayBillInputValidationTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final PayBillInputValidationTransformer_Factory INSTANCE = new PayBillInputValidationTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static PayBillInputValidationTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PayBillInputValidationTransformer newInstance() {
        return new PayBillInputValidationTransformer();
    }

    @Override // javax.inject.a
    public PayBillInputValidationTransformer get() {
        return newInstance();
    }
}
