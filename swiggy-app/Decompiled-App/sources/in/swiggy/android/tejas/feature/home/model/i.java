package in.swiggy.android.tejas.feature.home.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends ListingCardEntity {

    @NotNull
    private final GridImageItem data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(GridImageItem gridImageItem) {
        super(null, null, false, null, 15, null);
        gridImageItem.getClass();
        this.data = gridImageItem;
    }

    public final GridImageItem a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
