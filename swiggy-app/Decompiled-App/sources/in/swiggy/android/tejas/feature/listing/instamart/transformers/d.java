package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.ItemVariation;
import com.swiggy.gandalf.widgets.v2.MartMenuItem;
import com.swiggy.gandalf.widgets.v2.StoreInfo;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItemEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final j storeInfoTransformer;

    @NotNull
    private final k variationTransformer;

    public d(k kVar, j jVar) {
        this.variationTransformer = kVar;
        this.storeInfoTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MartMenuItem martMenuItem = (MartMenuItem) obj;
        martMenuItem.getClass();
        ArrayList arrayList = new ArrayList();
        List<ItemVariation> variations = martMenuItem.getVariations();
        if (variations != null) {
            Iterator<T> it = variations.iterator();
            while (it.hasNext()) {
                arrayList.add(this.variationTransformer.transform((ItemVariation) it.next()));
            }
        }
        j jVar = this.storeInfoTransformer;
        StoreInfo store_info = martMenuItem.getStore_info();
        if (store_info == null) {
            store_info = new StoreInfo(null, null, null, 7, null);
        }
        return new MartMenuItemEntity(new in.swiggy.android.tejas.im.feature.listing.model.MartMenuItem(martMenuItem.getDisplay_name(), martMenuItem.getIn_stock(), martMenuItem.getIs_avail(), martMenuItem.getProduct_id(), martMenuItem.getCategory_id(), arrayList, jVar.transform(store_info)), null, 2, null);
    }
}
