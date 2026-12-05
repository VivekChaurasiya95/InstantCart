package in.swiggy.android.tejas.deliveryInstructions.transformers;

import in.swiggy.android.tejas.coroutineUtils.d;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends d {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        aVar.getClass();
        return new f0(new OrderDataToAddressTransformer$execute$1(aVar, null));
    }
}
