package in.swiggy.android.tejas.im.feature.multivariants.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVariateTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final MultiVariateTransformer_Factory INSTANCE = new MultiVariateTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static MultiVariateTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MultiVariateTransformer newInstance() {
        return new MultiVariateTransformer();
    }

    @Override // javax.inject.a
    public MultiVariateTransformer get() {
        return newInstance();
    }
}
