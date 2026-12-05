package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.Address;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressResponse;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {
    public static in.swiggy.android.tejas.feature.address.model.a a(UpdateAddressResponse updateAddressResponse) {
        if (updateAddressResponse == null) {
            return null;
        }
        Address address = updateAddressResponse.getAddress();
        return new in.swiggy.android.tejas.feature.address.model.a(updateAddressResponse.getId(), address != null ? b.d(address, updateAddressResponse.getId()) : null, 62);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((UpdateAddressResponse) obj);
    }
}
