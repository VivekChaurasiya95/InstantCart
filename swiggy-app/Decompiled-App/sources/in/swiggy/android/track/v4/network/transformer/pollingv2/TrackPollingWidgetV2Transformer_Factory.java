package in.swiggy.android.track.v4.network.transformer.pollingv2;

import dagger.internal.e;

/* JADX INFO: loaded from: classes7.dex */
public final class TrackPollingWidgetV2Transformer_Factory implements e {

    public static final class InstanceHolder {
        static final TrackPollingWidgetV2Transformer_Factory INSTANCE = new TrackPollingWidgetV2Transformer_Factory();

        private InstanceHolder() {
        }
    }

    public static TrackPollingWidgetV2Transformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TrackPollingWidgetV2Transformer newInstance() {
        return new TrackPollingWidgetV2Transformer();
    }

    @Override // javax.inject.a
    public TrackPollingWidgetV2Transformer get() {
        return newInstance();
    }
}
