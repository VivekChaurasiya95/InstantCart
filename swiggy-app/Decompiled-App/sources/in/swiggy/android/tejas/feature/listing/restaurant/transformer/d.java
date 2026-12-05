package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsLottie;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsLottieRepeatMode;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    public static AdsLottieRepeatMode a(AdsLottie.AdsLottieRepeatMode adsLottieRepeatMode) {
        adsLottieRepeatMode.getClass();
        if (adsLottieRepeatMode.equals(AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID.INSTANCE)) {
            return AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID;
        }
        if (adsLottieRepeatMode.equals(AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_LOOP.INSTANCE)) {
            return AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_LOOP;
        }
        if (adsLottieRepeatMode.equals(AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_ONCE.INSTANCE)) {
            return AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_ONCE;
        }
        if (adsLottieRepeatMode.equals(AdsLottie.AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP.INSTANCE)) {
            return AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_REVERSE_LOOP;
        }
        if (adsLottieRepeatMode instanceof AdsLottie.AdsLottieRepeatMode.Unrecognized) {
            return AdsLottieRepeatMode.ADS_LOTTIE_REPEAT_MODE_INVALID;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((AdsLottie.AdsLottieRepeatMode) obj);
    }
}
