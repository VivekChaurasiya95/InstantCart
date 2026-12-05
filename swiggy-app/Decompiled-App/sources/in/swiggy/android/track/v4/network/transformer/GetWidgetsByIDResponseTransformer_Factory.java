package in.swiggy.android.track.v4.network.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class GetWidgetsByIDResponseTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final GetWidgetsByIDResponseTransformer_Factory INSTANCE = new GetWidgetsByIDResponseTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static GetWidgetsByIDResponseTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GetWidgetsByIDResponseTransformer newInstance() {
        return new GetWidgetsByIDResponseTransformer();
    }

    @Override // javax.inject.a
    public GetWidgetsByIDResponseTransformer get() {
        return newInstance();
    }
}
