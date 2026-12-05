package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsUIDisplayTypeEnum;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsUIDisplayType;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    public static AdsUIDisplayType a(AdsUIDisplayTypeEnum adsUIDisplayTypeEnum) {
        adsUIDisplayTypeEnum.getClass();
        if (adsUIDisplayTypeEnum.equals(AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE)) {
            return AdsUIDisplayType.ADS_UI_DISPLAY_TYPE_ENUM_INVALID;
        }
        if (adsUIDisplayTypeEnum.equals(AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT.INSTANCE)) {
            return AdsUIDisplayType.ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT;
        }
        if (adsUIDisplayTypeEnum.equals(AdsUIDisplayTypeEnum.ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED.INSTANCE)) {
            return AdsUIDisplayType.ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED;
        }
        if (adsUIDisplayTypeEnum instanceof AdsUIDisplayTypeEnum.Unrecognized) {
            return AdsUIDisplayType.ADS_UI_DISPLAY_TYPE_ENUM_INVALID;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((AdsUIDisplayTypeEnum) obj);
    }
}
