package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DealNoteTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final DealNoteTransformer_Factory INSTANCE = new DealNoteTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DealNoteTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DealNoteTransformer newInstance() {
        return new DealNoteTransformer();
    }

    @Override // javax.inject.a
    public DealNoteTransformer get() {
        return newInstance();
    }
}
