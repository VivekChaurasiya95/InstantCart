package in.swiggy.android.dovoucher.utils;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    public static boolean a(ListingCardEntity listingCardEntity) {
        if (!(listingCardEntity instanceof GridEntity)) {
            return false;
        }
        GridEntity gridEntity = (GridEntity) listingCardEntity;
        return (gridEntity.getData().getWidgetItem() instanceof GridSkuCollectionsSection) && gridEntity.getData().getLayout().getRows() == 1;
    }
}
