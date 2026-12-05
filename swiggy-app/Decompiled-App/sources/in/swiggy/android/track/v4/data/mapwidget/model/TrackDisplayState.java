package in.swiggy.android.track.v4.data.mapwidget.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, d2 = {"Lin/swiggy/android/track/v4/data/mapwidget/model/TrackDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "TRACK_DISPLAY_STATE_INVALID", "TRACK_DISPLAY_STATE_MAPS", "TRACK_DISPLAY_STATE_IMMERSIVE_ADS", "TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH", "isStateImmersiveAds", "", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum TrackDisplayState {
    TRACK_DISPLAY_STATE_INVALID,
    TRACK_DISPLAY_STATE_MAPS,
    TRACK_DISPLAY_STATE_IMMERSIVE_ADS,
    TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final boolean isStateImmersiveAds() {
        return this == TRACK_DISPLAY_STATE_IMMERSIVE_ADS;
    }
}
