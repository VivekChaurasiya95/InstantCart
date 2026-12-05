package in.swiggy.android.tejas.feature.home.grid.transformers.stores;

import com.swiggy.presentation.stores.v1.DiscountInfo;
import com.swiggy.presentation.stores.v1.StoreDocument;
import com.swiggy.presentation.stores.v1.StoreInfo;
import com.swiggy.presentation.stores.v1.StoreOrderability;
import in.swiggy.android.tejas.feature.home.grid.model.stores.g;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c discountInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c documentTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c orderabilityTransformer;

    public d(c cVar, e eVar, b bVar) {
        this.documentTransformer = cVar;
        this.orderabilityTransformer = eVar;
        this.discountInfoTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StoreInfo storeInfo = (StoreInfo) obj;
        storeInfo.getClass();
        if (storeInfo.equals(new StoreInfo(null, 0L, null, null, null, null, null, null, null, false, false, false, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.documentTransformer;
        StoreDocument store_document = storeInfo.getStore_document();
        if (store_document == null) {
            store_document = new StoreDocument(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.feature.home.grid.model.stores.d dVar = (in.swiggy.android.tejas.feature.home.grid.model.stores.d) cVar.transform(store_document);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.orderabilityTransformer;
        StoreOrderability orderability = storeInfo.getOrderability();
        if (orderability == null) {
            orderability = new StoreOrderability(null, false, null, null, 15, null);
        }
        in.swiggy.android.tejas.feature.home.grid.model.stores.e eVar = (in.swiggy.android.tejas.feature.home.grid.model.stores.e) cVar2.transform(orderability);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.discountInfoTransformer;
        DiscountInfo discount_info = storeInfo.getDiscount_info();
        if (discount_info == null) {
            discount_info = new DiscountInfo(null, null, null, 7, null);
        }
        return new g(storeInfo.getId(), storeInfo.getStore_id(), storeInfo.getName(), storeInfo.getAddress(), storeInfo.getPhone_numbers(), storeInfo.getLocality(), storeInfo.getLat_long(), storeInfo.getDescription(), storeInfo.getImage_id(), storeInfo.getIs_partner(), storeInfo.getActive(), storeInfo.getIs_verified(), dVar, eVar, (in.swiggy.android.tejas.feature.home.grid.model.stores.b) cVar3.transform(discount_info));
    }
}
