package in.swiggy.android.track.v4.fragment;

import in.swiggy.android.track.v4.repository.TrackOrderType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f66840a;

    static {
        int[] iArr = new int[TrackOrderType.values().length];
        try {
            iArr[TrackOrderType.FOOD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TrackOrderType.INSTAMART.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TrackOrderType.GIFTING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f66840a = iArr;
    }
}
