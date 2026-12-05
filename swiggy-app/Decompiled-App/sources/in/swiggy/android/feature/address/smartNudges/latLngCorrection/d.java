package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker.LatLngCorrectionMarkerState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f47702a;

    static {
        int[] iArr = new int[LatLngCorrectionMarkerState.values().length];
        try {
            iArr[LatLngCorrectionMarkerState.COLLAPSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LatLngCorrectionMarkerState.HIDDEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LatLngCorrectionMarkerState.EXPANDED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f47702a = iArr;
    }
}
