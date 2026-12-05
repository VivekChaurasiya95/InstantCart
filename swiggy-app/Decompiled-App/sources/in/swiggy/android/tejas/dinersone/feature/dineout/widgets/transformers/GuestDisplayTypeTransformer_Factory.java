package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class GuestDisplayTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final GuestDisplayTypeTransformer_Factory INSTANCE = new GuestDisplayTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static GuestDisplayTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GuestDisplayTypeTransformer newInstance() {
        return new GuestDisplayTypeTransformer();
    }

    @Override // javax.inject.a
    public GuestDisplayTypeTransformer get() {
        return newInstance();
    }
}
