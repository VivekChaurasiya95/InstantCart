package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.CreateAddressResponse;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.tejas.coroutineUtils.d {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        CreateAddressResponse createAddressResponse = (CreateAddressResponse) obj;
        createAddressResponse.getClass();
        return new f0(new CreateAddressResponseTransformer$execute$1(createAddressResponse, null));
    }
}
