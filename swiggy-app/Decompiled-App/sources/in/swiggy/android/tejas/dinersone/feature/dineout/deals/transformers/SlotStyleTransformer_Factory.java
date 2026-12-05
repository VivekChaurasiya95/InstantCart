package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class SlotStyleTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final SlotStyleTransformer_Factory INSTANCE = new SlotStyleTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static SlotStyleTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SlotStyleTransformer newInstance() {
        return new SlotStyleTransformer();
    }

    @Override // javax.inject.a
    public SlotStyleTransformer get() {
        return newInstance();
    }
}
