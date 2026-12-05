package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsImageAnimationDetails;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsAnimationRepeatMode;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    public static AdsAnimationRepeatMode a(AdsImageAnimationDetails.AdsAnimationRepeatMode adsAnimationRepeatMode) {
        adsAnimationRepeatMode.getClass();
        if (adsAnimationRepeatMode.equals(AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID.INSTANCE)) {
            return AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID;
        }
        if (adsAnimationRepeatMode.equals(AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_ONCE.INSTANCE)) {
            return AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_ONCE;
        }
        if (adsAnimationRepeatMode.equals(AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_LOOP.INSTANCE)) {
            return AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_LOOP;
        }
        if (adsAnimationRepeatMode.equals(AdsImageAnimationDetails.AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_NONE.INSTANCE)) {
            return AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_NONE;
        }
        if (adsAnimationRepeatMode instanceof AdsImageAnimationDetails.AdsAnimationRepeatMode.Unrecognized) {
            return AdsAnimationRepeatMode.ADS_ANIMATION_REPEAT_MODE_INVALID;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((AdsImageAnimationDetails.AdsAnimationRepeatMode) obj);
    }
}
