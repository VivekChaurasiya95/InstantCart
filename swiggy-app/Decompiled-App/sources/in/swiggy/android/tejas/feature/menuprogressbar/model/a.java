package in.swiggy.android.tejas.feature.menuprogressbar.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final NudgeOfferDetails data;

    public a(NudgeOfferDetails nudgeOfferDetails) {
        super(null, null, false, null, 15, null);
        this.data = nudgeOfferDetails;
    }

    public final NudgeOfferDetails a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
