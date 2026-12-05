package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.FeaturedSectionInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FeaturedSectionInfo featuredSectionInfo = (FeaturedSectionInfo) obj;
        featuredSectionInfo.getClass();
        if (featuredSectionInfo.equals(new FeaturedSectionInfo(false, null, null, 7, null))) {
            return null;
        }
        return new FeaturedSection(Boolean.valueOf(featuredSectionInfo.getFeatured()), featuredSectionInfo.getSection_title());
    }
}
