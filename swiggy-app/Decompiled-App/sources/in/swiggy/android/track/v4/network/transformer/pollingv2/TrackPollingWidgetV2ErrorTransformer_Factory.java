package in.swiggy.android.track.v4.network.transformer.pollingv2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class TrackPollingWidgetV2ErrorTransformer_Factory implements e {

    public static final class InstanceHolder {
        static final TrackPollingWidgetV2ErrorTransformer_Factory INSTANCE = new TrackPollingWidgetV2ErrorTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static TrackPollingWidgetV2ErrorTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TrackPollingWidgetV2ErrorTransformer newInstance() {
        return new TrackPollingWidgetV2ErrorTransformer();
    }

    @Override // javax.inject.a
    public TrackPollingWidgetV2ErrorTransformer get() {
        return newInstance();
    }
}
