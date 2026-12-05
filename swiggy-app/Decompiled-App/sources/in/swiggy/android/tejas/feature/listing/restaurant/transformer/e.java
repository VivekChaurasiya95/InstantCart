package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsLottie;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsLottieData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final d adsLottieRepeatModeTransformer;

    public e(d dVar) {
        this.adsLottieRepeatModeTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AdsLottieData transform(AdsLottie adsLottie) {
        adsLottie.getClass();
        String resource = adsLottie.getResource();
        d dVar = this.adsLottieRepeatModeTransformer;
        AdsLottie.AdsLottieRepeatMode repeat_mode = adsLottie.getRepeat_mode();
        dVar.getClass();
        return new AdsLottieData(resource, d.a(repeat_mode));
    }
}
