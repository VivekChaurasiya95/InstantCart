package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class CategoryTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final CategoryTransformer_Factory INSTANCE = new CategoryTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static CategoryTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CategoryTransformer newInstance() {
        return new CategoryTransformer();
    }

    @Override // javax.inject.a
    public CategoryTransformer get() {
        return newInstance();
    }
}
