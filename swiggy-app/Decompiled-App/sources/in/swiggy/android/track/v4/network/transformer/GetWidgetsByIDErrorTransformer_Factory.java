package in.swiggy.android.track.v4.network.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class GetWidgetsByIDErrorTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final GetWidgetsByIDErrorTransformer_Factory INSTANCE = new GetWidgetsByIDErrorTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static GetWidgetsByIDErrorTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GetWidgetsByIDErrorTransformer newInstance() {
        return new GetWidgetsByIDErrorTransformer();
    }

    @Override // javax.inject.a
    public GetWidgetsByIDErrorTransformer get() {
        return newInstance();
    }
}
