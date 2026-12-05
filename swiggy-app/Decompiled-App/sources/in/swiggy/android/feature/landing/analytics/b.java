package in.swiggy.android.feature.landing.analytics;

import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49244a;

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
        f49244a = iArr;
    }
}
