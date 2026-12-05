package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.GetDefaultedAddressesResponse;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends in.swiggy.android.tejas.coroutineUtils.d {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        GetDefaultedAddressesResponse getDefaultedAddressesResponse = (GetDefaultedAddressesResponse) obj;
        getDefaultedAddressesResponse.getClass();
        return new f0(new GetDefaultingAddressResponseTransformer$execute$1(getDefaultedAddressesResponse, null));
    }
}
