package in.swiggy.android.track.v4.service;

import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f67262a;

    static {
        int[] iArr = new int[TrackDisplayState.values().length];
        try {
            iArr[TrackDisplayState.TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TrackDisplayState.TRACK_DISPLAY_STATE_MAPS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f67262a = iArr;
    }
}
