package in.swiggy.android.tejas.im.grid.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class FestiveItemStyleTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final FestiveItemStyleTransformer_Factory INSTANCE = new FestiveItemStyleTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static FestiveItemStyleTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FestiveItemStyleTransformer newInstance() {
        return new FestiveItemStyleTransformer();
    }

    @Override // javax.inject.a
    public FestiveItemStyleTransformer get() {
        return newInstance();
    }
}
