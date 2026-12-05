package in.swiggy.android.tejas.feature.listing.analytics.transformer;

import com.swiggy.presentation.food.v2.ExcludeVariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.GroupVariation;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ExcludeVariantGroup excludeVariantGroup = (ExcludeVariantGroup) obj;
        excludeVariantGroup.getClass();
        GroupVariation groupVariation = new GroupVariation();
        groupVariation.mGroupId = excludeVariantGroup.getGroup_id();
        groupVariation.mVariationId = excludeVariantGroup.getVariation_id();
        groupVariation.mIsSelected = excludeVariantGroup.getIs_selected();
        return groupVariation;
    }
}
