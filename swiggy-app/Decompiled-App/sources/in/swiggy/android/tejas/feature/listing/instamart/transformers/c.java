package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.Inventory;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuInventory;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Inventory inventory = (Inventory) obj;
        inventory.getClass();
        return new MartMenuInventory(inventory.getTotal(), inventory.getRemaining(), inventory.getMessage(), inventory.getIn_stock());
    }
}
