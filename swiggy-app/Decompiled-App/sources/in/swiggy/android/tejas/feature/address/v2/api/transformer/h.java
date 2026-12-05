package in.swiggy.android.tejas.feature.address.v2.api.transformer;

import com.swiggy.locationplatform.centraladdressservice.v1.UpdateAddressResponse;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends in.swiggy.android.tejas.coroutineUtils.d {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        UpdateAddressResponse updateAddressResponse = (UpdateAddressResponse) obj;
        updateAddressResponse.getClass();
        return new f0(new UpdateAddressResponseTransformer$execute$1(updateAddressResponse, null));
    }
}
