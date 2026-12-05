package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.StoreDetails;
import com.swiggy.gandalf.widgets.v2.StoreInfo;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuStoreDetails;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuStoreInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final i storeDetailsTransformer;

    public j(i iVar) {
        this.storeDetailsTransformer = iVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MartMenuStoreInfo transform(StoreInfo storeInfo) {
        storeInfo.getClass();
        String store_id = storeInfo.getStore_id();
        i iVar = this.storeDetailsTransformer;
        StoreDetails store_details = storeInfo.getStore_details();
        if (store_details == null) {
            store_details = new StoreDetails(null, null, null, 0L, 0L, 0L, null, 127, null);
        }
        iVar.getClass();
        return new MartMenuStoreInfo(store_id, new MartMenuStoreDetails(store_details.getId(), store_details.getName(), store_details.getImage_id(), store_details.getMax_allowed_items_in_cart(), store_details.getMax_allowed_weight_in_grams(), store_details.getMax_allowed_cart_voulme_in_cc()));
    }
}
