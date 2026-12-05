package in.swiggy.android.tejas.im.grid.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class InstamartItemsViewTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final InstamartItemsViewTypeTransformer_Factory INSTANCE = new InstamartItemsViewTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static InstamartItemsViewTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InstamartItemsViewTypeTransformer newInstance() {
        return new InstamartItemsViewTypeTransformer();
    }

    @Override // javax.inject.a
    public InstamartItemsViewTypeTransformer get() {
        return newInstance();
    }
}
