package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.NudgeBannerStyling;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeBannerStyling;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NudgeBannerStyling nudgeBannerStyling = (NudgeBannerStyling) obj;
        nudgeBannerStyling.getClass();
        return new MenuNudgeBannerStyling(nudgeBannerStyling.getBackground_color(), nudgeBannerStyling.getText_color());
    }
}
