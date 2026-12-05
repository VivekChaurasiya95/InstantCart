package in.swiggy.android.track.v4.network.transformer.pollingv2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class TrackPollingWidgetV2ErrorChecker_Factory implements e {

    public static final class InstanceHolder {
        static final TrackPollingWidgetV2ErrorChecker_Factory INSTANCE = new TrackPollingWidgetV2ErrorChecker_Factory();

        private InstanceHolder() {
        }
    }

    public static TrackPollingWidgetV2ErrorChecker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TrackPollingWidgetV2ErrorChecker newInstance() {
        return new TrackPollingWidgetV2ErrorChecker();
    }

    @Override // javax.inject.a
    public TrackPollingWidgetV2ErrorChecker get() {
        return newInstance();
    }
}
