package in.swiggy.android.tejas.feature.fyibanner.transformer;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.FYIBannerType;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FYIBannerType fYIBannerType = (FYIBannerType) obj;
        fYIBannerType.getClass();
        if (Intrinsics.e(fYIBannerType, FYIBannerType.FYI_BANNER_TYPE_OFFER_BUNDLE.INSTANCE)) {
            return FYIBannerTypes.FYI_BANNER_TYPE_OFFER_BUNDLE;
        }
        if (Intrinsics.e(fYIBannerType, FYIBannerType.FYI_BANNER_TYPE_SWIGGY_LITE.INSTANCE)) {
            return FYIBannerTypes.FYI_BANNER_TYPE_SWIGGY_LITE;
        }
        if (Intrinsics.e(fYIBannerType, FYIBannerType.FYI_BANNER_TYPE_CHURN_MANAGEMENT.INSTANCE)) {
            return FYIBannerTypes.FYI_BANNER_TYPE_CHURN_MANAGEMENT;
        }
        if (Intrinsics.e(fYIBannerType, FYIBannerType.FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP.INSTANCE)) {
            return FYIBannerTypes.FYI_BANNER_TYPE_SWIGGY_ONE_FLAGSHIP;
        }
        if (Intrinsics.e(fYIBannerType, FYIBannerType.FYI_BANNER_TYPE_ORDER_TRACKING.INSTANCE)) {
            return FYIBannerTypes.FYI_BANNER_TYPE_ORDER_TRACKING;
        }
        if ((fYIBannerType instanceof FYIBannerType.Unrecognized) || Intrinsics.e(fYIBannerType, FYIBannerType.FYI_BANNER_TYPE_INVALID.INSTANCE)) {
            return FYIBannerTypes.FYI_BANNER_TYPE_INVALID;
        }
        p.j();
        return null;
    }
}
