package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.SectionInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardSectionInfoData;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SectionInfo sectionInfo = (SectionInfo) obj;
        sectionInfo.getClass();
        return new HalfCardSectionInfoData(sectionInfo.getMessage(), sectionInfo.getImage_id());
    }
}
