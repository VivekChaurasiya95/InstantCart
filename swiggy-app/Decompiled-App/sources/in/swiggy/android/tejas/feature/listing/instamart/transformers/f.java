package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.OfferApplied;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuOfferApplied;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferApplied offerApplied = (OfferApplied) obj;
        offerApplied.getClass();
        return new MartMenuOfferApplied(offerApplied.getOffer_id(), offerApplied.getListing_description(), offerApplied.getProduct_description());
    }
}
