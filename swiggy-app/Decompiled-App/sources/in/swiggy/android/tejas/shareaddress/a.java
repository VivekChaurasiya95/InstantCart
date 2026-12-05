package in.swiggy.android.tejas.shareaddress;

import defpackage.e;
import in.swiggy.android.tejas.shareaddress.api.IAddressDeepLinkApi;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final IAddressDeepLinkApi addressDeepLinkApi;

    public a(IAddressDeepLinkApi iAddressDeepLinkApi) {
        this.addressDeepLinkApi = iAddressDeepLinkApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        AddressDeepLinkApiManager$getAddressDeepLinkRxV2$1 addressDeepLinkApiManager$getAddressDeepLinkRxV2$1;
        if (continuationImpl instanceof AddressDeepLinkApiManager$getAddressDeepLinkRxV2$1) {
            addressDeepLinkApiManager$getAddressDeepLinkRxV2$1 = (AddressDeepLinkApiManager$getAddressDeepLinkRxV2$1) continuationImpl;
            int i2 = addressDeepLinkApiManager$getAddressDeepLinkRxV2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                addressDeepLinkApiManager$getAddressDeepLinkRxV2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                addressDeepLinkApiManager$getAddressDeepLinkRxV2$1 = new AddressDeepLinkApiManager$getAddressDeepLinkRxV2$1(this, continuationImpl);
            }
        } else {
            addressDeepLinkApiManager$getAddressDeepLinkRxV2$1 = new AddressDeepLinkApiManager$getAddressDeepLinkRxV2$1(this, continuationImpl);
        }
        Object addressDeepLinkRxV2 = addressDeepLinkApiManager$getAddressDeepLinkRxV2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = addressDeepLinkApiManager$getAddressDeepLinkRxV2$1.label;
        if (i3 == 0) {
            l.b(addressDeepLinkRxV2);
            IAddressDeepLinkApi iAddressDeepLinkApi = this.addressDeepLinkApi;
            addressDeepLinkApiManager$getAddressDeepLinkRxV2$1.L$0 = null;
            addressDeepLinkApiManager$getAddressDeepLinkRxV2$1.label = 1;
            addressDeepLinkRxV2 = iAddressDeepLinkApi.getAddressDeepLinkRxV2(str, addressDeepLinkApiManager$getAddressDeepLinkRxV2$1);
            if (addressDeepLinkRxV2 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(addressDeepLinkRxV2);
        }
        Response response = (Response) addressDeepLinkRxV2;
        if (response.isSuccessful()) {
            return (in.swiggy.android.tejas.commons.api.models.a) response.body();
        }
        return null;
    }
}
