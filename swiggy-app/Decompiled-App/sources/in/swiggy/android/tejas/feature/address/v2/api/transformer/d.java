package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressResponse;
import in.swiggy.android.tejas.feature.address.model.Address;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    public static in.swiggy.android.tejas.feature.address.model.a a(CreateAddressResponse createAddressResponse) {
        Address addressD = null;
        if (createAddressResponse == null) {
            return null;
        }
        if (createAddressResponse.getAddress() != null) {
            com.swiggy.locationplatform.centraladdressservice.v1.Address address = createAddressResponse.getAddress();
            address.getClass();
            addressD = b.d(address, createAddressResponse.getId());
        }
        return new in.swiggy.android.tejas.feature.address.model.a(createAddressResponse.getId(), addressD, 60);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((CreateAddressResponse) obj);
    }
}
