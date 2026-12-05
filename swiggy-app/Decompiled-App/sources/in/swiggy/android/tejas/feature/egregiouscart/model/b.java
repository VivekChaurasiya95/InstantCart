package in.swiggy.android.tejas.feature.egregiouscart.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private final EgregiousCartComms data;

    public b(EgregiousCartComms egregiousCartComms) {
        super(null, null, false, null, 15, null);
        this.data = egregiousCartComms;
    }

    public final EgregiousCartComms a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
