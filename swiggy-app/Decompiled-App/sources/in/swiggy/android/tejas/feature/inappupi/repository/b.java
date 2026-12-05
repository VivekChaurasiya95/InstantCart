package in.swiggy.android.tejas.feature.inappupi.repository;

import in.swiggy.android.tejas.ozone.api.IInAppUPIApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.n;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    @NotNull
    private final IInAppUPIApi inAppUPIApi;

    public b(IInAppUPIApi iInAppUPIApi) {
        this.inAppUPIApi = iInAppUPIApi;
    }

    public final n b(String str) {
        str.getClass();
        return r.d(r.INSTANCE, new f0(new InAppUPIApiRepositoryImpl$clientAuthTokenV2$1(this, str, null)), null, null, null, null, null, 126);
    }

    public final n c(String str, RequestBody requestBody) {
        str.getClass();
        requestBody.getClass();
        return r.e(r.INSTANCE, new f0(new InAppUPIApiRepositoryImpl$saveGstResponse$1(this, str, requestBody, null)));
    }
}
