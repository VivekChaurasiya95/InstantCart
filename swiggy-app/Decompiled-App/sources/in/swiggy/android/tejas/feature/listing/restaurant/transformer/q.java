package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.HalfCardPopUpInfo;
import com.swiggy.presentation.food.v2.SectionInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardSectionInfoData;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private in.swiggy.android.tejas.commons.transformers.c halfCardSectionInfoTransformer;

    public q(x xVar) {
        this.halfCardSectionInfoTransformer = xVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HalfCardPopUpInfo halfCardPopUpInfo = (HalfCardPopUpInfo) obj;
        halfCardPopUpInfo.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.halfCardSectionInfoTransformer;
        SectionInfo half_card_popup_header = halfCardPopUpInfo.getHalf_card_popup_header();
        if (half_card_popup_header == null) {
            half_card_popup_header = new SectionInfo(null, null, null, 7, null);
        }
        HalfCardSectionInfoData halfCardSectionInfoData = (HalfCardSectionInfoData) cVar.transform(half_card_popup_header);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = halfCardPopUpInfo.getHalf_card_popup_description().iterator();
        while (it.hasNext()) {
            HalfCardSectionInfoData halfCardSectionInfoData2 = (HalfCardSectionInfoData) this.halfCardSectionInfoTransformer.transform((SectionInfo) it.next());
            if (halfCardSectionInfoData2 != null) {
                arrayList.add(halfCardSectionInfoData2);
            }
        }
        return new HalfCardPopUpInfoData(halfCardSectionInfoData, arrayList);
    }
}
