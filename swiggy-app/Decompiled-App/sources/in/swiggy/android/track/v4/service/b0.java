package in.swiggy.android.track.v4.service;

import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f67137a;

    static {
        int[] iArr = new int[TrackMapHeight.values().length];
        try {
            iArr[TrackMapHeight.COLLAPSED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TrackMapHeight.DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TrackMapHeight.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TrackMapHeight.EXPANDED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f67137a = iArr;
    }
}
