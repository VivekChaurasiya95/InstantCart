package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressesResponse;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends in.swiggy.android.tejas.coroutineUtils.d {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        GetAddressesResponse getAddressesResponse = (GetAddressesResponse) obj;
        getAddressesResponse.getClass();
        return new f0(new GetAddressesResponseTransformer$execute$1(getAddressesResponse, null));
    }
}
