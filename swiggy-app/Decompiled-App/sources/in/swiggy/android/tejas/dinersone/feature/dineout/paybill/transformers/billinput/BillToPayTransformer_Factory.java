package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class BillToPayTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final BillToPayTransformer_Factory INSTANCE = new BillToPayTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static BillToPayTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BillToPayTransformer newInstance() {
        return new BillToPayTransformer();
    }

    @Override // javax.inject.a
    public BillToPayTransformer get() {
        return newInstance();
    }
}
