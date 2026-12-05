package in.swiggy.android.tejas.shareaddress.repository;

import in.swiggy.android.tejas.r;
import in.swiggy.android.tejas.shareaddress.api.IAddressDeepLinkApi;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements a {

    @NotNull
    private final IAddressDeepLinkApi addressDeepLinkApi;

    public b(IAddressDeepLinkApi iAddressDeepLinkApi) {
        this.addressDeepLinkApi = iAddressDeepLinkApi;
    }

    public final n a(String str) {
        str.getClass();
        return r.d(r.INSTANCE, this.addressDeepLinkApi.getAddressDeepLink(str), null, null, null, null, null, 126);
    }
}
