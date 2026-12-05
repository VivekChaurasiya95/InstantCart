package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class CtaListTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final CtaListTypeTransformer_Factory INSTANCE = new CtaListTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static CtaListTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CtaListTypeTransformer newInstance() {
        return new CtaListTypeTransformer();
    }

    @Override // javax.inject.a
    public CtaListTypeTransformer get() {
        return newInstance();
    }
}
