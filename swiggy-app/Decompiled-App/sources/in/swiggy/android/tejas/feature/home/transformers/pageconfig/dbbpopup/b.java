package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.BannerType bannerType = (CPPopupWidget.BannerType) obj;
        bannerType.getClass();
        if (Intrinsics.e(bannerType, CPPopupWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE) || (bannerType instanceof CPPopupWidget.BannerType.Unrecognized)) {
            return BannerType.INVALID;
        }
        if (Intrinsics.e(bannerType, CPPopupWidget.BannerType.BANNER_TYPE_DEFAULT.INSTANCE)) {
            return BannerType.DEFAULT;
        }
        if (Intrinsics.e(bannerType, CPPopupWidget.BannerType.BANNER_TYPE_OFFER_BUNDLE.INSTANCE)) {
            return BannerType.OFFER_BUNDLE;
        }
        if (Intrinsics.e(bannerType, CPPopupWidget.BannerType.BANNER_TYPE_CHURN_MANAGEMENT.INSTANCE)) {
            return BannerType.CHURN_MANAGEMENT;
        }
        if (Intrinsics.e(bannerType, CPPopupWidget.BannerType.BANNER_TYPE_HABIT_FORMING.INSTANCE)) {
            return BannerType.HABIT_FORMING;
        }
        if (Intrinsics.e(bannerType, CPPopupWidget.BannerType.BANNER_TYPE_BG_IMAGE.INSTANCE)) {
            return BannerType.BG_IMAGE;
        }
        return Intrinsics.e(bannerType, CPPopupWidget.BannerType.BANNER_TYPE_BG_LOTTIE.INSTANCE) ? BannerType.BG_LOTTIE : BannerType.INVALID;
    }
}
