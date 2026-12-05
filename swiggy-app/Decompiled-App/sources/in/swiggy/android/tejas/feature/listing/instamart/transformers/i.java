package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.StoreDetails;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuStoreDetails;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StoreDetails storeDetails = (StoreDetails) obj;
        storeDetails.getClass();
        return new MartMenuStoreDetails(storeDetails.getId(), storeDetails.getName(), storeDetails.getImage_id(), storeDetails.getMax_allowed_items_in_cart(), storeDetails.getMax_allowed_weight_in_grams(), storeDetails.getMax_allowed_cart_voulme_in_cc());
    }
}
