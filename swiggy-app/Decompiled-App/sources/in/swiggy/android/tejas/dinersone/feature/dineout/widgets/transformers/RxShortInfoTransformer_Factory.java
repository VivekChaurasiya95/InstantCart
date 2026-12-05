package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class RxShortInfoTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final RxShortInfoTransformer_Factory INSTANCE = new RxShortInfoTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static RxShortInfoTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RxShortInfoTransformer newInstance() {
        return new RxShortInfoTransformer();
    }

    @Override // javax.inject.a
    public RxShortInfoTransformer get() {
        return newInstance();
    }
}
