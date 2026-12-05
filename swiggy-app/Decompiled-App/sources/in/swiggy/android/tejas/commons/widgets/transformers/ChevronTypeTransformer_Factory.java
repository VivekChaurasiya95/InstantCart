package in.swiggy.android.tejas.commons.widgets.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class ChevronTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final ChevronTypeTransformer_Factory INSTANCE = new ChevronTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ChevronTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ChevronTypeTransformer newInstance() {
        return new ChevronTypeTransformer();
    }

    @Override // javax.inject.a
    public ChevronTypeTransformer get() {
        return newInstance();
    }
}
