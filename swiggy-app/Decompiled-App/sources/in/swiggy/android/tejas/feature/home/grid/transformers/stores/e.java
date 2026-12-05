package in.swiggy.android.tejas.feature.home.grid.transformers.stores;

import com.swiggy.presentation.stores.v1.StoreOrderability;
import com.swiggy.presentation.stores.v1.StoreServiceabilityInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searviceabilityTransformer;

    public e(f fVar) {
        this.searviceabilityTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StoreOrderability storeOrderability = (StoreOrderability) obj;
        storeOrderability.getClass();
        if (storeOrderability.equals(new StoreOrderability(null, false, null, null, 15, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.searviceabilityTransformer;
        StoreServiceabilityInfo serviceability_info = storeOrderability.getServiceability_info();
        if (serviceability_info == null) {
            serviceability_info = new StoreServiceabilityInfo(null, null, null, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.stores.e(storeOrderability.getStore_id(), storeOrderability.getIs_orderable(), (in.swiggy.android.tejas.feature.home.grid.model.stores.f) cVar.transform(serviceability_info));
    }
}
