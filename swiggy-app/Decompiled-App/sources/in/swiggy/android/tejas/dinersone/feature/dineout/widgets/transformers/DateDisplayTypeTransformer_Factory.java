package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class DateDisplayTypeTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final DateDisplayTypeTransformer_Factory INSTANCE = new DateDisplayTypeTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static DateDisplayTypeTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DateDisplayTypeTransformer newInstance() {
        return new DateDisplayTypeTransformer();
    }

    @Override // javax.inject.a
    public DateDisplayTypeTransformer get() {
        return newInstance();
    }
}
