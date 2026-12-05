package in.swiggy.android.track.v4.network.transformer;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class GetWidgetsByIDErrorChecker_Factory implements e {

    public static final class InstanceHolder {
        static final GetWidgetsByIDErrorChecker_Factory INSTANCE = new GetWidgetsByIDErrorChecker_Factory();

        private InstanceHolder() {
        }
    }

    public static GetWidgetsByIDErrorChecker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GetWidgetsByIDErrorChecker newInstance() {
        return new GetWidgetsByIDErrorChecker();
    }

    @Override // javax.inject.a
    public GetWidgetsByIDErrorChecker get() {
        return newInstance();
    }
}
