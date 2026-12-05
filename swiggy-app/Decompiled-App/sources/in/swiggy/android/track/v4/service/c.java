package in.swiggy.android.track.v4.service;

import in.swiggy.android.track.v4.repository.TrackOrderType;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f67138a;

    static {
        int[] iArr = new int[TrackOrderType.values().length];
        try {
            iArr[TrackOrderType.FOOD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TrackOrderType.GIFTING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f67138a = iArr;
    }
}
