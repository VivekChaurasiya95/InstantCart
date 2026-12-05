package in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.transformer;

import com.swiggy.presentation.food.v2.OfferInfo;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        offerInfo.getClass();
        if (offerInfo.equals(new OfferInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16777215, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.b(offerInfo.getHeader_(), offerInfo.getDescription(), offerInfo.getImage_id(), offerInfo.getExpiry_text(), offerInfo.getExpiry_color());
    }
}
