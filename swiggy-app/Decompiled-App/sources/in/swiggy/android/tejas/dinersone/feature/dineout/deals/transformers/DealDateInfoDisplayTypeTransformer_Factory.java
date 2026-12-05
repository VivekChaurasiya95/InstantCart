package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DealDateInfoDisplayTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final DealDateInfoDisplayTypeTransformer_Factory INSTANCE = new DealDateInfoDisplayTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DealDateInfoDisplayTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DealDateInfoDisplayTypeTransformer newInstance() {
        return new DealDateInfoDisplayTypeTransformer();
    }

    @Override // javax.inject.a
    public DealDateInfoDisplayTypeTransformer get() {
        return newInstance();
    }
}
