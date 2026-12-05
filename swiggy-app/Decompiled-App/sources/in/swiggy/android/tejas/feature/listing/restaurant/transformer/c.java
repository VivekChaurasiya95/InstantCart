package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.AdsImageAnimationDetails;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsImageAnimationDetailsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a adsAnimationRepeatModeTransformer;

    public c(a aVar) {
        this.adsAnimationRepeatModeTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AdsImageAnimationDetailsData transform(AdsImageAnimationDetails adsImageAnimationDetails) {
        adsImageAnimationDetails.getClass();
        Long lValueOf = Long.valueOf(adsImageAnimationDetails.getDelay());
        a aVar = this.adsAnimationRepeatModeTransformer;
        AdsImageAnimationDetails.AdsAnimationRepeatMode repeat_mode = adsImageAnimationDetails.getRepeat_mode();
        aVar.getClass();
        return new AdsImageAnimationDetailsData(lValueOf, a.a(repeat_mode));
    }
}
