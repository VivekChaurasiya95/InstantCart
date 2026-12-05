package in.swiggy.android.tejas.commons.feature.container.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class ContainerStyleTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final ContainerStyleTransformer_Factory INSTANCE = new ContainerStyleTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static ContainerStyleTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ContainerStyleTransformer newInstance() {
        return new ContainerStyleTransformer();
    }

    @Override // javax.inject.a
    public ContainerStyleTransformer get() {
        return newInstance();
    }
}
