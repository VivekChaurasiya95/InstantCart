package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.GiftRevealWidget;
import in.swiggy.android.tejas.commons.listing.grid.model.Offer;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GiftRevealWidget.OfferBanner offerBanner = (GiftRevealWidget.OfferBanner) obj;
        offerBanner.getClass();
        return new Offer(offerBanner.getTitle(), offerBanner.getSub_title(), offerBanner.getPrefix_offer_text(), offerBanner.getCoupon_code());
    }
}
