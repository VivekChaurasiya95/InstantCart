package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.OfferApplied;
import com.swiggy.gandalf.widgets.v2.Price;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuOfferApplied;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuPrice;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final f offerAppliedTransformer;

    public g(f fVar) {
        this.offerAppliedTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MartMenuPrice transform(Price price) {
        price.getClass();
        f fVar = this.offerAppliedTransformer;
        OfferApplied offer_applied = price.getOffer_applied();
        if (offer_applied == null) {
            offer_applied = new OfferApplied(null, null, null, null, 15, null);
        }
        fVar.getClass();
        return new MartMenuPrice(price.getMrp_double(), price.getStore_price_double(), price.getOffer_price_double(), new MartMenuOfferApplied(offer_applied.getOffer_id(), offer_applied.getListing_description(), offer_applied.getProduct_description()));
    }
}
