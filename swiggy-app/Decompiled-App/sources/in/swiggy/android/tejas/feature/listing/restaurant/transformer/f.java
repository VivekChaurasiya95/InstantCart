package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsDifferentiatedMediaDetails;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsMediaType;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    public static AdsMediaType a(AdsDifferentiatedMediaDetails.AdsMediaEnum adsMediaEnum) {
        adsMediaEnum.getClass();
        if (adsMediaEnum.equals(AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_INVALID.INSTANCE)) {
            return AdsMediaType.ADS_MEDIA_ENUM_INVALID;
        }
        if (adsMediaEnum.equals(AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_IMAGE.INSTANCE)) {
            return AdsMediaType.ADS_MEDIA_ENUM_IMAGE;
        }
        if (adsMediaEnum.equals(AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_LOTTIE.INSTANCE)) {
            return AdsMediaType.ADS_MEDIA_ENUM_LOTTIE;
        }
        if (adsMediaEnum.equals(AdsDifferentiatedMediaDetails.AdsMediaEnum.ADS_MEDIA_ENUM_VIDEO.INSTANCE)) {
            return AdsMediaType.ADS_MEDIA_ENUM_VIDEO;
        }
        if (adsMediaEnum instanceof AdsDifferentiatedMediaDetails.AdsMediaEnum.Unrecognized) {
            return AdsMediaType.ADS_MEDIA_ENUM_INVALID;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((AdsDifferentiatedMediaDetails.AdsMediaEnum) obj);
    }
}
