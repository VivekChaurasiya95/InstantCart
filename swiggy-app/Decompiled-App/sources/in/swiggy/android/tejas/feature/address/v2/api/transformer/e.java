package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.GetAddressByAddressIDResponse;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends in.swiggy.android.tejas.coroutineUtils.d {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        GetAddressByAddressIDResponse getAddressByAddressIDResponse = (GetAddressByAddressIDResponse) obj;
        getAddressByAddressIDResponse.getClass();
        return new f0(new GetAddressByIdResponseTransformer$execute$1(getAddressByAddressIDResponse, null));
    }
}
