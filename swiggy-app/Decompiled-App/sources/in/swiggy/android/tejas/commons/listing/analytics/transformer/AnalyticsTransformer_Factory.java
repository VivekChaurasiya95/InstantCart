package in.swiggy.android.tejas.commons.listing.analytics.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class AnalyticsTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final AnalyticsTransformer_Factory INSTANCE = new AnalyticsTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static AnalyticsTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnalyticsTransformer newInstance() {
        return new AnalyticsTransformer();
    }

    @Override // javax.inject.a
    public AnalyticsTransformer get() {
        return newInstance();
    }
}
