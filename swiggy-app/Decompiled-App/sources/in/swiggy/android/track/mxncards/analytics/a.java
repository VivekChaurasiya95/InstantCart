package in.swiggy.android.track.mxncards.analytics;

import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f66359a;

    static {
        int[] iArr = new int[FYIBannerTypes.values().length];
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_OFFER_BUNDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_SWIGGY_LITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_CHURN_MANAGEMENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f66359a = iArr;
    }
}
