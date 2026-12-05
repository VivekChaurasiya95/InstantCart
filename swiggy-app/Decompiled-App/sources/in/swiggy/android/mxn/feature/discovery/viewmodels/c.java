package in.swiggy.android.mxn.feature.discovery.viewmodels;

import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58727a;

    static {
        int[] iArr = new int[FYIBannerTypes.values().length];
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_SWIGGY_LITE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_CHURN_MANAGEMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[FYIBannerTypes.FYI_BANNER_TYPE_ORDER_TRACKING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f58727a = iArr;
    }
}
