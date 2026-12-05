package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class CtaListStateTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final CtaListStateTransformer_Factory INSTANCE = new CtaListStateTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static CtaListStateTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CtaListStateTransformer newInstance() {
        return new CtaListStateTransformer();
    }

    @Override // javax.inject.a
    public CtaListStateTransformer get() {
        return newInstance();
    }
}
