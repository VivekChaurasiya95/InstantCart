package in.swiggy.android.tejas.im.multicategory.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class InstamartMultiCategoryViewTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final InstamartMultiCategoryViewTypeTransformer_Factory INSTANCE = new InstamartMultiCategoryViewTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static InstamartMultiCategoryViewTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InstamartMultiCategoryViewTypeTransformer newInstance() {
        return new InstamartMultiCategoryViewTypeTransformer();
    }

    @Override // javax.inject.a
    public InstamartMultiCategoryViewTypeTransformer get() {
        return newInstance();
    }
}
