package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion;
import in.swiggy.android.tejas.feature.search.suggestions.model.BadgeTypeV2;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GlobalAutoSuggestion.Badge.BadgeType badgeType = (GlobalAutoSuggestion.Badge.BadgeType) obj;
        badgeType.getClass();
        if (badgeType.equals(GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_AD.INSTANCE)) {
            return BadgeTypeV2.BADGE_TYPE_AD;
        }
        return badgeType.equals(GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_OVERLAY.INSTANCE) ? BadgeTypeV2.BADGE_TYPE_OVERLAY : BadgeTypeV2.BADGE_TYPE_INVALID;
    }
}
