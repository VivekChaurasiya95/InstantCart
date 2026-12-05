package in.swiggy.android.tejas.feature.home.grid.transformers.stores;

import com.swiggy.presentation.stores.v1.StoreDocument;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StoreDocument storeDocument = (StoreDocument) obj;
        storeDocument.getClass();
        if (storeDocument.equals(new StoreDocument(null, null, null, null, 15, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.stores.d(storeDocument.getFssai_license_number(), storeDocument.getDrug_license_number(), storeDocument.getGstin());
    }
}
