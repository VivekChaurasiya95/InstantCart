package in.swiggy.android.tejas.feature.menu.offer.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ListingCardEntity {
    private final CTA cta;

    @NotNull
    private final b data;
    private final OfferHalfCardInfo halfCardInfo;

    @NotNull
    private final String widgetId;

    public c(b bVar, CTA cta, OfferHalfCardInfo offerHalfCardInfo) {
        super(null, null, false, null, 14, null);
        this.data = bVar;
        this.cta = cta;
        this.halfCardInfo = offerHalfCardInfo;
        this.widgetId = "null";
    }

    public final b a() {
        return this.data;
    }

    public final OfferHalfCardInfo b() {
        return this.halfCardInfo;
    }

    public final CTA getCta() {
        return this.cta;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
