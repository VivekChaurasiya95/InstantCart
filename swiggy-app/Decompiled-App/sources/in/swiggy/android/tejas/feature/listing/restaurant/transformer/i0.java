package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RatingsDisplayPreference;
import in.swiggy.android.tejas.feature.home.model.pageconfig.RatingsDisplayPreferenceType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RatingsDisplayPreference ratingsDisplayPreference = (RatingsDisplayPreference) obj;
        ratingsDisplayPreference.getClass();
        if (Intrinsics.e(ratingsDisplayPreference, RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_SHOW_EXTERNAL.INSTANCE)) {
            return RatingsDisplayPreferenceType.SHOW_EXTERNAL;
        }
        if (Intrinsics.e(ratingsDisplayPreference, RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_SHOW_BOTH_SWIGGY_AND_EXTERNAL.INSTANCE)) {
            return RatingsDisplayPreferenceType.SHOW_BOTH_SWIGGY_AND_EXTERNAL;
        }
        return Intrinsics.e(ratingsDisplayPreference, RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_SHOW_SWIGGY.INSTANCE) ? RatingsDisplayPreferenceType.SHOW_SWIGGY : RatingsDisplayPreferenceType.SHOW_SWIGGY;
    }
}
