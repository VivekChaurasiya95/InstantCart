package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion;
import in.swiggy.android.tejas.feature.search.suggestions.model.BadgeTypeV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a badgeTypeTransformer;

    public b(a aVar) {
        this.badgeTypeTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.search.suggestions.model.a transform(GlobalAutoSuggestion.Badge badge) {
        BadgeTypeV2 badgeTypeV2;
        badge.getClass();
        a aVar = this.badgeTypeTransformer;
        GlobalAutoSuggestion.Badge.BadgeType type = badge.getType();
        aVar.getClass();
        type.getClass();
        if (type.equals(GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_AD.INSTANCE)) {
            badgeTypeV2 = BadgeTypeV2.BADGE_TYPE_AD;
        } else {
            badgeTypeV2 = type.equals(GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_OVERLAY.INSTANCE) ? BadgeTypeV2.BADGE_TYPE_OVERLAY : BadgeTypeV2.BADGE_TYPE_INVALID;
        }
        return new in.swiggy.android.tejas.feature.search.suggestions.model.a(badgeTypeV2, badge.getText(), badge.getBackground_color(), badge.getText_color(), badge.getIcon());
    }
}
