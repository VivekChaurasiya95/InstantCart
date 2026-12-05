package in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpWidget.BannerType bannerType = (PopUpWidget.BannerType) obj;
        bannerType.getClass();
        if (Intrinsics.e(bannerType, PopUpWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE)) {
            return BannerType.INVALID;
        }
        if (Intrinsics.e(bannerType, PopUpWidget.BannerType.BANNER_TYPE_WEBVIEW.INSTANCE)) {
            return BannerType.WEBVIEW;
        }
        if (Intrinsics.e(bannerType, PopUpWidget.BannerType.BANNER_TYPE_IMAGE.INSTANCE)) {
            return BannerType.IMAGE;
        }
        if (Intrinsics.e(bannerType, PopUpWidget.BannerType.BANNER_TYPE_VIDEO.INSTANCE)) {
            return BannerType.VIDEO;
        }
        if (Intrinsics.e(bannerType, PopUpWidget.BannerType.BANNER_TYPE_LOTTIE.INSTANCE)) {
            return BannerType.LOTTIE;
        }
        if (bannerType instanceof PopUpWidget.BannerType.Unrecognized) {
            return BannerType.INVALID;
        }
        p.j();
        return null;
    }
}
