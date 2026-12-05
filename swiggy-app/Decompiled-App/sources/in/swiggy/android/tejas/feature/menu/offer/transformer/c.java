package in.swiggy.android.tejas.feature.menu.offer.transformer;

import com.swiggy.im.v1.OfferHalfCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferHalfCard offerHalfCard = (OfferHalfCard) obj;
        offerHalfCard.getClass();
        return new OfferHalfCardInfo(offerHalfCard.getTitle(), offerHalfCard.getSubtitle(), offerHalfCard.getCoupon_code(), offerHalfCard.getOffer_image_id(), offerHalfCard.getTnc_title(), offerHalfCard.getTnc(), BusinessLine.Food);
    }
}
