package in.swiggy.android.tejas.feature.home.grid.transformers.stores;

import com.swiggy.presentation.stores.v1.StoreServiceabilityInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        StoreServiceabilityInfo storeServiceabilityInfo = (StoreServiceabilityInfo) obj;
        storeServiceabilityInfo.getClass();
        if (storeServiceabilityInfo.equals(new StoreServiceabilityInfo(null, null, null, null, null, 31, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.home.grid.model.stores.f(storeServiceabilityInfo.getServiceability(), storeServiceabilityInfo.getNon_serviceable_reason(), storeServiceabilityInfo.getLast_mile_distance_string(), storeServiceabilityInfo.getSla_string());
    }
}
